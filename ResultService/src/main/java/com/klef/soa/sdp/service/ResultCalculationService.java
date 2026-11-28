package com.klef.soa.sdp.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import com.klef.soa.sdp.dto.VoteCountResponse;
import com.klef.soa.sdp.dto.CandidateResult;
import com.klef.soa.sdp.dto.ElectionResultResponse;

@Service
public class ResultCalculationService {

    private final RestClient restClient;

    public ResultCalculationService(
            @Value("${voting.service.url}") String votingUrl) {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(5000);
        factory.setReadTimeout(5000);

        this.restClient = RestClient.builder()
                .baseUrl(votingUrl)
                .requestFactory(factory)
                .build();
    }

    public ElectionResultResponse calculateResult(
            Long electionId) {

        if (electionId == null || electionId <= 0) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid election ID"
            );
        }

        List<VoteCountResponse> counts;

        // Fetch vote counts from VotingService
        try {

            counts = restClient.get()
                    .uri(
                        "/vote/counts?electionId={id}",
                        electionId
                    )
                    .retrieve()
                    .body(
                        new ParameterizedTypeReference<
                            List<VoteCountResponse>>() {}
                    );

        } catch (RestClientException ex) {

            throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Voting Service is unavailable"
            );
        }

        if (counts == null) {

            throw new ResponseStatusException(
                HttpStatus.BAD_GATEWAY,
                "Invalid response from Voting Service"
            );
        }

        // Calculate total number of votes
        long totalVotes = counts.stream()
                .mapToLong(VoteCountResponse::voteCount)
                .sum();

        // Handle elections with no recorded votes
        if (totalVotes == 0) {

            return ElectionResultResponse.builder()
                    .electionId(electionId)
                    .totalVotes(0L)
                    .leadingCandidateIds(List.of())
                    .tie(false)
                    .status("NO_VOTES")
                    .results(List.of())
                    .build();
        }

        // Sort candidates by vote count
        List<VoteCountResponse> sortedCounts =
                counts.stream()
                    .sorted(
                        Comparator.comparingLong(
                            VoteCountResponse::voteCount
                        ).reversed()
                        .thenComparing(
                            VoteCountResponse::candidateId
                        )
                    )
                    .toList();

        long highestVotes =
                sortedCounts.get(0).voteCount();

        // Identify leading candidates
        List<Long> leaders = sortedCounts.stream()
                .filter(
                    candidate ->
                        candidate.voteCount() == highestVotes
                )
                .map(VoteCountResponse::candidateId)
                .toList();

        // Calculate candidate percentage and rank
        List<CandidateResult> results =
                new ArrayList<>();

        long previousVotes = -1;
        int rank = 0;

        for (int i = 0; i < sortedCounts.size(); i++) {

            VoteCountResponse candidate =
                    sortedCounts.get(i);

            if (candidate.voteCount() != previousVotes) {

                rank = i + 1;
            }

            double percentage =
                    candidate.voteCount() * 100.0
                    / totalVotes;

            percentage =
                    Math.round(percentage * 100.0) / 100.0;

            results.add(
                CandidateResult.builder()
                    .candidateId(candidate.candidateId())
                    .voteCount(candidate.voteCount())
                    .percentage(percentage)
                    .rank(rank)
                    .build()
            );

            previousVotes = candidate.voteCount();
        }

        boolean tie = leaders.size() > 1;

        return ElectionResultResponse.builder()
                .electionId(electionId)
                .totalVotes(totalVotes)
                .leadingCandidateIds(leaders)
                .tie(tie)
                .status(
                    tie ? "TIE" : "LEADER_IDENTIFIED"
                )
                .results(results)
                .build();
    }
}
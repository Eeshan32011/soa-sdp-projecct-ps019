package com.klef.soa.sdp.exception;

public class DuplicateVoteException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DuplicateVoteException(String message) {
        super(message);
    }
}
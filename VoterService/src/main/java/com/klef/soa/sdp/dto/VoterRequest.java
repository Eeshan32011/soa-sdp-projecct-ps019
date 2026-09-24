package com.klef.soa.sdp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class VoterRequest {

	@NotBlank(message = "Name is required")
	private String name;
	
	@Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
	private String email;
	
	@NotBlank(message = "Password is required")
	private String password;
	
	@Pattern(regexp = "^[6-9]\\d{9}$",message = "Invalid Contact Number")
	private String contact;
	
	@Positive(message = "Age must be greater than 0")
	private int age;
	
	@NotBlank(message = "Role is required")
	@Pattern(
	    regexp = "ADMIN|CANDIDATE|VOTER",
	    message = "Role must be one of ADMIN, CANDIDATE, VOTER"
	)
	@Schema(
	    description = "Voter role",
	    allowableValues = {"ADMIN", "CANDIDATE", "VOTER"},
	    example = "VOTER"
	)
	
	private String role;
}

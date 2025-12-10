package com.jumpy.JumpMed.users.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jumpy.JumpMed.enums.Specialization;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown=true)
public class RegistrationRequest {
	
	@NotBlank(message="Name is required")
	private String name;
	private Specialization specialization; // if user is a doctor specify his specialization
	private String licenseNumber ;// if user is a doctor licence of the doctor
	@NotBlank(message="Email is required")
	@Email
	private String Email;
	private List<String> roles;
	@NotBlank(message="Password is required")
	private String password;

}

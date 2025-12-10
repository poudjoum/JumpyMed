package com.jumpy.JumpMed.doctor.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.jumpy.JumpMed.enums.Specialization;
import com.jumpy.JumpMed.users.dto.UserDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DoctorDto {
	
	
	private Long id;
	private String firstname;
	private String lastname;
	
	private Specialization specialization;
	
	private String licenseNumber;
	
	private UserDto user;
	
	

}

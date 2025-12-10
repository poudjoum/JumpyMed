package com.jumpy.JumpMed.patient.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.jumpy.JumpMed.enums.BloodGroup;
import com.jumpy.JumpMed.enums.Genotype;
import com.jumpy.JumpMed.users.dto.UserDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown=true)
public class PatientDto {

	private Long id;
	private String firstname;
	private String lastname;
	private LocalDate dateofBirth;
	private String unknownAllergies;
	private BloodGroup bloodgroup;
	private Genotype genotype;
	private UserDto user;
}

package com.jumpy.JumpMed.appointment.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.jumpy.JumpMed.doctor.dto.DoctorDto;
import com.jumpy.JumpMed.enums.AppointmentStatus;
import com.jumpy.JumpMed.patient.dto.PatientDto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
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
public class AppointmentDto {
	private Long id;
	@NotNull(message="Doctor Id is required for booking an appointment")
	private Long doctorId;
	@NotNull(message="Starttime is required for the appointment")
	@Future(message="Appointment must be scheduled for a future date and time.")
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private String meetingLink;
	private String purposeOfConsultation;
	private String initialSymptoms;
	private AppointmentStatus status;
	private DoctorDto doctor;
	private PatientDto patient;

}

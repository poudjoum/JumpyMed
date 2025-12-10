package com.jumpy.JumpMed.appointment.entity;



import java.time.LocalDateTime;

import com.jumpy.JumpMed.consultation.entity.Consultation;
import com.jumpy.JumpMed.doctor.entity.Doctor;
import com.jumpy.JumpMed.enums.AppointmentStatus;
import com.jumpy.JumpMed.patient.entity.Patient;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Appointment")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(nullable=false)
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private String meetingLink;
	private String purposeofConsulation;
	private String initialSymptoms;
	@Enumerated(EnumType.STRING)
	private AppointmentStatus status;
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="doctor_id",nullable=false)
	private Doctor doctor;
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="patient_id",nullable=false)
	private Patient patient;
	@OneToOne(mappedBy="appointment",cascade=CascadeType.ALL,fetch=FetchType.LAZY)
	private Consultation consultation;

}

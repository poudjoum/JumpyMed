package com.jumpy.JumpMed.doctor.entity;

import java.util.List;

import com.jumpy.JumpMed.appointment.entity.Appointment;
import com.jumpy.JumpMed.enums.Specialization;
import com.jumpy.JumpMed.users.dto.UserDto;
import com.jumpy.JumpMed.users.entity.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Doctor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String firstname;
	private String lastname;
	@Enumerated(EnumType.STRING)
	private Specialization specialization;
	
	private String licenseNumber;
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_id",unique=true,nullable=false)
	private User user;
	@OneToMany(mappedBy="doctor",cascade=CascadeType.ALL,orphanRemoval=true)
	private List<Appointment>appointment;

}

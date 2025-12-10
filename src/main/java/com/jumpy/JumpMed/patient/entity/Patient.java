package com.jumpy.JumpMed.patient.entity;

import java.time.LocalDate;
import java.util.List;

import com.jumpy.JumpMed.enums.BloodGroup;
import com.jumpy.JumpMed.enums.Genotype;
import com.jumpy.JumpMed.appointment.entity.Appointment;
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
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="patients")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String firstname;
	private String lastname;
	private LocalDate dateofBirth;
	@ Lob // Separate allergie as a coma-separated string 
	private String knownAllergies;
	
	@Enumerated(EnumType.STRING)
	private BloodGroup bloodgroup;
	
	@Enumerated(EnumType.STRING)
	private Genotype genotype;
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_id",unique=true)
	 private User user;
	@OneToMany(mappedBy="patient",cascade=CascadeType.ALL,orphanRemoval=true)
	private List<Appointment> Appointment;

}

package com.jumpy.JumpMed.patient.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumpy.JumpMed.patient.entity.Patient;
import com.jumpy.JumpMed.users.entity.User;

public interface PatientRepo extends JpaRepository<Patient,Long>{
	
	Optional<Patient> findByUser(User user);

}

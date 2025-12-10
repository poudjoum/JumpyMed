package com.jumpy.JumpMed.doctor.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumpy.JumpMed.doctor.entity.Doctor;
import com.jumpy.JumpMed.enums.Specialization;
import com.jumpy.JumpMed.users.entity.User;

public interface DoctorRepo extends JpaRepository<Doctor,Long> {

	Optional<Doctor> findByUser(User user);
	List<Doctor> findBySpecialization(Specialization specialization);
}

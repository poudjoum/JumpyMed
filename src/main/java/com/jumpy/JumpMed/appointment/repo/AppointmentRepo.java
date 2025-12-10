package com.jumpy.JumpMed.appointment.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jumpy.JumpMed.appointment.entity.Appointment;

public interface AppointmentRepo extends JpaRepository<Appointment,Long>{
	
	//fetch appointment of doctor
	
	List<Appointment> findByDoctor_User_IdOrderByIdDesc(Long Id);
	
	//fetch appointment of patient
	List<Appointment> findByPatient_User_IdOrderByIdDesc(Long Id);
	
	@Query("SELECT a FROM Appointment a "
		     + "WHERE a.doctor.id = :doctorId "
		     + "AND a.status = 'SCHEDULED' "
		     + "AND (a.startTime < :newEndTime AND a.endTime > :newStartTime)")
		List<Appointment> findConflictingAppointments(@Param("doctorId") Long doctorId,
		                                              @Param("newStartTime") LocalDateTime newStartTime,
		                                              @Param("newEndTime") LocalDateTime newEndTime);

	
	

}

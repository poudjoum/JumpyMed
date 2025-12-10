package com.jumpy.JumpMed.users.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumpy.JumpMed.users.entity.PasswordResetCode;

public interface PasswordResetRepo extends JpaRepository<PasswordResetCode,Long>{
	
	Optional<PasswordResetCode> findByCode(String code);
	void deleteByUserId(Long userId);

}

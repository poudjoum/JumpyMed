package com.jumpy.JumpMed.users.entity;

import java.time.LocalDate;
import java.util.List;

import com.jumpy.JumpMed.roles.entity.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="password_reset_code")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PasswordResetCode {
	
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(unique=true)
	private String code;
	private boolean used;
	private LocalDate expiredDate;
	@OneToOne(targetEntity=User.class, fetch=FetchType.EAGER)
	@JoinColumn(name="user_id",nullable=false)
	private User user;

}


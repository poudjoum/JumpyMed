package com.jumpy.JumpMed.notification.entity;

import java.time.LocalDateTime;

import com.jumpy.JumpMed.enums.NotificationType;
import com.jumpy.JumpMed.users.entity.User;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="notification")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Notification {

	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String subject;
	private String recipient;
	private String message;
	@Enumerated(EnumType.STRING)
	private NotificationType type;
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	private final LocalDateTime createdAt=LocalDateTime.now();
}

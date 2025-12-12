package com.jumpy.JumpMed.notification.dto;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown=true)
@AllArgsConstructor
@NoArgsConstructor
public class NotificationDto {

	private Long id;
	@NotBlank(message="Recipient is required")
	private String recipient;
	private String message ;
	private String subject;
	
	private final LocalDateTime createdAt=LocalDateTime.now();
	private String templateName;
	private Map<String,Object> templateVariables;
	
}

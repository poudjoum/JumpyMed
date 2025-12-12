package com.jumpy.JumpMed;

import com.jumpy.JumpMed.notification.dto.NotificationDto;
import com.jumpy.JumpMed.notification.service.NotifocationService;
import com.jumpy.JumpMed.users.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@RequiredArgsConstructor
public class JumpMedApplication {
	//private final NotifocationService notificationService;

	public static void main(String[] args) {
		SpringApplication.run(JumpMedApplication.class, args);
	}

//	@Bean
//	public CommandLineRunner runner() {
//		return args -> {
//			NotificationDto notificationDto= NotificationDto.builder()
//					.recipient("poudjoumr@gmail.com")
//					.message("Hey this is testing email")
//					.subject("Testing Email")
//					.build();
//			notificationService.sendEmail(notificationDto,new User());
//		};
//	}


	}


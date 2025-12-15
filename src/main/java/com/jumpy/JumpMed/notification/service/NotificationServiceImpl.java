package com.jumpy.JumpMed.notification.service;

import com.jumpy.JumpMed.enums.NotificationType;
import com.jumpy.JumpMed.notification.dto.NotificationDto;
import com.jumpy.JumpMed.notification.entity.Notification;
import com.jumpy.JumpMed.notification.repo.NotificationRepo;
import com.jumpy.JumpMed.users.entity.User;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.nio.charset.StandardCharsets;


@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepo notificationRepo;
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Override
    @Async
    public void sendEmail(NotificationDto notificationDto, User user) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(
                    mimeMessage,
                    MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    StandardCharsets.UTF_8.name()
            );

            helper.setTo(notificationDto.getRecipient());
            helper.setSubject(notificationDto.getSubject());

            if (notificationDto.getTemplateName() != null) {
                Context context = new Context();
                context.setVariables(notificationDto.getTemplateVariables());
                log.info("TemplateName reçu: {}", notificationDto.getTemplateName());
                String htmlContent = templateEngine.process(notificationDto.getTemplateName(), context);
                helper.setText(htmlContent, true);
            } else {
                helper.setText(notificationDto.getMessage(), true);
            }

            mailSender.send(mimeMessage);
            log.info("Email envoyé à {}", notificationDto.getRecipient());

            Notification notificationToSave = Notification.builder()
                    .recipient(notificationDto.getRecipient())
                    .subject(notificationDto.getSubject())
                    .message(notificationDto.getMessage())
                    .type(NotificationType.EMAIL)
                    .user(user)
                    .build();

            notificationRepo.save(notificationToSave);

        } catch (Exception e) {
            log.error("Erreur lors de l'envoi d'email", e);
        }
    }
}


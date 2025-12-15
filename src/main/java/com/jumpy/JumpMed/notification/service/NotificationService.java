package com.jumpy.JumpMed.notification.service;

import com.jumpy.JumpMed.notification.dto.NotificationDto;
import com.jumpy.JumpMed.users.entity.User;
import org.springframework.stereotype.Service;


public interface NotificationService {
    void sendEmail(NotificationDto notificationDto, User user);
}

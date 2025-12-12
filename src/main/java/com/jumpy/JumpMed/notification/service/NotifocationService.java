package com.jumpy.JumpMed.notification.service;

import com.jumpy.JumpMed.notification.dto.NotificationDto;
import com.jumpy.JumpMed.users.entity.User;

public interface NotifocationService {
    void sendEmail(NotificationDto notificationDto, User user);
}

package com.jumpy.JumpMed.notification.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumpy.JumpMed.notification.entity.Notification;

public interface NotificationRepo extends JpaRepository<Notification,Long>{

}

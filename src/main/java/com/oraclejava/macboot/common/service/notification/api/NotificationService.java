package com.oraclejava.macboot.common.service.notification.api;

import com.oraclejava.macboot.admin.form.NotificationForm;
import com.oraclejava.macboot.persistence.entity.notification.Notification;

import java.util.List;

public interface NotificationService {
    void saveNotification(NotificationForm notificationForm);
    List<Notification> findNewNotifications();
    void deleteNotification(Long notificationId);
    List<Notification> findAllNotifications();
}

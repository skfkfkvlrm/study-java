package com.oraclejava.macboot.common.service.notification;

import com.oraclejava.macboot.admin.form.NotificationForm;
import com.oraclejava.macboot.common.service.notification.api.NotificationService;
import com.oraclejava.macboot.persistence.entity.noti.Notification;
import com.oraclejava.macboot.persistence.entity.noti.NotificationStatus;
import com.oraclejava.macboot.persistence.repository.notification.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {
    private NotificationRepository notificationRepository;
    @Autowired
    public void setNotificationRepository(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }
    @Override
    public void saveNotification(NotificationForm notificationForm) {
        Notification notification = new Notification();
        notification.setMessage(notificationForm.getMessage());
        notification.setStatus(NotificationStatus.NEW);
        notificationRepository.save(notification);
    }
}

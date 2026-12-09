package com.oraclejava.macboot.common.service.notification;

import com.oraclejava.macboot.admin.form.NotificationForm;
import com.oraclejava.macboot.common.service.notification.api.NotificationService;
import com.oraclejava.macboot.persistence.entity.notification.Notification;
import com.oraclejava.macboot.persistence.entity.notification.NotificationStatus;
import com.oraclejava.macboot.persistence.repository.notification.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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

    @Override
    public List<Notification> findNewNotifications() {
        return notificationRepository.findAllByStatus(NotificationStatus.NEW);
    }

    @Override
    public void deleteNotification(Long notificationId) {
        Notification notification = notificationRepository.getReferenceById(notificationId);
        notification.setStatus(NotificationStatus.DELETED);
        notificationRepository.save(notification);
    }

    @Override
    public List<Notification> findAllNotifications() {
        return notificationRepository.findAllByStatus(NotificationStatus.NEW);
    }
}

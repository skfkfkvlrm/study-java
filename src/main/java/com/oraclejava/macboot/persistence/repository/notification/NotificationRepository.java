package com.oraclejava.macboot.persistence.repository.notification;

import com.oraclejava.macboot.persistence.entity.noti.Notification;
import com.oraclejava.macboot.persistence.entity.noti.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findAllByStatus(NotificationStatus status);
}

package com.oraclejava.macboot.persistence.repository.notification;

import com.oraclejava.macboot.persistence.entity.noti.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
}

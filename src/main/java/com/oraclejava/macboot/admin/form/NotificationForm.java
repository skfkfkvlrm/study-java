package com.oraclejava.macboot.admin.form;

import com.oraclejava.macboot.persistence.entity.notification.NotificationStatus;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class NotificationForm {
    private Long notificationId;
    @NotEmpty
    private String message;
    private NotificationStatus status;
}

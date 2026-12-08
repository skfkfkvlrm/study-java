package com.oraclejava.macboot.persistence.entity.noti;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Notification {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;
    private String message;
    @Enumerated(EnumType.STRING)
    private NotificationStatus status;
}

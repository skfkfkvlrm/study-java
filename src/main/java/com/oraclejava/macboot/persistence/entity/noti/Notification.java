package com.oraclejava.macboot.persistence.entity.noti;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Entity
@Data
public class Notification {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    @NotEmpty
    private String message;
    @Enumerated(EnumType.STRING)
    private NotificationStatus status;
}

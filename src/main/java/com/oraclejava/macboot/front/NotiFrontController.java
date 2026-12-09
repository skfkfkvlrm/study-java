package com.oraclejava.macboot.front;

import com.oraclejava.macboot.common.service.notification.api.NotificationService;
import com.oraclejava.macboot.config.annotation.FrontController;
import com.oraclejava.macboot.front.controller.parent.FrontAbstractController;
import com.oraclejava.macboot.persistence.entity.notification.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@FrontController
public class NotiFrontController extends FrontAbstractController {
    private final NotificationService notificationService;

    @Autowired
    public NotiFrontController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RequestMapping("/notifications")
    public String notifications(Model model) {
        List<Notification> notifications = notificationService.findAllNotifications();
        model.addAttribute("notifications", notifications);
        return "front/notification";
    }
}

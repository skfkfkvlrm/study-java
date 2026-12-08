package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.repository.noti.NotificationRepository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@AdminController
@RequestMapping("/admin/notification")
public class NotificationController extends AdminAbstractController {
    private final NotificationRepository notificationRepository;
    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }
    @RequestMapping
    public String all(Model model) {
        model.addAttribute("notifications", notificationRepository.findAll());
        model.addAttribute("activeMenu", "notification");
        return "/admin/notification/all";
    }
}

package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.admin.form.NotificationForm;
import com.oraclejava.macboot.common.service.notification.api.NotificationService;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.repository.notification.NotificationRepository;
import jakarta.validation.Valid;
import org.springframework.data.repository.query.Param;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@AdminController
@RequestMapping("/admin/notification")
public class NotificationController extends AdminAbstractController {
    private final NotificationRepository notificationRepository;
    private final NotificationService notificationService;
    public NotificationController(NotificationRepository notificationRepository,  NotificationService notificationService) {
        this.notificationRepository = notificationRepository;
        this.notificationService = notificationService;
    }
    @RequestMapping("/all")
    public String all(Model model) {
        model.addAttribute("notifications", notificationService.findNewNotifications());
        model.addAttribute("activeMenu", "notification");
        return "/admin/notification/all";
    }
    @RequestMapping("/addNoti")
    public String addNoti(NotificationForm notificationForm, Model model) {
        model.addAttribute("activeMenu", "notification");
        return "/admin/notification/addNoti";
    }
    @PostMapping("/addNoti")
    public String addNoti(@Valid NotificationForm notificationForm, BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            notificationService.saveNotification(notificationForm);
        }
        return redirect("/admin/notification/all");
    }
    @RequestMapping("/delete")
    public String deleteNotification(@RequestParam Long notificationId) {
        notificationService.deleteNotification(notificationId);
        return redirect("/admin/notification/all");
    }
}

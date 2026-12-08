package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.config.annotation.AdminController;
import org.springframework.web.bind.annotation.RequestMapping;

@AdminController
@RequestMapping("/admin")
public class DashedController extends AdminAbstractController {
    @RequestMapping
    public String index() {
        return redirect("/admin/dashboard");
    }

    @RequestMapping("/dashboard")
    public String dashboard() {
        return "/admin/dashboard";
    }
}

package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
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

package com.oraclejava.macboot.front.controller;

import com.oraclejava.macboot.front.controller.parent.FrontAbstractController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomepageController extends FrontAbstractController {
    @RequestMapping("/")
    public String index(Model model) {
        return "front/index";
//        return redirect("https://www.daum.net");
    }

    @RequestMapping("/about")
    public String about(Model model) {
        return "front/about";
    }
}

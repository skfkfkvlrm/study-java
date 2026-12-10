package com.oraclejava.macboot.admin.controller.common;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice(annotations=AdminController.class)
public class AdminCommonController extends AdminAbstractController {
    private final PageRepository pageRepository;

    @Autowired
    public AdminCommonController(PageRepository pageRepository) {
        this.pageRepository = pageRepository;
    }

    @ModelAttribute
    public void addCommonAttributes(Model model) {
        model.addAttribute("pages", pageRepository.findAll());
    }
}

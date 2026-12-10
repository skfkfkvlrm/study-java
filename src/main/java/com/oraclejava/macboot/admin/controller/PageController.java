package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.common.service.page.api.PageService;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

@AdminController
@RequestMapping("/admin")
public class PageController extends AdminAbstractController {
    private final PageService pageService;
    private final PageRepository pageRepository;

    @Autowired
    public PageController(PageService pageService, PageRepository pageRepository) {
        this.pageService = pageService;
        this.pageRepository = pageRepository;
    }

    @RequestMapping("/addPage")
    public String addPage(PageForm pageForm) {
        return "/admin/page/addPage";
    }
}

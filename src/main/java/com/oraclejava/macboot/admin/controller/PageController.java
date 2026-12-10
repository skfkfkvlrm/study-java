package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.common.AdminCommonController;
import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.admin.form.PageTextForm;
import com.oraclejava.macboot.common.service.page.api.PageService;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.entity.page.Page;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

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
    public String addPage(PageForm pageForm,  Model model) {
        model.addAttribute("activeMenu", "page");
        return "/admin/page/addPage";
    }

    @PostMapping("/addPage")
    public String addPageExec(@Valid PageForm pageForm,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "/admin/page/addPage";
        }
        pageService.savePage(pageForm);
        redirectAttributes.addAttribute("url", pageForm.getUrl());
        return redirect("/admin/page/{url}");
    }

    @PostMapping("/page/addPageText")
    public String addPageTextExec(@Valid PageTextForm pageTextForm,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {
        Page page = pageRepository.getReferenceById(pageTextForm.getPageId());
        if (bindingResult.hasErrors()) {
            return "/admin/page";
        }
        pageService.savePageText(pageTextForm);
        redirectAttributes.addAttribute("url", page.getUrl());
        return redirect("/admin/page/{url}");
    }

    @PostMapping("/page/editPageText")
    public String editPageTextExec(@RequestParam String content, @RequestParam String identity,
                                   @RequestParam Long pageId, RedirectAttributes redirectAttributes) {
        pageService.updatePageText(identity, content);
        Page page = pageRepository.getReferenceById(pageId);
        redirectAttributes.addAttribute("url", page.getUrl());
        return redirect("/admin/page/{url}");
    }

    @RequestMapping("/page/{url}")
    public String renderPage(@PathVariable("url") String url, Model model) {
        Optional<Page> pageOptional = pageRepository.getByUrl(url);
        if (pageOptional.isPresent()) {
            Page page = pageOptional.get();
            PageTextForm pageTextForm = new PageTextForm();
            pageTextForm.setPageId(page.getId());
            model.addAttribute("page", pageOptional.get());
            model.addAttribute("pageTextForm", pageTextForm);
            model.addAttribute("activeMenu", "page");
            return "/admin/page/page";
        } else {
            return redirect("/admin/dashboard");
        }
    }
}

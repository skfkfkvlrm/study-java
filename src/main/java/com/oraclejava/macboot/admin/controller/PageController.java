package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.admin.form.PageTextForm;
import com.oraclejava.macboot.admin.form.PageVideoForm;
import com.oraclejava.macboot.common.service.page.api.PageService;
import com.oraclejava.macboot.common.service.page.api.StorageService;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.entity.page.Page;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import com.oraclejava.macboot.persistence.repository.page.PageTextRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@AdminController
@RequestMapping("/admin")
public class PageController extends AdminAbstractController {
    private final PageService pageService;
    private final StorageService storageService;
    private final PageRepository pageRepository;
    private final PageTextRepository pageTextRepository;

    @Autowired
    public PageController(PageService pageService, PageRepository pageRepository,
                          PageTextRepository pageTextRepository, StorageService storageService) {
        this.pageService = pageService;
        this.pageRepository = pageRepository;
        this.pageTextRepository = pageTextRepository;
        this.storageService = storageService;
    }

    @RequestMapping("/addPage")
    public String addPage(PageForm pageForm, Model model) {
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
        redirectAttributes.addAttribute("pageUrl", pageForm.getUrl());
        return redirect("/admin/page/{pageUrl}");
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
        redirectAttributes.addAttribute("pageUrl", page.getUrl());
        return redirect("/admin/page/{pageUrl}");
    }

    @PostMapping("/page/editPageText")
    public String editPageTextExec(@RequestParam String content, @RequestParam String identity,
                                   @RequestParam Long pageId, RedirectAttributes redirectAttributes) {
        pageService.updatePageText(identity, content);
        Page page = pageRepository.getReferenceById(pageId);
        redirectAttributes.addAttribute("pageUrl", page.getUrl());
        return redirect("/admin/page/{pageUrl}");
    }

    @RequestMapping("/page/{url}")
    public String renderPage(@PathVariable("url") String url, Model model) {
        Optional<Page> pageOptional = pageRepository.getByUrl(url);
        if (pageOptional.isPresent()) {
            Page page = pageOptional.get();
            PageTextForm pageTextForm = new PageTextForm();
            PageVideoForm pageVideoForm = new PageVideoForm();
            pageTextForm.setPageId(page.getId());
            model.addAttribute("page", pageOptional.get());
            model.addAttribute("pageTextForm", pageTextForm);
            model.addAttribute("pageVideoForm", pageVideoForm);
            model.addAttribute("activeMenu", "page");
            return "/admin/page/page";
        } else {
            return redirect("/admin/dashboard");
        }
    }

    @PostMapping("/addPageImage")
    public String addPageImage(@RequestParam("file") MultipartFile file,
                               @RequestParam("identity") String identity,
                               @RequestParam("pageId") Long pageId,
                               RedirectAttributes redirectAttributes) {
        Page page = pageRepository.getReferenceById(pageId);
        storageService.store(file, identity, page);
        redirectAttributes.addAttribute("pageUrl", page.getUrl());

        return redirect("/admin/page/{pageUrl}");
    }

    @PostMapping("/addPageVideo")
    public String addPageVideo(@RequestParam("file") MultipartFile file,
                               @RequestParam("identity") String identity,
                               @RequestParam("pageId") Long pageId,
                               RedirectAttributes redirectAttributes) {
        Page page = pageRepository.getReferenceById(pageId);
        storageService.storeVideo(file, identity, page);
        redirectAttributes.addAttribute("pageUrl", page.getUrl());
        return redirect("/admin/page/{pageUrl}");
    }
}

package com.oraclejava.macboot.front.controller.parent;

import com.oraclejava.macboot.common.controller.AbstractController;
import com.oraclejava.macboot.common.service.page.api.PageService;
import com.oraclejava.macboot.persistence.entity.page.Page;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

import java.util.Map;
import java.util.Optional;

public abstract class FrontAbstractController extends AbstractController {
    @Autowired
    private PageRepository pageRepository;
    @Autowired
    private PageService pageService;

    public void addPageData(Model model, String pageIdentity) {
        Optional<Page> pageOptional = pageRepository.getByUrl(pageIdentity);
        Map<String, String> pageTexts = pageService.createPageTextMap(pageOptional);
        Map<String, String> pageImages = pageService.createPageImageMap(pageOptional);
        Map<String, String> pageVideos = pageService.createPageVideoMap(pageOptional);
        model.addAttribute("pageTexts", pageTexts);
        model.addAttribute("pageImages", pageImages);
        model.addAttribute("pageVideos", pageVideos);
    }
}

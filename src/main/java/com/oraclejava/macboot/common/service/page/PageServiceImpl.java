package com.oraclejava.macboot.common.service.page;

import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.admin.form.PageTextForm;
import com.oraclejava.macboot.common.service.page.api.PageService;
import com.oraclejava.macboot.persistence.entity.page.Page;
import com.oraclejava.macboot.persistence.entity.page.PageText;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import com.oraclejava.macboot.persistence.repository.page.PageTextRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PageServiceImpl implements PageService {
    private PageRepository pageRepository;
    private PageTextRepository pageTextRepository;

    @Autowired
    public void setPageRepository(PageRepository pageRepository, PageTextRepository pageTextRepository) {
        this.pageRepository = pageRepository;
        this.pageTextRepository = pageTextRepository;
    }

    @Override
    public void savePage(PageForm pageForm) {
        Page page = new Page();
        page.setTitle(pageForm.getTitle());
        page.setUrl(pageForm.getUrl());
        pageRepository.save(page);
    }

    @Override
    public void savePageText(PageTextForm pageTextForm) {
        PageText pageText = new PageText();
        Page page = pageRepository.getReferenceById(pageTextForm.getPageId());
        pageText.setIdentity(pageTextForm.getIdentity());
        pageText.setContent(pageText.getContent());
        pageText.setType(pageText.getType());
        pageText.setPage(page);
        pageTextRepository.save(pageText);
    }
}

package com.oraclejava.macboot.common.service.page;

import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.admin.form.PageTextForm;
import com.oraclejava.macboot.common.service.page.api.PageService;
import com.oraclejava.macboot.persistence.entity.page.Page;
import com.oraclejava.macboot.persistence.entity.page.PageImage;
import com.oraclejava.macboot.persistence.entity.page.PageText;
import com.oraclejava.macboot.persistence.entity.page.PageVideo;
import com.oraclejava.macboot.persistence.repository.page.PageRepository;
import com.oraclejava.macboot.persistence.repository.page.PageTextRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toMap;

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
        pageText.setContent(pageTextForm.getContent());
        pageText.setType(pageTextForm.getType());
        pageText.setPage(page);
        pageTextRepository.save(pageText);
    }

    @Override
    public void updatePageText(String identity, String content) {
        pageTextRepository.findByIdentity(identity).ifPresentOrElse(pageText -> {
            pageText.setContent(content);
            pageTextRepository.save(pageText);
        }, () -> {
            throw new EntityNotFoundException("해당 id의 페이지를 찾을 수 없습니다. id: " + identity);
        });
    }

    @Override
    public Map<String, String> createPageTextMap(Optional<Page> pageOptional) {
        return pageOptional.map(this::mapPage).orElseGet(Collections::emptyMap);
    }

    @Override
    public Map<String, String> createPageImageMap(Optional<Page> pageOptional) {
        return pageOptional.map(this::mapPageImage).orElseGet(Collections::emptyMap);
    }

    @Override
    public Map<String, String> createPageVideoMap(Optional<Page> pageOptional) {
        return pageOptional.map(this::mapPageVideo).orElseGet(Collections::emptyMap);
    }

    private Map<String, String> mapPageVideo(Page page) {
        return page.getPageVideos().stream().collect(Collectors.toMap(PageVideo::getIdentity,
                pv -> pv.getFileName() != null ? pv.getFileName(): ""));
    }

    private Map<String, String> mapPageImage(Page page) {
        return page.getPageImages().stream().collect(Collectors.toMap(PageImage::getIdentity,
                pi -> pi.getFileName() != null ? pi.getFileName() : ""));
    }

    private Map<String, String> mapPage(Page page) {
        return page.getPageTexts().stream().collect(Collectors.toMap(PageText::getIdentity,
                pt -> pt.getContent() != null ? pt.getContent() : ""));
    }
}

package com.oraclejava.macboot.common.service.page.api;

import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.admin.form.PageTextForm;
import com.oraclejava.macboot.persistence.entity.page.Page;

import java.util.Map;
import java.util.Optional;

public interface PageService {
    void savePage(PageForm pageForm);
    void savePageText(PageTextForm pageTextForm);
    void updatePageText(String identity, String content);
    Map<String, String> createPageTextMap(Optional<Page> pageOptional);
    Map<String, String> createPageImageMap(Optional<Page> pageOptional);
    Map<String, String> createPageVideoMap(Optional<Page> pageOptional);
}

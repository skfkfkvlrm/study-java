package com.oraclejava.macboot.common.service.page.api;

import com.oraclejava.macboot.admin.form.PageForm;
import com.oraclejava.macboot.admin.form.PageTextForm;
import org.springframework.web.bind.annotation.RequestParam;

public interface PageService {
    void savePage(PageForm pageForm);
    void savePageText(PageTextForm pageTextForm);
    void updatePageText(String identity, String content);
}

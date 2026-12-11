package com.oraclejava.macboot.common.service.page.api;

import com.oraclejava.macboot.persistence.entity.page.Page;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface StorageService {
    void store(MultipartFile file, String identity, Page page);
    void storeVideo(MultipartFile file, String identity, Page page);
    Resource loadAsResource(String fileName);
    Resource loadVideoAsResource(String fileName);
}

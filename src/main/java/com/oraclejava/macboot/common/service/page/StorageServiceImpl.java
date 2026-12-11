package com.oraclejava.macboot.common.service.page;

import com.oraclejava.macboot.common.service.page.api.StorageService;
import com.oraclejava.macboot.persistence.entity.page.Page;
import com.oraclejava.macboot.persistence.entity.page.PageImage;
import com.oraclejava.macboot.persistence.entity.page.PageVideo;
import com.oraclejava.macboot.persistence.repository.page.PageImageRepository;
import com.oraclejava.macboot.persistence.repository.page.PageVideoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class StorageServiceImpl implements StorageService {
    private static final String WORK_IMAGE = "images";
    private static final String WORK_VIDEO = "videos";
    private final PageImageRepository pageImageRepository;
    private final PageVideoRepository pageVideoRepository;
    //    @Value("${upload.work-dir}")
    private Path uploadPath;
    @Value("${upload.work-dir}")
    private String uploadWorkDir;

    @Autowired
    public StorageServiceImpl(PageImageRepository pageImageRepository, PageVideoRepository pageVideoRepository) {
        this.pageImageRepository = pageImageRepository;
        this.pageVideoRepository = pageVideoRepository;
    }

    @PostConstruct
    public void init() {
        this.uploadPath = Paths.get(uploadWorkDir).resolve(WORK_IMAGE);
        this.uploadPath = Paths.get(uploadWorkDir).resolve(WORK_VIDEO);
    }

    @Override
    public void store(MultipartFile file, String identity, Page page) {
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());

        if (file.isEmpty()) {
            throw new IllegalArgumentException("Upload file is empty!");
        }
        if (fileName.contains("..")) {
            throw new IllegalArgumentException("Invalid file name: " + fileName);
        }
        PageImage pageImage = pageImageRepository
                .getByIdentity(identity)
                .orElseGet(PageImage::new);
        PageVideo pageVideo = pageVideoRepository
                .getByIdentity(identity)
                .orElseGet(PageVideo::new);
        //pageImage
        pageImage.setFileName(fileName);
        pageImage.setIdentity(identity);
        pageImage.setPage(page);
        pageImageRepository.save(pageImage);
        //pageVideo
        pageVideo.setFileName(fileName);
        pageVideo.setIdentity(identity);
        pageVideo.setPage(page);
        pageVideoRepository.save(pageVideo);
        try {
            Files.copy(
                    file.getInputStream(),
                    uploadPath.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException e) {
            System.out.println("파일 저장 실패 " + fileName + ", 원인: " + e);
            throw new RuntimeException("Failed to store file " + e);
        }
    }

    @Override
    public Resource loadAsResource(String fileName) {
        try {
            Path file = uploadPath.resolve(fileName);
            return new UrlResource(file.toUri());
        } catch (MalformedURLException e) {
            System.out.println("리소스가 로드되지 않았습니다" + e);
        }
        return null;
    }
}

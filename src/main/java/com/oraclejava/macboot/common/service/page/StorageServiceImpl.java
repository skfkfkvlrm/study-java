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
    private Path uploadImagePath;
    private Path uploadVideoPath;
    @Value("${upload.work-dir}")
    private String uploadImageWorkDir;
    @Value("${upload.work-dir}")
    private String uploadVideoWorkDir;


    @Autowired
    public StorageServiceImpl(PageImageRepository pageImageRepository, PageVideoRepository pageVideoRepository) {
        this.pageImageRepository = pageImageRepository;
        this.pageVideoRepository = pageVideoRepository;
    }

    @PostConstruct
    public void init() {
        this.uploadImagePath = Paths.get(uploadImageWorkDir).resolve(WORK_IMAGE);
        this.uploadVideoPath = Paths.get(uploadVideoWorkDir).resolve(WORK_VIDEO);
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
        //pageImage
        pageImage.setFileName(fileName);
        pageImage.setIdentity(identity);
        pageImage.setPage(page);
        pageImageRepository.save(pageImage);
        try {
            Files.copy(
                    file.getInputStream(),
                    uploadImagePath.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException e) {
            System.out.println("파일 저장 실패 " + fileName + ", 원인: " + e);
            throw new RuntimeException("Failed to store file " + e);
        }
    }

    @Override
    public void storeVideo(MultipartFile file, String identity, Page page) {
        String videoName = StringUtils.cleanPath(file.getOriginalFilename());

        if (file.isEmpty()) {
            throw new IllegalArgumentException("Upload file is empty!");
        }
        if (videoName.contains("..")) {
            throw new IllegalArgumentException("Invalid file name: " + videoName);
        }
        PageVideo pageVideo = pageVideoRepository
                .getByIdentity(identity)
                .orElseGet(PageVideo::new);
        //pageVideo
        pageVideo.setFileName(videoName);
        pageVideo.setIdentity(identity);
        pageVideo.setPage(page);
        pageVideoRepository.save(pageVideo);
        try {
            Files.copy(
                    file.getInputStream(),
                    uploadVideoPath.resolve(videoName),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException e) {
            System.out.println("파일 저장 실패 " + videoName + ", 원인: " + e);
            throw new RuntimeException("Failed to store file " + e);
        }
    }


    @Override
    public Resource loadAsResource(String fileName) {
        try {
            Path file = uploadImagePath.resolve(fileName);
            return new UrlResource(file.toUri());
        } catch (MalformedURLException e) {
            System.out.println("리소스가 로드되지 않았습니다" + e);
        }
        return null;
    }

    @Override
    public Resource loadVideoAsResource(String fileName) {
        try {
            Path file = uploadVideoPath.resolve(fileName);
            return new UrlResource(file.toUri());
        } catch (MalformedURLException e) {
            System.out.println("리소스가 로드되지 않았습니다" + e);
        }
        return null;
    }
}

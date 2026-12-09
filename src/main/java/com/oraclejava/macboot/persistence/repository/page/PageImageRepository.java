package com.oraclejava.macboot.persistence.repository.page;

import com.oraclejava.macboot.persistence.entity.page.PageImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PageImageRepository extends JpaRepository<PageImage, Long> {
    Optional<PageImage> getByIdentity(String identity);
}

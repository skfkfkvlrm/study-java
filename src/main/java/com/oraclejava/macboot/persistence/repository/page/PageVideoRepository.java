package com.oraclejava.macboot.persistence.repository.page;

import com.oraclejava.macboot.persistence.entity.page.PageVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PageVideoRepository extends JpaRepository<PageVideo, Long> {
    Optional<PageVideo> getByIdentity(String identity);
}
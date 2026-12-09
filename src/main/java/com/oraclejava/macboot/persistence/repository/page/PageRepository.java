package com.oraclejava.macboot.persistence.repository.page;

import com.oraclejava.macboot.persistence.entity.page.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PageRepository extends JpaRepository<Page, Long> {
    Optional<Page> getByUrl(String url);
}

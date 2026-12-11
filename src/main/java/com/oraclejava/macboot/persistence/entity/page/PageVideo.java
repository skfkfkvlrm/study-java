package com.oraclejava.macboot.persistence.entity.page;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PageVideo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private String identity;
    private String path;
    @ManyToOne
    private Page page;
}

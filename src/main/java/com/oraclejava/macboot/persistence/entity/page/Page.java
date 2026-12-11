package com.oraclejava.macboot.persistence.entity.page;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Page {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String url;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "parent_page_id")
    private Page parentPage;
    @OneToMany(mappedBy = "page")
    private List<PageText> pageTexts = new ArrayList<>();
    @OneToMany(mappedBy = "page")
    private List<PageImage> pageImages = new ArrayList<>();
    @OneToMany(mappedBy = "page")
    private List<PageVideo> pageVideos = new ArrayList<>();
}

package com.oraclejava.macboot.persistence.entity.page;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PageText {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;
    private String identity;
    @ManyToOne
    private Page page;
    @Enumerated(EnumType.STRING)
    private PageTextType type;
}

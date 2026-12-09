package com.oraclejava.macboot.persistence.entity.page;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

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
}

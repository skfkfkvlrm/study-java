package com.oraclejava.macboot.admin.form;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PageForm {
    @NotNull
    @Size(min = 2, max = 30)
    private String title;
    @NotNull
    private String url;
    private Long parentPageId;
}

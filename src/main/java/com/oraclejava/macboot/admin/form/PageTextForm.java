package com.oraclejava.macboot.admin.form;

import com.oraclejava.macboot.persistence.entity.page.PageTextType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageTextForm {
    @NotNull
    private String identity;
    @NotNull
    private String content;
    @NotNull
    private Long pageId;
    @NotNull
    private PageTextType type;
}

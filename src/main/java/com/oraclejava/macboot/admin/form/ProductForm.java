package com.oraclejava.macboot.admin.form;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductForm {
    private Long  productId;
    @NotEmpty
    private String title;
    @NotNull
    private Double price;
}

package com.oraclejava.macboot.common.service.macshop.api;

import com.oraclejava.macboot.admin.form.ProductForm;
import com.oraclejava.macboot.persistence.entity.macshop.Product;

import java.util.List;

public interface ProductService {
    void saveProduct(ProductForm productForm);
    List<Product> findAllProducts();
}

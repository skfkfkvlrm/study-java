package com.oraclejava.macboot.common.service.macshop;

import com.oraclejava.macboot.admin.form.ProductForm;
import com.oraclejava.macboot.common.service.macshop.api.ProductService;
import com.oraclejava.macboot.persistence.entity.macshop.Product;
import com.oraclejava.macboot.persistence.repository.macshop.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private ProductRepository productRepository;

    @Autowired
    public void setProductRepository(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    @Override
    public void saveProduct(ProductForm productForm) {
        Product product = new Product();
        product.setTitle(productForm.getTitle());
        product.setPrice(productForm.getPrice());

        productRepository.save(product);
    }

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }
}

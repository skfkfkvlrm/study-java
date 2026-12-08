package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.admin.form.ProductForm;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.repository.macshop.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@AdminController
@RequestMapping("/admin/product")
public class ProductController extends AdminAbstractController {

    private final ProductRepository productRepository;

    @Autowired
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @RequestMapping("/all")
    public String all(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("activeMenu", "product");
        return "admin/product/all";
    }

    @RequestMapping("/addProduct")
    public String addProduct(ProductForm productForm, Model model) {
        model.addAttribute("activeMenu", "product");
        return "admin/product/addProduct";
    }
}

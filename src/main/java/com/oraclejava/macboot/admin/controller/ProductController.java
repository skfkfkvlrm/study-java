package com.oraclejava.macboot.admin.controller;

import com.oraclejava.macboot.admin.controller.parent.AdminAbstractController;
import com.oraclejava.macboot.admin.form.ProductForm;
import com.oraclejava.macboot.common.service.macshop.api.ProductService;
import com.oraclejava.macboot.config.annotation.AdminController;
import com.oraclejava.macboot.persistence.repository.macshop.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@AdminController
@RequestMapping("/admin/product")
public class ProductController extends AdminAbstractController {

    private final ProductRepository productRepository;
    private final ProductService productService;

    @Autowired
    public ProductController(ProductRepository productRepository, ProductService productService) {
        this.productRepository = productRepository;
        this.productService = productService;
    }

    @RequestMapping("/all")
    public String all(Model model) {
        model.addAttribute("products", productService.findAllProducts());
        model.addAttribute("activeMenu", "product");
        return "/admin/product/all";
    }

    @RequestMapping("/addProduct")
    public String addProduct(ProductForm productForm, Model model) {
        model.addAttribute("activeMenu", "product");
        return "/admin/product/addProduct";
    }

    @PostMapping("/addProduct")
    public String addProductExec(@Valid ProductForm productForm, BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            productService.saveProduct(productForm);
        }
        return redirect("/admin/product/all");
    }
}

package com.oraclejava.macboot.front;


import com.oraclejava.macboot.common.service.macshop.api.ProductService;
import com.oraclejava.macboot.config.annotation.FrontController;
import com.oraclejava.macboot.front.controller.parent.FrontAbstractController;
import com.oraclejava.macboot.persistence.entity.macshop.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@FrontController
public class MacShopController extends FrontAbstractController {
    private final ProductService productService;

    @Autowired
    public MacShopController(ProductService productService) {
        this.productService = productService;
    }

    @RequestMapping("/products")
    public String mac(Model model) {
        List<Product> products = productService.findAllProducts();
        model.addAttribute("products", products);
        return "front/product";
    }
}

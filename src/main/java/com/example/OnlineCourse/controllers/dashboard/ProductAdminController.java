package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.product.ProductCreateDto;
import com.example.OnlineCourse.dtos.product.ProductUpdateDto;
import com.example.OnlineCourse.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class ProductAdminController {

    private final ProductService productService;

    @GetMapping("/shop-products")
    public String getAllProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin/product/index.html";
    }

    @GetMapping("/shop-products/create")
    public String createProductPage() {
        return "admin/product/create.html";
    }

    @PostMapping("/shop-products/create")
    public String createProduct(ProductCreateDto productCreate) {
        productService.createProduct(productCreate);
        return "redirect:/dashboard/shop-products";
    }

    @GetMapping("/shop-products/update/{id}")
    public String updateProductPage(@PathVariable long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        return "admin/product/update.html";
    }

    @PostMapping("/shop-products/update/{id}")
    public String updateProduct(@PathVariable long id, ProductUpdateDto productUpdate) {
        productService.updateProduct(id, productUpdate);
        return "redirect:/dashboard/shop-products";
    }

    @GetMapping("/shop-products/delete/{id}")
    public String deleteProduct(@PathVariable long id) {
        productService.deleteProductById(id);
        return "redirect:/dashboard/shop-products";
    }
}
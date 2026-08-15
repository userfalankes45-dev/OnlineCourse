package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.product.ProductCreateDto;
import com.example.OnlineCourse.dtos.product.ProductDashboardDto;
import com.example.OnlineCourse.dtos.product.ProductUpdateDto;
import com.example.OnlineCourse.models.Product;

import java.util.List;

public interface ProductService {
    boolean createProduct(ProductCreateDto productCreate);
    boolean updateProduct(Long id, ProductUpdateDto productUpdate);
    List<ProductDashboardDto> getAllProducts();
    Product getProductById(long id);
    boolean deleteProductById(long id);
    List<Product> getActiveProducts();
}
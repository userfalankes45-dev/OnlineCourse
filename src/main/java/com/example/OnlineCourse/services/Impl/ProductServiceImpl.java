package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.product.ProductCreateDto;
import com.example.OnlineCourse.dtos.product.ProductDashboardDto;
import com.example.OnlineCourse.dtos.product.ProductUpdateDto;
import com.example.OnlineCourse.models.Product;
import com.example.OnlineCourse.repository.ProductRepository;
import com.example.OnlineCourse.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import static groovyjarjarantlr4.v4.gui.GraphicsSupport.saveImage;

@Service
@RequiredArgsConstructor

public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;


    @Override
    public boolean createProduct(ProductCreateDto productCreate) {
        try {
            Product product = new Product();
            product.setName(productCreate.getName());
            product.setShortDescription(productCreate.getShortDescription());
            product.setDescription(productCreate.getDescription());
            product.setPrice(productCreate.getPrice());
            product.setDiscountPrice(productCreate.getDiscountPrice());
            product.setCategory(productCreate.getCategory());
            product.setQuantity(productCreate.getQuantity());
            product.setActive(productCreate.isActive());
            product.setCreatedDate(LocalDateTime.now());
            product.setCashbackPercentage(0);

            MultipartFile file = productCreate.getImage();
            if (file != null && !file.isEmpty()) {
                product.setImage(saveImage(file));
            }

            productRepository.save(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateProduct(Long id, ProductUpdateDto productUpdate) {
        try {
            Product product = productRepository.findById(id).orElseThrow();
            product.setName(productUpdate.getName());
            product.setShortDescription(productUpdate.getShortDescription());
            product.setDescription(productUpdate.getDescription());
            product.setPrice(productUpdate.getPrice());
            product.setDiscountPrice(productUpdate.getDiscountPrice());
            product.setCategory(productUpdate.getCategory());
            product.setQuantity(productUpdate.getQuantity());
            product.setActive(productUpdate.isActive());

            MultipartFile file = productUpdate.getImage();
            if (file != null && !file.isEmpty()) {
                product.setImage(saveImage(file));
            }

            productRepository.save(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }    }

    @Override
    public List<ProductDashboardDto> getAllProducts() {
        return productRepository.findAll().stream().map(product -> {
            ProductDashboardDto dto = new ProductDashboardDto();
            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setImage(product.getImage());
            dto.setPrice(product.getPrice());
            dto.setDiscountPrice(product.getDiscountPrice());
            dto.setCategory(product.getCategory());
            dto.setQuantity(product.getQuantity());
            dto.setActive(product.getActive());
            return dto;
        }).toList();
    }

    @Override
    public Product getProductById(long id) {
        return productRepository.findById(id).orElseThrow();
    }

    @Override
    public boolean deleteProductById(long id) {
        try {
            Product product = productRepository.findById(id).orElseThrow();
            productRepository.delete(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    private String saveImage(MultipartFile file) {
        try {
            String uploadDir = "uploads/products/";
            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File destination = new File(uploadDir + fileName).getAbsoluteFile();

            file.transferTo(destination);

            return "/uploads/products/" + fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }



    }
    }


package com.example.E_commerce.service;

import com.example.E_commerce.entity.Product;
import com.example.E_commerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    private final String UPLOAD_DIR = "uploads/products/";




    public Product addProductWithImage(Product product, MultipartFile file) throws IOException {

        if (file != null && !file.isEmpty()) {

            Path uploadPath =
                    Paths.get("D:/E-commerce project/E-commerce/uploads/products/");

            if (!Files.exists(uploadPath))
                Files.createDirectories(uploadPath);

            String fileName =
                    UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path filePath =
                    uploadPath.resolve(fileName);

            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            product.setImageUrl("/uploads/products/" + fileName);
        }

        return productRepository.save(product);
    }




    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }




    public Product getProductById(Long id) {
        return productRepository
                .findById(id)
                .orElse(null);
    }




    public Product updateProductWithImage(
            Long id,
            Product newProduct,
            MultipartFile image
    ) throws IOException {

        Product existing =
                productRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Product not found"));

        existing.setName(newProduct.getName());
        existing.setDescription(newProduct.getDescription());
        existing.setPrice(newProduct.getPrice());
        existing.setStock(newProduct.getStock());


        if (image != null && !image.isEmpty()) {

            Path uploadPath =
                    Paths.get(UPLOAD_DIR);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName =
                    UUID.randomUUID()
                            + "_" + image.getOriginalFilename();

            Path filePath =
                    uploadPath.resolve(fileName);

            Files.copy(
                    image.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            existing.setImageUrl(
                    "/" + UPLOAD_DIR + fileName
            );
        }

        return productRepository.save(existing);
    }




    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
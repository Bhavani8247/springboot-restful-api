package com.bhavani.springboot_restful_api.service;

import com.bhavani.springboot_restful_api.dto.ProductDTO;
import com.bhavani.springboot_restful_api.model.Product;
import com.bhavani.springboot_restful_api.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Create Product
    public Product createProduct(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());

        return productRepository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product By Id
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // Update Product
    public Product updateProduct(Long id, ProductDTO productDTO) {

        Product product = productRepository.findById(id).orElse(null);

        if (product != null) {
            product.setName(productDTO.getName());
            product.setPrice(productDTO.getPrice());

            return productRepository.save(product);
        }

        return null;
    }

    // Delete Product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

}
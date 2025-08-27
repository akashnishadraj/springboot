package com.nishadraj.springEcom.service;

import com.nishadraj.springEcom.model.Product;
import com.nishadraj.springEcom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;
    public List<Product> getAllProduct() {
        return productRepo.findAll();
    }

    public Optional<Product> getProduct(int id) {
        return productRepo.findById(id);
    }

    public Optional<Product> addOrUpdateProduct(Product product) {
        productRepo.save(product);
        return productRepo.findById(product.getId());
    }

    public Optional<Product> addOrUpdateProductWithImage(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        productRepo.save(product);
        return productRepo.findById(product.getId());
    }

    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }

    public List<Product> searchProduct(String value) {

        return productRepo.searchProducts(value);
    }
}

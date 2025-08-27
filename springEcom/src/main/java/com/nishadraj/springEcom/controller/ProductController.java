package com.nishadraj.springEcom.controller;

import com.nishadraj.springEcom.model.Product;
import com.nishadraj.springEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {
    @Autowired
    ProductService productService;
    @GetMapping("/products")
    public ResponseEntity<List<Product>>getAllProduct()
    {
        return new ResponseEntity<> (productService.getAllProduct(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product>getProduct(@PathVariable("id") int id){
        Optional<Product> product = productService.getProduct(id);

        return product
                .map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
//    @PostMapping("/product")
//    public ResponseEntity<Product> saveProduct(@RequestBody Product product){
//        Optional<Product> savedProduct= productService.addOrUpdateProduct(product);
//        return savedProduct
//                .map(value -> new ResponseEntity<>(value, HttpStatus.OK))
//                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_MODIFIED));
//    }

    @PostMapping("/product")
    public ResponseEntity<Product> saveProductWithImage(@RequestPart Product product, @RequestPart MultipartFile imageFile) {

        Optional<Product> savedProduct= null;
        try {
            savedProduct = productService.addOrUpdateProductWithImage(product,imageFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return savedProduct
                .map(value -> new ResponseEntity<>(value, HttpStatus.CREATED))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_MODIFIED));
    }

    @PutMapping(
            value = "/product/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") int id,
            @RequestPart("product") Product product, // JSON part
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile // optional
    ) throws IOException {
        Optional<Product> savedProduct= null;
        try {
            savedProduct = productService.addOrUpdateProductWithImage(product,imageFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return savedProduct
                .map(value -> new ResponseEntity<>(value, HttpStatus.CREATED))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_MODIFIED));

    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]>getImage(@PathVariable int id ){
        Optional<Product> product= productService.getProduct(id);

        return  new ResponseEntity<>(product.get().getImageData(), HttpStatus.OK);
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable("id") int id){
        productService.deleteProduct(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam("keyword") String keyword) {
        return new ResponseEntity<>(productService.searchProduct(keyword), HttpStatus.OK);
    }
}

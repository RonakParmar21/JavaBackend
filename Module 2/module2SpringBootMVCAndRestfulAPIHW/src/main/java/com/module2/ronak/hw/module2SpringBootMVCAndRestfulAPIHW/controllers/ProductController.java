package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.controllers;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.ProductDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping(path = "/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable(name = "productId") Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProduct());
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createNewProduct(@RequestBody @Valid ProductDTO newProductDetails) {
        return new ResponseEntity<>(productService.createNewProduct(newProductDetails), HttpStatus.CREATED);
    }

    @PutMapping(path = "/{productId}")
    public ResponseEntity<ProductDTO> updateExistingProductById(@RequestBody @Valid ProductDTO newDetails, @PathVariable(name = "productId") Long id) {
        return ResponseEntity.ok(productService.updateProductById(id, newDetails));
    }

    @DeleteMapping(path = "/{productId}")
    public ResponseEntity<Void> deleteProductById(@PathVariable(name = "productId") Long id) {
        productService.deleteProductById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping(path = "/{productId}")
    public ResponseEntity<ProductDTO> updatePartialProductById(@RequestBody Map<String, Object> updates,
                                                               @PathVariable(name = "productId") Long id) {
        return ResponseEntity.ok(productService.updatePartialProductById(id, updates));
    }
}

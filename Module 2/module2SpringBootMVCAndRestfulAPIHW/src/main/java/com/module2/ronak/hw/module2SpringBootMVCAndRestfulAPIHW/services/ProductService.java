package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.services;

import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.dto.ProductDTO;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities.ProductEntity;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.exceptions.ResourceNotFoundException;
import com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;

    public ProductService(ModelMapper modelMapper, ProductRepository productRepository) {
        this.modelMapper = modelMapper;
        this.productRepository = productRepository;
    }

    public ProductDTO getProductById(Long id) {
        return productRepository.findById(id)
                .map(productEntity -> modelMapper.map(productEntity, ProductDTO.class))
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public List<ProductDTO> getAllProduct() {
        return productRepository.findAll()
                .stream()
                .map(productEntity -> modelMapper.map(productEntity, ProductDTO.class))
                .collect(Collectors.toList());
    }

    public ProductDTO createNewProduct(ProductDTO newProduct) {
        ProductEntity toSaveProduct = modelMapper.map(newProduct, ProductEntity.class);
        toSaveProduct.setId(null);
        ProductEntity savedProduct = productRepository.save(toSaveProduct);
        return modelMapper.map(savedProduct, ProductDTO.class);
    }

    public void deleteProductById(Long id) {
        boolean exists = productRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Product is not found with id: " + id);
        productRepository.deleteById(id);
    }

    public ProductDTO updateProductById(Long id, ProductDTO newProductDetails) {
        ProductEntity existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        newProductDetails.setId(id);
        modelMapper.map(newProductDetails, existingProduct);

        ProductEntity savedProduct = productRepository.save(existingProduct);
        return modelMapper.map(savedProduct, ProductDTO.class);
        /*
        boolean exists = productRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Product is not found with id: " + id);

        ProductEntity toUpdateProduct = modelMapper.map(newProductDetails, ProductEntity.class);
        toUpdateProduct.setId(id);
        ProductEntity updatedProduct = productRepository.save(toUpdateProduct);

        return modelMapper.map(updatedProduct, ProductDTO.class);
         */
    }

    public ProductDTO updatePartialProductById(Long id, Map<String, Object> newUpdates) {
        ProductEntity existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        newUpdates.forEach((field, value) -> {
            switch (field) {
                case "productName" -> existingProduct.setProductName((String) value);
                case "qty" -> existingProduct.setQty((Integer) value);
                case "price" -> existingProduct.setPrice(Double.valueOf(value.toString()));
            }
        });

        ProductEntity savedProduct = productRepository.save(existingProduct);
        return modelMapper.map(savedProduct, ProductDTO.class);
    }
}

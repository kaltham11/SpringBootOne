package com.codeline.IMS.Services;

import com.codeline.IMS.DTO.ProductDto;
import com.codeline.IMS.Entities.Product;
import com.codeline.IMS.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public Product saveProduct(ProductDto productDto) {
        Product product = new Product();
        product.setProductName(productDto.getProductName());
        product.setCategory(productDto.getCategory());
        product.setPrice(productDto.getPrice());
        product.setAvailableQuantity(productDto.getAvailableQuantity());

        product.setCreateDate(new Date());
        product.setIsActive(Boolean.TRUE);
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll().stream().filter(product -> product.getIsActive()).toList();
    }

    public Product getById(Integer id) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            return existingProduct;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Product updateProduct(Integer id, ProductDto productDot) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            existingProduct.setProductName(productDot.getProductName());
            existingProduct.setCategory(productDot.getCategory());
            existingProduct.setPrice(productDot.getPrice());
            existingProduct.setAvailableQuantity(productDot.getAvailableQuantity());

            existingProduct.setUpdateDate(new Date());
            return productRepository.save(existingProduct);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Product deleteProduct(Integer id) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            existingProduct.setUpdateDate(new Date());
            existingProduct.setIsActive(Boolean.FALSE);
            return productRepository.save(existingProduct);
        } else {
            throw new Exception("BAD REQUEST");
        }

    }

}
package com.codeline.IMS.Controller;

import com.codeline.IMS.DTO.ProductDto;
import com.codeline.IMS.Entities.Product;
import com.codeline.IMS.Services.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("create")
    public Product create(@Valid @RequestBody ProductDto requestObj) {
        return productService.saveProduct(requestObj);
    }

    @GetMapping("getAll")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("getById")
    public Product getById(@RequestParam Integer id) throws Exception {
        return productService.getById(id);
    }

    @PutMapping("update/{id}")
    public Product updateProduct(@PathVariable Integer id, @Valid @RequestBody ProductDto updateObjFromUser) throws Exception {
        return productService.updateProduct(id, updateObjFromUser);

    }

    @DeleteMapping("delete/{id}")
    public String deleteProduct(@PathVariable Integer id) throws Exception {
        productService.deleteProduct(id);
        return "Success";
    }

}


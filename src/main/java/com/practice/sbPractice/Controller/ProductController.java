package com.practice.sbPractice.Controller;


import com.practice.sbPractice.Entity.Product;
import com.practice.sbPractice.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RequestMapping("/pdt")

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/{id}")
    public Optional<Product> getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product){
        product.setId(id);
        return productService.saveProduct(product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        boolean isDeleted=productService.deleteProductById(id);
        if(isDeleted){
            return "Product Deleted Successfully";
        }
        else{
            return "Product by ID"+id+" does not exist !";
        }
    }


    @GetMapping
    public Optional<List<Product>> getAllProducts(){
        return productService.getAllProducts();
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product){
        return productService.saveProduct(product);
    }

}

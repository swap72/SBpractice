package com.practice.sbPractice.Service;

import com.practice.sbPractice.Entity.Product;
import com.practice.sbPractice.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Optional<List<Product>> getAllProducts(){
        List<Product> products=productRepository.findAll();
        return products.isEmpty() ? Optional.empty() : Optional.of(products);
    }

    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }

    public boolean deleteProductById(Long id){
        if(productRepository.existsById(id)){
            productRepository.deleteById(id);
            return true;
        }
        else{
            return false;
        }
    }


    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

}

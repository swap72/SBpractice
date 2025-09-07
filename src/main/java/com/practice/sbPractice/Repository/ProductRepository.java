package com.practice.sbPractice.Repository;

import com.practice.sbPractice.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {

}

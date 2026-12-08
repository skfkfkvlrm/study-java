package com.oraclejava.macboot.persistence.repository.macshop;

import com.oraclejava.macboot.persistence.entity.macshop.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}

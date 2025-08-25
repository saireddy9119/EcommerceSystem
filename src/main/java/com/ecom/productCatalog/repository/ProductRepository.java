package com.ecom.productCatalog.repository;

import com.ecom.productCatalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}

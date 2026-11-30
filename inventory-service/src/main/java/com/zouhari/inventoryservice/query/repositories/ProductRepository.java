package com.zouhari.inventoryservice.query.repositories;

import com.zouhari.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface ProductRepository extends JpaRepository<Product, String> {}

package com.zouhari.customerservice.query.repositories;

import com.zouhari.customerservice.query.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface CustomerRepository extends JpaRepository<Customer, String> {}

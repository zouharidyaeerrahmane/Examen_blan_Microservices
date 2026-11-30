package com.zouhari.orderservice.query.repositories;

import com.zouhari.orderservice.query.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface OrderRepository extends JpaRepository<Order,String> {}

package com.zouhari.orderservice.model;

import java.math.BigDecimal;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record ProductRef(String id, String name, BigDecimal price, int stockQuantity, String status) {}

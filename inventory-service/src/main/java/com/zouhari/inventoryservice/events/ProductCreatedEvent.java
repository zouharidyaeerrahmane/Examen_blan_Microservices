package com.zouhari.inventoryservice.events;

import java.math.BigDecimal;
import com.zouhari.inventoryservice.enums.*;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record ProductCreatedEvent(String id, String name, BigDecimal price, int stockQuantity, ProductStatus status, String categoryId) {}

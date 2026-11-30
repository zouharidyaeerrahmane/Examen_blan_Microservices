package com.zouhari.inventoryservice.command.dto;

import java.math.BigDecimal;
import com.zouhari.inventoryservice.enums.*;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record ProductRequestDTO(String name, BigDecimal price, int stockQuantity, ProductStatus status, String categoryId) {}

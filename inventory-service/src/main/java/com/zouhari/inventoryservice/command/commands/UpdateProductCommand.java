package com.zouhari.inventoryservice.command.commands;

import java.math.BigDecimal;
import com.zouhari.inventoryservice.enums.*;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record UpdateProductCommand(@TargetAggregateIdentifier String id, String name, BigDecimal price, int stockQuantity, ProductStatus status, String categoryId) {}

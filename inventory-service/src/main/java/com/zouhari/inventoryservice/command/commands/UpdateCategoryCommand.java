package com.zouhari.inventoryservice.command.commands;

import java.math.BigDecimal;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record UpdateCategoryCommand(@TargetAggregateIdentifier String id, String name, String description) {}

package com.zouhari.orderservice.command.commands;

import com.zouhari.orderservice.model.OrderLineData;
import com.zouhari.orderservice.enums.OrderStatus;
import java.time.*;
import java.util.List;
import java.math.BigDecimal;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record CreateOrderCommand(@TargetAggregateIdentifier String id, String customerId, Instant orderDate, LocalDate deliveryDate, String deliveryAddress, List<OrderLineData> lines) {}

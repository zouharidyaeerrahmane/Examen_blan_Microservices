package com.zouhari.orderservice.events;

import com.zouhari.orderservice.model.OrderLineData;
import com.zouhari.orderservice.enums.OrderStatus;
import java.time.*;
import java.util.List;
import java.math.BigDecimal;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record OrderCreatedEvent(String id, String customerId, Instant orderDate, LocalDate deliveryDate, String deliveryAddress, List<OrderLineData> lines, BigDecimal totalAmount) {}

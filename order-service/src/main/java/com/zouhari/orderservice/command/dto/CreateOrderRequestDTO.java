package com.zouhari.orderservice.command.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record CreateOrderRequestDTO(String customerId, LocalDate deliveryDate, String deliveryAddress, List<OrderLineRequestDTO> lines) {}

package com.zouhari.orderservice.command.dto;

import com.zouhari.orderservice.enums.OrderStatus;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record ChangeOrderStatusRequestDTO(OrderStatus status) {}

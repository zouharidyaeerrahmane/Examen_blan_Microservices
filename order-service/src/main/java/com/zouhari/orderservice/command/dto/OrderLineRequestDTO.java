package com.zouhari.orderservice.command.dto;

import java.math.BigDecimal;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record OrderLineRequestDTO(String productId, int quantity, BigDecimal discount) {}

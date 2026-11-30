package com.zouhari.orderservice.command.dto;

import java.util.List;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record UpdateOrderLinesRequestDTO(List<OrderLineRequestDTO> lines) {}

package com.zouhari.analyticsservice.model;

import java.math.BigDecimal;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record OrderStats(long count, BigDecimal totalAmount) {
    public OrderStats add(BigDecimal amount) { return new OrderStats(count + 1, totalAmount.add(amount)); }
}

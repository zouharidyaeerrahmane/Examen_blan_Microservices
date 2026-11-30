package com.zouhari.orderservice.model;

import java.math.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record OrderLineData(String id, String productId, int quantity, BigDecimal unitPrice, BigDecimal discount) {
    public BigDecimal netAmount() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity))
            .multiply(BigDecimal.ONE.subtract(discount.movePointLeft(2))).setScale(2, RoundingMode.HALF_UP);
    }
}

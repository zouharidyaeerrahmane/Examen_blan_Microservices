package com.zouhari.analyticsservice.events;

import java.math.BigDecimal;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record OrderActivatedEvent(String id, BigDecimal totalAmount, long activatedAt) {}

package com.zouhari.analyticsservice.model;

import java.math.BigDecimal;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record WindowStats(long windowStart, long windowEnd, long count, BigDecimal totalAmount) {}

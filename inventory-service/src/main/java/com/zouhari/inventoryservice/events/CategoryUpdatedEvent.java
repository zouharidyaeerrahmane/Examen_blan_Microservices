package com.zouhari.inventoryservice.events;

import java.math.BigDecimal;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record CategoryUpdatedEvent(String id, String name, String description) {}

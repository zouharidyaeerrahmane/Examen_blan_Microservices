package com.zouhari.customerservice.events;

import java.math.BigDecimal;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record CustomerUpdatedEvent(String id, String name, String address, String email, String phone) {}

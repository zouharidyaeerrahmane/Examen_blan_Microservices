package com.zouhari.customerservice.events;



/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record CustomerCreatedEvent(String id, String name, String address, String email, String phone) {}

package com.zouhari.customerservice.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record CreateCustomerCommand(@TargetAggregateIdentifier String id, String name, String address, String email, String phone) {}

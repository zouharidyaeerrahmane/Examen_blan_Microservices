package com.zouhari.customerservice.command.commands;

import java.math.BigDecimal;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public record UpdateCustomerCommand(@TargetAggregateIdentifier String id, String name, String address, String email, String phone) {}

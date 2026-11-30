package com.zouhari.customerservice.command.aggregates;

import java.math.BigDecimal;
import com.zouhari.customerservice.command.commands.*;
import com.zouhari.customerservice.events.*;
import org.axonframework.spring.stereotype.Aggregate;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
    protected CustomerAggregate() {}
    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        validate(command.name(), command.address(), command.email(), command.phone());
        apply(new CustomerCreatedEvent(command.id(), command.name(), command.address(), command.email(), command.phone()));
    }
    @CommandHandler
    public void handle(UpdateCustomerCommand command) {
        validate(command.name(), command.address(), command.email(), command.phone());
        apply(new CustomerUpdatedEvent(command.id(), command.name(), command.address(), command.email(), command.phone()));
    }
    private void validate(String name, String address, String email, String phone) {
        if (name == null || name.isBlank() || name.length() > 255 || address == null || address.isBlank() || address.length() > 255 || email == null || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+") || email.length() > 255 || phone == null || !phone.matches("[+0-9 ()-]{5,30}")) throw new IllegalArgumentException("Invalid customer details");
    }
    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        id = event.id();
        this.name = event.name();
        this.address = event.address();
        this.email = event.email();
        this.phone = event.phone();
    }
    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        this.name = event.name();
        this.address = event.address();
        this.email = event.email();
        this.phone = event.phone();
    }
}

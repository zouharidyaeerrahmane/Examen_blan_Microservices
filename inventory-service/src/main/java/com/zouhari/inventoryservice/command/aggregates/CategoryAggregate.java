package com.zouhari.inventoryservice.command.aggregates;

import java.math.BigDecimal;
import com.zouhari.inventoryservice.command.commands.*;
import com.zouhari.inventoryservice.events.*;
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
public class CategoryAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String description;
    protected CategoryAggregate() {}
    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        validate(command.name(), command.description());
        apply(new CategoryCreatedEvent(command.id(), command.name(), command.description()));
    }
    @CommandHandler
    public void handle(UpdateCategoryCommand command) {
        validate(command.name(), command.description());
        apply(new CategoryUpdatedEvent(command.id(), command.name(), command.description()));
    }
    private void validate(String name, String description) {
        if (name == null || name.isBlank() || name.length() > 255 || description == null || description.length() > 500) throw new IllegalArgumentException("Invalid category");
    }
    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        id = event.id();
        this.name = event.name();
        this.description = event.description();
    }
    @EventSourcingHandler
    public void on(CategoryUpdatedEvent event) {
        this.name = event.name();
        this.description = event.description();
    }
}

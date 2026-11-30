package com.zouhari.inventoryservice.command.aggregates;

import java.math.BigDecimal;
import com.zouhari.inventoryservice.enums.*;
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
public class ProductAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private BigDecimal price;
    private int stockQuantity;
    private ProductStatus status;
    private String categoryId;
    protected ProductAggregate() {}
    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        validate(command.name(), command.price(), command.stockQuantity(), command.status(), command.categoryId());
        apply(new ProductCreatedEvent(command.id(), command.name(), command.price(), command.stockQuantity(), command.status(), command.categoryId()));
    }
    @CommandHandler
    public void handle(UpdateProductCommand command) {
        validate(command.name(), command.price(), command.stockQuantity(), command.status(), command.categoryId());
        apply(new ProductUpdatedEvent(command.id(), command.name(), command.price(), command.stockQuantity(), command.status(), command.categoryId()));
    }
    private void validate(String name, BigDecimal price, int stockQuantity, ProductStatus status, String categoryId) {
        if (name == null || name.isBlank() || name.length() > 255 || price == null || price.signum() < 0 || price.scale() > 2 || (long) price.precision() - price.scale() > 17 || stockQuantity < 0 || status == null || categoryId == null || categoryId.isBlank()) throw new IllegalArgumentException("Invalid product");
        if (status == ProductStatus.AVAILABLE && stockQuantity == 0 || status == ProductStatus.OUT_OF_STOCK && stockQuantity != 0) throw new IllegalArgumentException("Stock and status mismatch");
    }
    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        id = event.id();
        this.name = event.name();
        this.price = event.price();
        this.stockQuantity = event.stockQuantity();
        this.status = event.status();
        this.categoryId = event.categoryId();
    }
    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {
        this.name = event.name();
        this.price = event.price();
        this.stockQuantity = event.stockQuantity();
        this.status = event.status();
        this.categoryId = event.categoryId();
    }
}

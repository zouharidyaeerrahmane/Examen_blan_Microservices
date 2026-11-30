package com.zouhari.orderservice.command.aggregates;

import com.zouhari.orderservice.model.OrderLineData;
import com.zouhari.orderservice.enums.OrderStatus;
import java.time.*;
import java.util.List;
import java.math.BigDecimal;
import com.zouhari.orderservice.command.commands.*;
import com.zouhari.orderservice.events.*;
import org.axonframework.spring.stereotype.Aggregate;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;
import java.util.HashSet;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Aggregate
public class OrderAggregate {
    @AggregateIdentifier private String id;
    private String customerId;
    private Instant orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLineData> lines;
    private BigDecimal totalAmount;
    protected OrderAggregate() {}

    @CommandHandler
    public OrderAggregate(CreateOrderCommand c) {
        if (c.customerId() == null || c.customerId().isBlank() || c.orderDate() == null || c.deliveryDate() == null || c.deliveryDate().isBefore(c.orderDate().atZone(ZoneOffset.UTC).toLocalDate()) || c.deliveryAddress() == null || c.deliveryAddress().isBlank() || c.deliveryAddress().length() > 255)
            throw new IllegalArgumentException("Invalid order details");
        BigDecimal total = validateLines(c.lines());
        apply(new OrderCreatedEvent(c.id(), c.customerId(), c.orderDate(), c.deliveryDate(), c.deliveryAddress(), List.copyOf(c.lines()), total));
    }
    @CommandHandler
    public void handle(UpdateOrderLinesCommand c) {
        if (status != OrderStatus.CREATED) throw new IllegalStateException("Only created orders can be edited");
        BigDecimal total = validateLines(c.lines());
        apply(new OrderLinesUpdatedEvent(id, List.copyOf(c.lines()), total));
    }
    @CommandHandler
    public void handle(ChangeOrderStatusCommand c) {
        boolean allowed = switch (status) {
            case CREATED -> c.status() == OrderStatus.ACTIVATED || c.status() == OrderStatus.ABANDONED;
            case ACTIVATED -> c.status() == OrderStatus.PREPARING || c.status() == OrderStatus.ABANDONED;
            case PREPARING -> c.status() == OrderStatus.SHIPPED;
            case SHIPPED -> c.status() == OrderStatus.DELIVERED;
            default -> false;
        };
        if (!allowed) throw new IllegalStateException("Invalid order status transition");
        if (c.status() == OrderStatus.ACTIVATED) apply(new OrderActivatedEvent(id, totalAmount, c.changedAt()));
        else apply(new OrderStatusChangedEvent(id, c.status(), c.changedAt()));
    }
    private BigDecimal validateLines(List<OrderLineData> values) {
        if (values == null || values.isEmpty() || values.size() > 100) throw new IllegalArgumentException("Order requires 1 to 100 lines");
        var products = new HashSet<String>();
        BigDecimal total = new BigDecimal("0.00");
        for (var line : values) {
            if (line == null || line.id() == null || line.productId() == null || !products.add(line.productId()) || line.quantity() <= 0 || line.unitPrice() == null || line.unitPrice().signum() < 0 || line.unitPrice().scale() > 2 || line.discount() == null || line.discount().signum() < 0 || line.discount().compareTo(new BigDecimal("100")) > 0 || line.discount().scale() > 2)
                throw new IllegalArgumentException("Invalid or duplicate order line");
            total = total.add(line.netAmount());
        }
        if (total.precision() > 19) throw new IllegalArgumentException("Order amount too large");
        return total;
    }
    @EventSourcingHandler public void on(OrderCreatedEvent e) {
        id=e.id(); customerId=e.customerId(); orderDate=e.orderDate(); deliveryDate=e.deliveryDate();
        deliveryAddress=e.deliveryAddress(); lines=e.lines(); totalAmount=e.totalAmount(); status=OrderStatus.CREATED;
    }
    @EventSourcingHandler public void on(OrderLinesUpdatedEvent e) { lines=e.lines(); totalAmount=e.totalAmount(); }
    @EventSourcingHandler public void on(OrderActivatedEvent e) { status=OrderStatus.ACTIVATED; }
    @EventSourcingHandler public void on(OrderStatusChangedEvent e) { status=e.status(); }
}

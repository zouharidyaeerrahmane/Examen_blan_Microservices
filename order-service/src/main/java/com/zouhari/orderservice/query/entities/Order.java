package com.zouhari.orderservice.query.entities;

import com.zouhari.orderservice.model.OrderLineData;
import com.zouhari.orderservice.enums.OrderStatus;
import java.time.*;
import java.util.List;
import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Entity
@Table(name="customer_orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Order {
    @Id private String id;
    private String customerId;
    private Instant orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    @Enumerated(EnumType.STRING) private OrderStatus status;
    @Column(precision=19,scale=2) private BigDecimal totalAmount;
    @ElementCollection(fetch=FetchType.EAGER)
    @CollectionTable(name="order_lines", joinColumns=@JoinColumn(name="order_id"))
    @OrderColumn(name="line_index")
    private List<OrderLine> lines = new ArrayList<>();
}

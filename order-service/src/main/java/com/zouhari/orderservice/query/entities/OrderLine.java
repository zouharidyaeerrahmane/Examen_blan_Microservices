package com.zouhari.orderservice.query.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderLine {
    @Column(name="line_id", nullable=false) private String id;
    private String productId;
    private int quantity;
    @Column(precision=19,scale=2) private BigDecimal unitPrice;
    @Column(precision=5,scale=2) private BigDecimal discount;
}

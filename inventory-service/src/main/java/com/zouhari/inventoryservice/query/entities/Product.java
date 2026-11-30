package com.zouhari.inventoryservice.query.entities;

import java.math.BigDecimal;
import com.zouhari.inventoryservice.enums.*;
import jakarta.persistence.*;
import lombok.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Entity
@Table(name="products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Product {
    @Id private String id;
    private String name;
    @Column(precision=19, scale=2)
    private BigDecimal price;
    private int stockQuantity;
    @Enumerated(EnumType.STRING)
    private ProductStatus status;
    private String categoryId;
}

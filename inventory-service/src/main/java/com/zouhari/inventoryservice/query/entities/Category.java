package com.zouhari.inventoryservice.query.entities;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Entity
@Table(name="categories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Category {
    @Id private String id;
    private String name;
    @Column(length=500)
    private String description;
}

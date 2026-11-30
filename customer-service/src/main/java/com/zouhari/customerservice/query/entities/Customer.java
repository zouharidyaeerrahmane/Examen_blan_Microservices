package com.zouhari.customerservice.query.entities;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
@Entity
@Table(name="customers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Customer {
    @Id private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
}

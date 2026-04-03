package com.indore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "order")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status; //created, paid,
    private double totalAmount;
    @Column(updatable = false)
    private LocalDateTime createdAt;
    private String customerEmail;
    private String paymentStatus;
    private String paymentMethod;//Cash, Card, Upi
    private String customerName;
    private String customerPhone;


    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            fetch=FetchType.LAZY
    )
    private List<OrderItem> items = new ArrayList();


}

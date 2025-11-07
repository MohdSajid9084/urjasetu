package com.sajid.UrjaSetu.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private String transactionId;
    private double amount;
    private String paymentMode; // UPI, Bank
    private String status; // SUCCESS, FAILED, PENDING
    private LocalDateTime paymentDate;
}

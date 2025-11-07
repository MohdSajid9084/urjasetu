package com.sajid.UrjaSetu.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;     // Unique reference ID from Razorpay/Cashfree
    private Double amount;            // Transaction amount
    private String status;            // SUCCESS / FAILED / PENDING
    private String paymentMode;       // UPI / BANK / WALLET etc.
    private LocalDateTime transactionDate;

    @ManyToOne
    @JoinColumn(name = "farmer_id")
    private Farmer farmer;

    @ManyToOne
    @JoinColumn(name = "buyer_id")
    private Buyer buyer;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @OneToOne
    @JoinColumn(name = "payment_id")
    private Payment payment;
//
//    public void setOrderId(Long orderId) {
//    }
//
//    public void setBuyerId(Long buyerId) {
//    }
//
//    public void setFarmerId(Long farmerId) {
//    }
//
//    public void setPaymentMethod(String paymentMethod) {
//    }
//
//    public void setPaymentStatus(String paymentStatus) {
//    }
}

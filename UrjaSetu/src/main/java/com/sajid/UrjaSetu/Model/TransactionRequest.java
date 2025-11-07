package com.sajid.UrjaSetu.Model;


import lombok.Data;

@Data
public class TransactionRequest {
    private Order order;
    private Buyer buyer;
    private Farmer farmer;
    private Payment payment;
    private Double amount;
    private String paymentMode;
}

package com.sajid.UrjaSetu.Service;

import com.sajid.UrjaSetu.Repos.TransactionRepository;
import com.sajid.UrjaSetu.Model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    // ✅ Process Payment (Simulation)
    public Transaction processPayment(Order order, Buyer buyer, Farmer farmer, Payment payment, Double amount, String paymentMode) {

        String transactionId = "TXN" + System.currentTimeMillis();
        String status = "SUCCESS";  // Simulated success

        Transaction transaction = new Transaction();
        transaction.setTransactionId(transactionId);
        transaction.setAmount(amount);
        transaction.setStatus(status);
        transaction.setPaymentMode(paymentMode);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setOrder(order);
        transaction.setBuyer(buyer);
        transaction.setFarmer(farmer);
        transaction.setPayment(payment);

        return transactionRepository.save(transaction);
    }

    // ✅ Refund Logic
    public Transaction processRefund(Long transactionId) {
        return transactionRepository.findById(transactionId).map(tx -> {
            tx.setStatus("REFUNDED");
            return transactionRepository.save(tx);
        }).orElse(null);
    }
}

package com.sajid.UrjaSetu.Controller;

import com.sajid.UrjaSetu.Model.Transaction;
import com.sajid.UrjaSetu.Model.TransactionRequest;
import com.sajid.UrjaSetu.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // ✅ Process a new transaction
    @PostMapping("/process")
    public ResponseEntity<Transaction> processTransaction(@RequestBody TransactionRequest request) {
        Transaction transaction = transactionService.processPayment(
                request.getOrder(),
                request.getBuyer(),
                request.getFarmer(),
                request.getPayment(),
                request.getAmount(),
                request.getPaymentMode()
        );
        return ResponseEntity.ok(transaction);
    }

    // ✅ Refund an existing transaction
    @PutMapping("/refund/{transactionId}")
    public ResponseEntity<Transaction> refundTransaction(@PathVariable Long transactionId) {
        Transaction refunded = transactionService.processRefund(transactionId);
        if (refunded == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(refunded);
    }
}

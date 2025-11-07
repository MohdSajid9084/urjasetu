package com.sajid.UrjaSetu.Service;

import com.sajid.UrjaSetu.Model.Payment;
import com.sajid.UrjaSetu.Repos.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // ➕ Add or Update Payment
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    // 🧾 Get All Payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // 🔍 Get Payment by ID
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    // 🔍 Get Payments by Order ID
    public List<Payment> getPaymentsByOrder(Long orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    // 🗑️ Delete Payment
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}

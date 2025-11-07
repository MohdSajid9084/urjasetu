package com.sajid.UrjaSetu.Service;

import com.sajid.UrjaSetu.Model.Order;
import com.sajid.UrjaSetu.Repos.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // ✅ Create or Update Order
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    // ✅ Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // ✅ Get Order by ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // ✅ Delete Order by ID
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    // ✅ Get Orders by Buyer ID
    public List<Order> getOrdersByBuyerId(Long buyerId) {
        return orderRepository.findByBuyerId(buyerId);
    }

    // ✅ Get Orders by Farmer ID
    public List<Order> getOrdersByFarmerId(Long farmerId) {
        return orderRepository.findByFarmerId(farmerId);
    }

    // ✅ Update Order Status (e.g., Pending → Accepted → Completed)
    public Order updateOrderStatus(Long orderId, String status) {
        Optional<Order> existingOrder = orderRepository.findById(orderId);
        if (existingOrder.isPresent()) {
            Order order = existingOrder.get();
            order.setStatus(status);
            return orderRepository.save(order);
        }
        return null;
    }
}

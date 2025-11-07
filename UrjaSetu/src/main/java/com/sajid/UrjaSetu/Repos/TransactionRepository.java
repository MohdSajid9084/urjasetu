package com.sajid.UrjaSetu.Repos;


import com.sajid.UrjaSetu.Model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByBuyerId(Long buyerId);
    List<Transaction> findByFarmerId(Long farmerId);

    List<Transaction> findByOrderId(Long orderId);
}

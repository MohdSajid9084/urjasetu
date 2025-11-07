package com.sajid.UrjaSetu.Repos;


import com.sajid.UrjaSetu.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByBuyerId(Long buyerId);
    List<Order> findByStatus(String status);

    @Query("SELECT o FROM Order o WHERE o.waste.farmer.id = :farmerId")
    List<Order> findByFarmerId(@Param("farmerId") Long farmerId);
}

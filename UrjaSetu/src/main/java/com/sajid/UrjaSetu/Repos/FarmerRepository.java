package com.sajid.UrjaSetu.Repos;

import com.sajid.UrjaSetu.Model.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    Farmer findByMobileNumber(String mobileNumber);
    boolean existsByMobileNumber(String mobileNumber);
}

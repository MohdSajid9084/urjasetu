package com.sajid.UrjaSetu.Repos;

import com.sajid.UrjaSetu.Model.Buyer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyerRepository extends JpaRepository<Buyer, Long> {
    Buyer findByMobileNumber(String mobileNumber);

    List<Buyer> findByCompanyNameContainingIgnoreCase(String companyName);

}

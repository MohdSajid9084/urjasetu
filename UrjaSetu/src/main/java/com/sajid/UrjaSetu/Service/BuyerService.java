package com.sajid.UrjaSetu.Service;



import com.sajid.UrjaSetu.Model.Buyer;
import com.sajid.UrjaSetu.Repos.BuyerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BuyerService {

    @Autowired
    private BuyerRepository buyerRepository;

    // ✅ Add or Update Buyer
    public Buyer saveBuyer(Buyer buyer) {
        return buyerRepository.save(buyer);
    }

    // ✅ Get All Buyers
    public List<Buyer> getAllBuyers() {
        return buyerRepository.findAll();
    }

    // ✅ Get Buyer by ID
    public Optional<Buyer> getBuyerById(Long id) {
        return buyerRepository.findById(id);
    }

    // ✅ Delete Buyer by ID
    public void deleteBuyer(Long id) {
        buyerRepository.deleteById(id);
    }

    // ✅ Find Buyer by Company Name
    public List<Buyer> getBuyersByCompanyName(String companyName) {
        return buyerRepository.findByCompanyNameContainingIgnoreCase(companyName);
    }

    // ✅ Find Buyer by Mobile
    public Optional<Buyer> getBuyerByMobileNumber(String mobileNumber) {
        return Optional.ofNullable(buyerRepository.findByMobileNumber(mobileNumber));
    }



}

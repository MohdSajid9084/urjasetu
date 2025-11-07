package com.sajid.UrjaSetu.Controller;

import com.sajid.UrjaSetu.Model.Buyer;
import com.sajid.UrjaSetu.Service.BuyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/buyers")
public class BuyerController {

    @Autowired
    private BuyerService buyerService;

    // ➕ Add Buyer
    @PostMapping
    public ResponseEntity<Buyer> createBuyer(@RequestBody Buyer buyer) {
        return ResponseEntity.ok(buyerService.saveBuyer(buyer));
    }

    // 🧾 Get All Buyers
    @GetMapping
    public ResponseEntity<List<Buyer>> getAllBuyers() {
        return ResponseEntity.ok(buyerService.getAllBuyers());
    }

    // 🔍 Get Buyer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Buyer> getBuyerById(@PathVariable Long id) {
        return buyerService.getBuyerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔎 Get Buyer by Mobile
    @GetMapping("/mobile/{mobile}")
    public ResponseEntity<Buyer> getByMobile(@PathVariable String mobile) {
        return buyerService.getBuyerByMobileNumber(mobile)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔎 Get Buyer by Company Name (Search)
    @GetMapping("/company/{name}")
    public ResponseEntity<List<Buyer>> getByCompanyName(@PathVariable String name) {
        return ResponseEntity.ok(buyerService.getBuyersByCompanyName(name));
    }

    // 🗑️ Delete Buyer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuyer(@PathVariable Long id) {
        buyerService.deleteBuyer(id);
        return ResponseEntity.noContent().build();
    }
}

package com.sajid.UrjaSetu.Service;


import com.sajid.UrjaSetu.Model.Waste;
import com.sajid.UrjaSetu.Repos.WasteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WasteService {

    @Autowired
    private WasteRepository agriWasteRepository;

    // ✅ Add or Update Waste
    public Waste saveWaste(Waste agriWaste) {
        return agriWasteRepository.save(agriWaste);
    }

    // ✅ Get All Waste Listings
    public List<Waste> getAllWaste() {
        return agriWasteRepository.findAll();
    }

    // ✅ Get Waste by ID
    public Optional<Waste> getWasteById(Long id) {
        return agriWasteRepository.findById(id);
    }

    // ✅ Delete Waste by ID
    public void deleteWaste(Long id) {
        agriWasteRepository.deleteById(id);
    }



    // ✅ Get Waste by Location
    public List<Waste> getWasteByLocation(String location) {
        return agriWasteRepository.findByLocationContainingIgnoreCase(location);
    }

    // ✅ Get Waste by Farmer ID
    public List<Waste> getWasteByFarmerId(Long farmerId) {
        return agriWasteRepository.findByFarmerId(farmerId);
    }
}

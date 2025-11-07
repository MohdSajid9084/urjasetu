package com.sajid.UrjaSetu.Controller;

import com.sajid.UrjaSetu.Model.Waste;
import com.sajid.UrjaSetu.Service.WasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/wastes")
public class WasteController {

    @Autowired
    private WasteService wasteService;

    @PostMapping
    public ResponseEntity<Waste> addWaste(@RequestBody Waste waste) {
        return ResponseEntity.ok(wasteService.saveWaste(waste));
    }

    @GetMapping
    public ResponseEntity<List<Waste>> getAllWastes() {
        return ResponseEntity.ok(wasteService.getAllWaste());
    }

    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<Waste>> getByFarmer(@PathVariable Long farmerId) {
        return ResponseEntity.ok(wasteService.getWasteByFarmerId(farmerId));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Waste>> getByLocation(@PathVariable String location) {
        return ResponseEntity.ok(wasteService.getWasteByLocation(location));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWaste(@PathVariable Long id) {
        wasteService.deleteWaste(id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.VehicleManager.controller;

import com.example.VehicleManager.model.Vehicle;
import com.example.VehicleManager.repository.VehicleRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleRepository vehicleRepository;

    
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByServiceYear(@PathVariable int year) {
        return vehicleRepository.findByServiceYear(year);
    }

  
    @GetMapping("/type/{serviceId}")
    public ResponseEntity<String> getVehicleTypeByServiceId(@PathVariable Long serviceId) {
        String type = vehicleRepository.findVehicleTypeByServiceId(serviceId);
        if (type == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(type);
    }


    @DeleteMapping("/year/{year}")
    @Transactional
    public String deleteVehiclesByServiceYear(@PathVariable int year) {
        vehicleRepository.deleteByServiceYear(year);
        return "All vehicle service records for year " + year + " have been deleted successfully.";
    }

    
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle v) {
        return vehicleRepository.save(v);
    }
}

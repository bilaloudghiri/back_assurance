package com.lic.Springbootinsurancemanagementplatform.controller;

import com.lic.Springbootinsurancemanagementplatform.entity.Vehicle;
import com.lic.Springbootinsurancemanagementplatform.entity.Driver;
import com.lic.Springbootinsurancemanagementplatform.service.AutoInsuranceCalculator;
import com.lic.Springbootinsurancemanagementplatform.service.VehicleService;
import com.lic.Springbootinsurancemanagementplatform.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auto-insurance")
@CrossOrigin(origins = "*")
public class AutoInsuranceController {
    
    @Autowired
    private AutoInsuranceCalculator calculator;
    
    @Autowired
    private VehicleService vehicleService;
    
    @Autowired
    private DriverService driverService;
    
    @GetMapping("/calculate-premium")
    public ResponseEntity<Map<String, Object>> calculatePremium(
            @RequestParam Long vehicleId,
            @RequestParam Long driverId) {
        
        Optional<Vehicle> vehicleOpt = vehicleService.getVehicleById(vehicleId);
        Optional<Driver> driverOpt = driverService.getDriverById(driverId);
        
        if (vehicleOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(createErrorResponse("Vehicule non trouve"));
        }
        
        if (driverOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(createErrorResponse("Conducteur non trouve"));
        }
        
        Vehicle vehicle = vehicleOpt.get();
        Driver driver = driverOpt.get();
        
        BigDecimal premium = calculator.calculatePremium(vehicle, driver);
        
        Map<String, Object> response = new HashMap<>();
        response.put("premium", premium);
        response.put("vehicleId", vehicleId);
        response.put("driverId", driverId);
        response.put("currency", "EUR");
        
        return ResponseEntity.ok(response);
    }
    
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("error", message);
        error.put("status", "error");
        return error;
    }
}
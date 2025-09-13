package com.lic.Springbootinsurancemanagementplatform.controller;

import com.lic.Springbootinsurancemanagementplatform.entity.Property;
import com.lic.Springbootinsurancemanagementplatform.entity.Tenant;
import com.lic.Springbootinsurancemanagementplatform.service.HomeInsuranceCalculator;
import com.lic.Springbootinsurancemanagementplatform.service.PropertyService;
import com.lic.Springbootinsurancemanagementplatform.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/home-insurance")
@CrossOrigin(origins = "*")
public class HomeInsuranceController {
    
    @Autowired
    private HomeInsuranceCalculator calculator;
    
    @Autowired
    private PropertyService propertyService;
    
    @Autowired
    private TenantService tenantService;
    
    @GetMapping("/calculate-premium")
    public ResponseEntity<Map<String, Object>> calculatePremium(
            @RequestParam Long propertyId,
            @RequestParam(required = false) Long tenantId) {
        
        Optional<Property> propertyOpt = propertyService.getPropertyById(propertyId);
        if (propertyOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(createErrorResponse("Propriete non trouvee"));
        }
        
        Property property = propertyOpt.get();
        Tenant tenant = null;
        
        if (tenantId != null) {
            Optional<Tenant> tenantOpt = tenantService.getTenantById(tenantId);
            if (tenantOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(createErrorResponse("Locataire non trouve"));
            }
            tenant = tenantOpt.get();
        }
        
        BigDecimal premium = calculator.calculatePremium(property, tenant);
        
        Map<String, Object> response = new HashMap<>();
        response.put("premium", premium);
        response.put("propertyId", propertyId);
        response.put("tenantId", tenantId);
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
package com.lic.Springbootinsurancemanagementplatform.controller;

import com.lic.Springbootinsurancemanagementplatform.entity.InsurancePolicy;
import com.lic.Springbootinsurancemanagementplatform.service.InsurancePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/insurance-policies")
@CrossOrigin(origins = "*")
public class InsurancePolicyController {
    
    @Autowired
    private InsurancePolicyService insurancePolicyService;
    
    @GetMapping
    public ResponseEntity<List<InsurancePolicy>> getAllInsurancePolicies() {
        List<InsurancePolicy> policies = insurancePolicyService.getAllInsurancePolicies();
        return ResponseEntity.ok(policies);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<InsurancePolicy> getInsurancePolicyById(@PathVariable Long id) {
        Optional<InsurancePolicy> policy = insurancePolicyService.getInsurancePolicyById(id);
        return policy.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<InsurancePolicy> createInsurancePolicy(@RequestBody InsurancePolicy policy) {
        InsurancePolicy savedPolicy = insurancePolicyService.saveInsurancePolicy(policy);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPolicy);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<InsurancePolicy> updateInsurancePolicy(@PathVariable Long id, @RequestBody InsurancePolicy policyDetails) {
        InsurancePolicy updatedPolicy = insurancePolicyService.updateInsurancePolicy(id, policyDetails);
        if (updatedPolicy != null) {
            return ResponseEntity.ok(updatedPolicy);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInsurancePolicy(@PathVariable Long id) {
        insurancePolicyService.deleteInsurancePolicy(id);
        return ResponseEntity.noContent().build();
    }
}

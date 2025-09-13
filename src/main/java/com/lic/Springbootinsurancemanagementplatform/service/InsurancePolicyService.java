package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.InsurancePolicy;
import com.lic.Springbootinsurancemanagementplatform.repository.InsurancePolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InsurancePolicyService {
    
    @Autowired
    private InsurancePolicyRepository insurancePolicyRepository;
    
    public List<InsurancePolicy> getAllInsurancePolicies() {
        return insurancePolicyRepository.findAll();
    }
    
    public Optional<InsurancePolicy> getInsurancePolicyById(Long id) {
        return insurancePolicyRepository.findById(id);
    }
    
    public Optional<InsurancePolicy> getInsurancePolicyByPolicyNumber(String policyNumber) {
        return insurancePolicyRepository.findByPolicyNumber(policyNumber);
    }
    
    public List<InsurancePolicy> getInsurancePoliciesByClientId(Long clientId) {
        return insurancePolicyRepository.findByClientId(clientId);
    }
    
    public List<InsurancePolicy> getInsurancePoliciesByStatus(String status) {
        return insurancePolicyRepository.findByStatus(status);
    }
    
    public InsurancePolicy saveInsurancePolicy(InsurancePolicy insurancePolicy) {
        return insurancePolicyRepository.save(insurancePolicy);
    }
    
    public InsurancePolicy updateInsurancePolicy(Long id, InsurancePolicy policyDetails) {
        Optional<InsurancePolicy> optionalPolicy = insurancePolicyRepository.findById(id);
        if (optionalPolicy.isPresent()) {
            InsurancePolicy policy = optionalPolicy.get();
            policy.setPolicyType(policyDetails.getPolicyType());
            policy.setCoverageAmount(policyDetails.getCoverageAmount());
            policy.setPremiumAmount(policyDetails.getPremiumAmount());
            policy.setStartDate(policyDetails.getStartDate());
            policy.setEndDate(policyDetails.getEndDate());
            policy.setStatus(policyDetails.getStatus());
            return insurancePolicyRepository.save(policy);
        }
        return null;
    }
    
    public void deleteInsurancePolicy(Long id) {
        insurancePolicyRepository.deleteById(id);
    }
    
    public boolean existsByPolicyNumber(String policyNumber) {
        return insurancePolicyRepository.existsByPolicyNumber(policyNumber);
    }
}

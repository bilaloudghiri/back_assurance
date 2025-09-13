package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Claim;
import com.lic.Springbootinsurancemanagementplatform.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClaimService {
    
    @Autowired
    private ClaimRepository claimRepository;
    
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }
    
    public Optional<Claim> getClaimById(Long id) {
        return claimRepository.findById(id);
    }
    
    public Optional<Claim> getClaimByClaimNumber(String claimNumber) {
        return claimRepository.findByClaimNumber(claimNumber);
    }
    
    public List<Claim> getClaimsByInsurancePolicyId(Long insurancePolicyId) {
        return claimRepository.findByInsurancePolicyId(insurancePolicyId);
    }
    
    public List<Claim> getClaimsByStatus(String status) {
        return claimRepository.findByStatus(status);
    }
    
    public Claim saveClaim(Claim claim) {
        return claimRepository.save(claim);
    }
    
    public Claim updateClaim(Long id, Claim claimDetails) {
        Optional<Claim> optionalClaim = claimRepository.findById(id);
        if (optionalClaim.isPresent()) {
            Claim claim = optionalClaim.get();
            claim.setClaimAmount(claimDetails.getClaimAmount());
            claim.setDescription(claimDetails.getDescription());
            claim.setStatus(claimDetails.getStatus());
            claim.setIncidentDate(claimDetails.getIncidentDate());
            claim.setSettlementAmount(claimDetails.getSettlementAmount());
            return claimRepository.save(claim);
        }
        return null;
    }
    
    public void deleteClaim(Long id) {
        claimRepository.deleteById(id);
    }
    
    public boolean existsByClaimNumber(String claimNumber) {
        return claimRepository.existsByClaimNumber(claimNumber);
    }
}

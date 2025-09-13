package com.lic.Springbootinsurancemanagementplatform.repository;

import com.lic.Springbootinsurancemanagementplatform.entity.InsurancePolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InsurancePolicyRepository extends JpaRepository<InsurancePolicy, Long> {
    
    Optional<InsurancePolicy> findByPolicyNumber(String policyNumber);
    
    List<InsurancePolicy> findByClientId(Long clientId);
    
    List<InsurancePolicy> findByStatus(String status);
    
    boolean existsByPolicyNumber(String policyNumber);
}

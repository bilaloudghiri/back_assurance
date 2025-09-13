package com.lic.Springbootinsurancemanagementplatform.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "claims")
public class Claim {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "claim_number", unique = true, nullable = false)
    private String claimNumber;
    
    @Column(name = "claim_date", nullable = false)
    private LocalDate claimDate;
    
    @Column(name = "claim_amount", nullable = false)
    private BigDecimal claimAmount;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "status")
    private String status; // PENDING, APPROVED, REJECTED, PAID
    
    @Column(name = "incident_date")
    private LocalDate incidentDate;
    
    @Column(name = "settlement_amount")
    private BigDecimal settlementAmount;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insurance_policy_id", nullable = false)
    @JsonIgnore
    private InsurancePolicy insurancePolicy;
    
    // Constructors
    public Claim() {}
    
    public Claim(String claimNumber, LocalDate claimDate, BigDecimal claimAmount, 
                 String description, String status, LocalDate incidentDate, 
                 BigDecimal settlementAmount, InsurancePolicy insurancePolicy) {
        this.claimNumber = claimNumber;
        this.claimDate = claimDate;
        this.claimAmount = claimAmount;
        this.description = description;
        this.status = status;
        this.incidentDate = incidentDate;
        this.settlementAmount = settlementAmount;
        this.insurancePolicy = insurancePolicy;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getClaimNumber() {
        return claimNumber;
    }
    
    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }
    
    public LocalDate getClaimDate() {
        return claimDate;
    }
    
    public void setClaimDate(LocalDate claimDate) {
        this.claimDate = claimDate;
    }
    
    public BigDecimal getClaimAmount() {
        return claimAmount;
    }
    
    public void setClaimAmount(BigDecimal claimAmount) {
        this.claimAmount = claimAmount;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDate getIncidentDate() {
        return incidentDate;
    }
    
    public void setIncidentDate(LocalDate incidentDate) {
        this.incidentDate = incidentDate;
    }
    
    public BigDecimal getSettlementAmount() {
        return settlementAmount;
    }
    
    public void setSettlementAmount(BigDecimal settlementAmount) {
        this.settlementAmount = settlementAmount;
    }
    
    public InsurancePolicy getInsurancePolicy() {
        return insurancePolicy;
    }
    
    public void setInsurancePolicy(InsurancePolicy insurancePolicy) {
        this.insurancePolicy = insurancePolicy;
    }
}

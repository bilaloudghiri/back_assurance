package com.lic.Springbootinsurancemanagementplatform.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tenants")
public class Tenant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "tenant_reference", unique = true, nullable = false)
    private String tenantReference;
    
    @Column(name = "first_name", nullable = false)
    private String firstName;
    
    @Column(name = "last_name", nullable = false)
    private String lastName;
    
    @Column(name = "email", unique = true, nullable = false)
    private String email;
    
    @Column(name = "phone")
    private String phone;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    @Column(name = "occupation")
    private String occupation;
    
    @Column(name = "monthly_income")
    private Double monthlyIncome;
    
    @Column(name = "employment_status")
    @Enumerated(EnumType.STRING)
    private EmploymentStatus employmentStatus;
    
    @Column(name = "employer_name")
    private String employerName;
    
    @Column(name = "employment_contract_type")
    @Enumerated(EnumType.STRING)
    private ContractType employmentContractType;
    
    @Column(name = "lease_start_date")
    private LocalDate leaseStartDate;
    
    @Column(name = "lease_end_date")
    private LocalDate leaseEndDate;
    
    @Column(name = "monthly_rent")
    private Double monthlyRent;
    
    @Column(name = "security_deposit")
    private Double securityDeposit;
    
    @Column(name = "is_primary_tenant")
    private Boolean isPrimaryTenant = true;
    
    @Column(name = "has_guarantor")
    private Boolean hasGuarantor = false;
    
    @Column(name = "guarantor_name")
    private String guarantorName;
    
    @Column(name = "guarantor_phone")
    private String guarantorPhone;
    
    @Column(name = "guarantor_income")
    private Double guarantorIncome;
    
    @Column(name = "previous_rental_history")
    private String previousRentalHistory;
    
    @Column(name = "has_rental_insurance")
    private Boolean hasRentalInsurance = false;
    
    @Column(name = "insurance_company")
    private String insuranceCompany;
    
    @Column(name = "insurance_policy_number")
    private String insurancePolicyNumber;
    
    @Column(name = "has_pets")
    private Boolean hasPets = false;
    
    @Column(name = "pet_description")
    private String petDescription;
    
    @Column(name = "smoking_status")
    @Enumerated(EnumType.STRING)
    private SmokingStatus smokingStatus;
    
    @Column(name = "number_of_occupants")
    private Integer numberOfOccupants = 1;
    
    @Column(name = "relationship_status")
    @Enumerated(EnumType.STRING)
    private RelationshipStatus relationshipStatus;
    
    @Column(name = "has_children")
    private Boolean hasChildren = false;
    
    @Column(name = "number_of_children")
    private Integer numberOfChildren = 0;
    
    @Column(name = "emergency_contact_name")
    private String emergencyContactName;
    
    @Column(name = "emergency_contact_phone")
    private String emergencyContactPhone;
    
    @Column(name = "emergency_contact_relationship")
    private String emergencyContactRelationship;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    @JsonIgnore
    private Client client;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id")
    @JsonIgnore
    private Property property;
    
    // Enums
    public enum EmploymentStatus {
        EMPLOYED, UNEMPLOYED, SELF_EMPLOYED, STUDENT, RETIRED, FREELANCE
    }
    
    public enum ContractType {
        PERMANENT, TEMPORARY, INTERNSHIP, FREELANCE, CDI, CDD
    }
    
    public enum SmokingStatus {
        NON_SMOKER, SMOKER, OCCASIONAL_SMOKER
    }
    
    public enum RelationshipStatus {
        SINGLE, MARRIED, DIVORCED, WIDOWED, COHABITING
    }
    
    // Constructors
    public Tenant() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Tenant(String tenantReference, String firstName, String lastName, String email) {
        this();
        this.tenantReference = tenantReference;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTenantReference() {
        return tenantReference;
    }
    
    public void setTenantReference(String tenantReference) {
        this.tenantReference = tenantReference;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getOccupation() {
        return occupation;
    }
    
    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }
    
    public Double getMonthlyIncome() {
        return monthlyIncome;
    }
    
    public void setMonthlyIncome(Double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }
    
    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }
    
    public void setEmploymentStatus(EmploymentStatus employmentStatus) {
        this.employmentStatus = employmentStatus;
    }
    
    public String getEmployerName() {
        return employerName;
    }
    
    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }
    
    public ContractType getEmploymentContractType() {
        return employmentContractType;
    }
    
    public void setEmploymentContractType(ContractType employmentContractType) {
        this.employmentContractType = employmentContractType;
    }
    
    public LocalDate getLeaseStartDate() {
        return leaseStartDate;
    }
    
    public void setLeaseStartDate(LocalDate leaseStartDate) {
        this.leaseStartDate = leaseStartDate;
    }
    
    public LocalDate getLeaseEndDate() {
        return leaseEndDate;
    }
    
    public void setLeaseEndDate(LocalDate leaseEndDate) {
        this.leaseEndDate = leaseEndDate;
    }
    
    public Double getMonthlyRent() {
        return monthlyRent;
    }
    
    public void setMonthlyRent(Double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }
    
    public Double getSecurityDeposit() {
        return securityDeposit;
    }
    
    public void setSecurityDeposit(Double securityDeposit) {
        this.securityDeposit = securityDeposit;
    }
    
    public Boolean getIsPrimaryTenant() {
        return isPrimaryTenant;
    }
    
    public void setIsPrimaryTenant(Boolean isPrimaryTenant) {
        this.isPrimaryTenant = isPrimaryTenant;
    }
    
    public Boolean getHasGuarantor() {
        return hasGuarantor;
    }
    
    public void setHasGuarantor(Boolean hasGuarantor) {
        this.hasGuarantor = hasGuarantor;
    }
    
    public String getGuarantorName() {
        return guarantorName;
    }
    
    public void setGuarantorName(String guarantorName) {
        this.guarantorName = guarantorName;
    }
    
    public String getGuarantorPhone() {
        return guarantorPhone;
    }
    
    public void setGuarantorPhone(String guarantorPhone) {
        this.guarantorPhone = guarantorPhone;
    }
    
    public Double getGuarantorIncome() {
        return guarantorIncome;
    }
    
    public void setGuarantorIncome(Double guarantorIncome) {
        this.guarantorIncome = guarantorIncome;
    }
    
    public String getPreviousRentalHistory() {
        return previousRentalHistory;
    }
    
    public void setPreviousRentalHistory(String previousRentalHistory) {
        this.previousRentalHistory = previousRentalHistory;
    }
    
    public Boolean getHasRentalInsurance() {
        return hasRentalInsurance;
    }
    
    public void setHasRentalInsurance(Boolean hasRentalInsurance) {
        this.hasRentalInsurance = hasRentalInsurance;
    }
    
    public String getInsuranceCompany() {
        return insuranceCompany;
    }
    
    public void setInsuranceCompany(String insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
    }
    
    public String getInsurancePolicyNumber() {
        return insurancePolicyNumber;
    }
    
    public void setInsurancePolicyNumber(String insurancePolicyNumber) {
        this.insurancePolicyNumber = insurancePolicyNumber;
    }
    
    public Boolean getHasPets() {
        return hasPets;
    }
    
    public void setHasPets(Boolean hasPets) {
        this.hasPets = hasPets;
    }
    
    public String getPetDescription() {
        return petDescription;
    }
    
    public void setPetDescription(String petDescription) {
        this.petDescription = petDescription;
    }
    
    public SmokingStatus getSmokingStatus() {
        return smokingStatus;
    }
    
    public void setSmokingStatus(SmokingStatus smokingStatus) {
        this.smokingStatus = smokingStatus;
    }
    
    public Integer getNumberOfOccupants() {
        return numberOfOccupants;
    }
    
    public void setNumberOfOccupants(Integer numberOfOccupants) {
        this.numberOfOccupants = numberOfOccupants;
    }
    
    public RelationshipStatus getRelationshipStatus() {
        return relationshipStatus;
    }
    
    public void setRelationshipStatus(RelationshipStatus relationshipStatus) {
        this.relationshipStatus = relationshipStatus;
    }
    
    public Boolean getHasChildren() {
        return hasChildren;
    }
    
    public void setHasChildren(Boolean hasChildren) {
        this.hasChildren = hasChildren;
    }
    
    public Integer getNumberOfChildren() {
        return numberOfChildren;
    }
    
    public void setNumberOfChildren(Integer numberOfChildren) {
        this.numberOfChildren = numberOfOccupants;
    }
    
    public String getEmergencyContactName() {
        return emergencyContactName;
    }
    
    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }
    
    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }
    
    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }
    
    public String getEmergencyContactRelationship() {
        return emergencyContactRelationship;
    }
    
    public void setEmergencyContactRelationship(String emergencyContactRelationship) {
        this.emergencyContactRelationship = emergencyContactRelationship;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
    
    public Property getProperty() {
        return property;
    }
    
    public void setProperty(Property property) {
        this.property = property;
    }
    
    // Helper methods
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public Integer getAge() {
        if (dateOfBirth != null) {
            return LocalDate.now().getYear() - dateOfBirth.getYear();
        }
        return null;
    }
    
    public boolean isLeaseActive() {
        if (leaseStartDate != null && leaseEndDate != null) {
            LocalDate now = LocalDate.now();
            return !now.isBefore(leaseStartDate) && !now.isAfter(leaseEndDate);
        }
        return false;
    }
    
    public boolean isLeaseExpiringSoon() {
        if (leaseEndDate != null) {
            LocalDate now = LocalDate.now();
            LocalDate threeMonthsFromNow = now.plusMonths(3);
            return !leaseEndDate.isAfter(threeMonthsFromNow) && !leaseEndDate.isBefore(now);
        }
        return false;
    }
    
    public String getRiskLevel() {
        int riskScore = 0;
        
        // Âge
        Integer age = getAge();
        if (age != null) {
            if (age < 25) riskScore += 2;
            else if (age > 65) riskScore += 1;
        }
        
        // Statut d'emploi
        if (employmentStatus != null) {
            switch (employmentStatus) {
                case UNEMPLOYED:
                    riskScore += 3;
                    break;
                case STUDENT:
                    riskScore += 2;
                    break;
                case SELF_EMPLOYED:
                case FREELANCE:
                    riskScore += 1;
                    break;
                default:
                    break;
            }
        }
        
        // Revenus
        if (monthlyIncome != null && monthlyRent != null) {
            double rentToIncomeRatio = monthlyRent / monthlyIncome;
            if (rentToIncomeRatio > 0.4) riskScore += 2;
            else if (rentToIncomeRatio > 0.3) riskScore += 1;
        }
        
        // Garant
        if (hasGuarantor != null && !hasGuarantor) {
            riskScore += 1;
        }
        
        // Animaux
        if (hasPets != null && hasPets) {
            riskScore += 1;
        }
        
        // Fumeur
        if (smokingStatus == SmokingStatus.SMOKER) {
            riskScore += 1;
        }
        
        if (riskScore >= 4) return "HIGH";
        else if (riskScore >= 2) return "MEDIUM";
        else return "LOW";
    }
}

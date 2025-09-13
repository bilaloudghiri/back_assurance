package com.lic.Springbootinsurancemanagementplatform.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "drivers")
public class Driver {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "license_number", unique = true, nullable = false)
    private String licenseNumber;
    
    @Column(name = "license_type")
    @Enumerated(EnumType.STRING)
    private LicenseType licenseType;
    
    @Column(name = "license_issue_date")
    private LocalDate licenseIssueDate;
    
    @Column(name = "license_expiry_date")
    private LocalDate licenseExpiryDate;
    
    @Column(name = "driving_experience_years")
    private Integer drivingExperienceYears;
    
    @Column(name = "age_at_license")
    private Integer ageAtLicense;
    
    @Column(name = "has_accident_history")
    private Boolean hasAccidentHistory = false;
    
    @Column(name = "accident_count")
    private Integer accidentCount = 0;
    
    @Column(name = "last_accident_date")
    private LocalDate lastAccidentDate;
    
    @Column(name = "has_traffic_violations")
    private Boolean hasTrafficViolations = false;
    
    @Column(name = "violation_count")
    private Integer violationCount = 0;
    
    @Column(name = "last_violation_date")
    private LocalDate lastViolationDate;
    
    @Column(name = "is_primary_driver")
    private Boolean isPrimaryDriver = true;
    
    @Column(name = "occupation")
    private String occupation;
    
    @Column(name = "annual_mileage")
    private Integer annualMileage;
    
    @Column(name = "parking_location")
    @Enumerated(EnumType.STRING)
    private ParkingLocation parkingLocation;
    
    @Column(name = "anti_theft_system")
    private Boolean antiTheftSystem = false;
    
    @Column(name = "gps_tracking")
    private Boolean gpsTracking = false;
    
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
    @JoinColumn(name = "vehicle_id")
    @JsonIgnore
    private Vehicle vehicle;
    
    // Enums
    public enum LicenseType {
        A, B, C, D, E, F, G, H
    }
    
    public enum ParkingLocation {
        GARAGE, DRIVEWAY, STREET, PARKING_LOT, SECURE_PARKING
    }
    
    // Constructors
    public Driver() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Driver(String licenseNumber, LicenseType licenseType, LocalDate licenseIssueDate) {
        this();
        this.licenseNumber = licenseNumber;
        this.licenseType = licenseType;
        this.licenseIssueDate = licenseIssueDate;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getLicenseNumber() {
        return licenseNumber;
    }
    
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    
    public LicenseType getLicenseType() {
        return licenseType;
    }
    
    public void setLicenseType(LicenseType licenseType) {
        this.licenseType = licenseType;
    }
    
    public LocalDate getLicenseIssueDate() {
        return licenseIssueDate;
    }
    
    public void setLicenseIssueDate(LocalDate licenseIssueDate) {
        this.licenseIssueDate = licenseIssueDate;
    }
    
    public LocalDate getLicenseExpiryDate() {
        return licenseExpiryDate;
    }
    
    public void setLicenseExpiryDate(LocalDate licenseExpiryDate) {
        this.licenseExpiryDate = licenseExpiryDate;
    }
    
    public Integer getDrivingExperienceYears() {
        return drivingExperienceYears;
    }
    
    public void setDrivingExperienceYears(Integer drivingExperienceYears) {
        this.drivingExperienceYears = drivingExperienceYears;
    }
    
    public Integer getAgeAtLicense() {
        return ageAtLicense;
    }
    
    public void setAgeAtLicense(Integer ageAtLicense) {
        this.ageAtLicense = ageAtLicense;
    }
    
    public Boolean getHasAccidentHistory() {
        return hasAccidentHistory;
    }
    
    public void setHasAccidentHistory(Boolean hasAccidentHistory) {
        this.hasAccidentHistory = hasAccidentHistory;
    }
    
    public Integer getAccidentCount() {
        return accidentCount;
    }
    
    public void setAccidentCount(Integer accidentCount) {
        this.accidentCount = accidentCount;
    }
    
    public LocalDate getLastAccidentDate() {
        return lastAccidentDate;
    }
    
    public void setLastAccidentDate(LocalDate lastAccidentDate) {
        this.lastAccidentDate = lastAccidentDate;
    }
    
    public Boolean getHasTrafficViolations() {
        return hasTrafficViolations;
    }
    
    public void setHasTrafficViolations(Boolean hasTrafficViolations) {
        this.hasTrafficViolations = hasTrafficViolations;
    }
    
    public Integer getViolationCount() {
        return violationCount;
    }
    
    public void setViolationCount(Integer violationCount) {
        this.violationCount = violationCount;
    }
    
    public LocalDate getLastViolationDate() {
        return lastViolationDate;
    }
    
    public void setLastViolationDate(LocalDate lastViolationDate) {
        this.lastViolationDate = lastViolationDate;
    }
    
    public Boolean getIsPrimaryDriver() {
        return isPrimaryDriver;
    }
    
    public void setIsPrimaryDriver(Boolean isPrimaryDriver) {
        this.isPrimaryDriver = isPrimaryDriver;
    }
    
    public String getOccupation() {
        return occupation;
    }
    
    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }
    
    public Integer getAnnualMileage() {
        return annualMileage;
    }
    
    public void setAnnualMileage(Integer annualMileage) {
        this.annualMileage = annualMileage;
    }
    
    public ParkingLocation getParkingLocation() {
        return parkingLocation;
    }
    
    public void setParkingLocation(ParkingLocation parkingLocation) {
        this.parkingLocation = parkingLocation;
    }
    
    public Boolean getAntiTheftSystem() {
        return antiTheftSystem;
    }
    
    public void setAntiTheftSystem(Boolean antiTheftSystem) {
        this.antiTheftSystem = antiTheftSystem;
    }
    
    public Boolean getGpsTracking() {
        return gpsTracking;
    }
    
    public void setGpsTracking(Boolean gpsTracking) {
        this.gpsTracking = gpsTracking;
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
    
    public Vehicle getVehicle() {
        return vehicle;
    }
    
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    
    // Helper methods
    public boolean isLicenseExpired() {
        if (licenseExpiryDate != null) {
            return LocalDate.now().isAfter(licenseExpiryDate);
        }
        return false;
    }
    
    public Integer getLicenseValidityYears() {
        if (licenseIssueDate != null && licenseExpiryDate != null) {
            return licenseExpiryDate.getYear() - licenseIssueDate.getYear();
        }
        return null;
    }
    
    public String getRiskLevel() {
        int riskScore = 0;
        
        // Expérience de conduite
        if (drivingExperienceYears != null) {
            if (drivingExperienceYears < 2) riskScore += 3;
            else if (drivingExperienceYears < 5) riskScore += 2;
            else if (drivingExperienceYears < 10) riskScore += 1;
        }
        
        // Historique d'accidents
        if (accidentCount != null && accidentCount > 0) {
            riskScore += accidentCount * 2;
        }
        
        // Violations
        if (violationCount != null && violationCount > 0) {
            riskScore += violationCount;
        }
        
        // Âge au permis
        if (ageAtLicense != null && ageAtLicense < 25) {
            riskScore += 2;
        }
        
        if (riskScore >= 5) return "HIGH";
        else if (riskScore >= 3) return "MEDIUM";
        else return "LOW";
    }
}

package com.lic.Springbootinsurancemanagementplatform.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "license_plate", unique = true, nullable = false)
    private String licensePlate;
    
    @Column(name = "vin_number", unique = true)
    private String vinNumber;
    
    @Column(name = "brand", nullable = false)
    private String brand;
    
    @Column(name = "model", nullable = false)
    private String model;
    
    @Column(name = "year_manufactured")
    private Integer yearManufactured;
    
    @Column(name = "color")
    private String color;
    
    @Column(name = "engine_capacity")
    private Double engineCapacity; // en cm³
    
    @Column(name = "fuel_type")
    @Enumerated(EnumType.STRING)
    private FuelType fuelType;
    
    @Column(name = "vehicle_type")
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    
    @Column(name = "purchase_price")
    private BigDecimal purchasePrice;
    
    @Column(name = "current_value")
    private BigDecimal currentValue;
    
    @Column(name = "mileage")
    private Integer mileage; // kilométrage
    
    @Column(name = "registration_date")
    private LocalDate registrationDate;
    
    @Column(name = "last_inspection_date")
    private LocalDate lastInspectionDate;
    
    @Column(name = "next_inspection_date")
    private LocalDate nextInspectionDate;
    
    @Column(name = "is_stolen")
    private Boolean isStolen = false;
    
    @Column(name = "is_damaged")
    private Boolean isDamaged = false;
    
    @Column(name = "damage_description")
    private String damageDescription;
    
    @Column(name = "created_at")
    private LocalDate createdAt;
    
    @Column(name = "updated_at")
    private LocalDate updatedAt;
    
    // Relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    @JsonIgnore
    private Client client;
    
    // Enums
    public enum FuelType {
        GASOLINE, DIESEL, ELECTRIC, HYBRID, LPG, CNG
    }
    
    public enum VehicleType {
        CAR, MOTORCYCLE, TRUCK, BUS, VAN, TRAILER
    }
    
    // Constructors
    public Vehicle() {
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
    }
    
    public Vehicle(String licensePlate, String brand, String model, Integer yearManufactured) {
        this();
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.model = model;
        this.yearManufactured = yearManufactured;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getLicensePlate() {
        return licensePlate;
    }
    
    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
    
    public String getVinNumber() {
        return vinNumber;
    }
    
    public void setVinNumber(String vinNumber) {
        this.vinNumber = vinNumber;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public Integer getYearManufactured() {
        return yearManufactured;
    }
    
    public void setYearManufactured(Integer yearManufactured) {
        this.yearManufactured = yearManufactured;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public Double getEngineCapacity() {
        return engineCapacity;
    }
    
    public void setEngineCapacity(Double engineCapacity) {
        this.engineCapacity = engineCapacity;
    }
    
    public FuelType getFuelType() {
        return fuelType;
    }
    
    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }
    
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    
    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
    
    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }
    
    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }
    
    public BigDecimal getCurrentValue() {
        return currentValue;
    }
    
    public void setCurrentValue(BigDecimal currentValue) {
        this.currentValue = currentValue;
    }
    
    public Integer getMileage() {
        return mileage;
    }
    
    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }
    
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
    
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
    
    public LocalDate getLastInspectionDate() {
        return lastInspectionDate;
    }
    
    public void setLastInspectionDate(LocalDate lastInspectionDate) {
        this.lastInspectionDate = lastInspectionDate;
    }
    
    public LocalDate getNextInspectionDate() {
        return nextInspectionDate;
    }
    
    public void setNextInspectionDate(LocalDate nextInspectionDate) {
        this.nextInspectionDate = nextInspectionDate;
    }
    
    public Boolean getIsStolen() {
        return isStolen;
    }
    
    public void setIsStolen(Boolean isStolen) {
        this.isStolen = isStolen;
    }
    
    public Boolean getIsDamaged() {
        return isDamaged;
    }
    
    public void setIsDamaged(Boolean isDamaged) {
        this.isDamaged = isDamaged;
    }
    
    public String getDamageDescription() {
        return damageDescription;
    }
    
    public void setDamageDescription(String damageDescription) {
        this.damageDescription = damageDescription;
    }
    
    public LocalDate getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDate getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
    
    // Helper methods
    public String getFullDescription() {
        return brand + " " + model + " (" + yearManufactured + ") - " + licensePlate;
    }
    
    public Integer getVehicleAge() {
        if (yearManufactured != null) {
            return LocalDate.now().getYear() - yearManufactured;
        }
        return null;
    }
    
    public boolean isInspectionDue() {
        if (nextInspectionDate != null) {
            return LocalDate.now().isAfter(nextInspectionDate);
        }
        return false;
    }
}

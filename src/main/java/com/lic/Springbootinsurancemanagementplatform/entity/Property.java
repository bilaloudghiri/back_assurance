package com.lic.Springbootinsurancemanagementplatform.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "properties")
public class Property {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "property_reference", unique = true, nullable = false)
    private String propertyReference;
    
    @Column(name = "address", nullable = false)
    private String address;
    
    @Column(name = "city", nullable = false)
    private String city;
    
    @Column(name = "postal_code", nullable = false)
    private String postalCode;
    
    @Column(name = "country", nullable = false)
    private String country = "France";
    
    @Column(name = "property_type")
    @Enumerated(EnumType.STRING)
    private PropertyType propertyType;
    
    @Column(name = "construction_year")
    private Integer constructionYear;
    
    @Column(name = "surface_area")
    private Double surfaceArea; // en m²
    
    @Column(name = "number_of_rooms")
    private Integer numberOfRooms;
    
    @Column(name = "number_of_bathrooms")
    private Integer numberOfBathrooms;
    
    @Column(name = "number_of_floors")
    private Integer numberOfFloors;
    
    @Column(name = "floor_number")
    private Integer floorNumber;
    
    @Column(name = "has_elevator")
    private Boolean hasElevator = false;
    
    @Column(name = "has_balcony")
    private Boolean hasBalcony = false;
    
    @Column(name = "has_terrace")
    private Boolean hasTerrace = false;
    
    @Column(name = "has_garden")
    private Boolean hasGarden = false;
    
    @Column(name = "has_parking")
    private Boolean hasParking = false;
    
    @Column(name = "heating_type")
    @Enumerated(EnumType.STRING)
    private HeatingType heatingType;
    
    @Column(name = "property_value")
    private BigDecimal propertyValue;
    
    @Column(name = "rental_value")
    private BigDecimal rentalValue; // valeur locative
    
    @Column(name = "is_rented")
    private Boolean isRented = false;
    
    @Column(name = "is_occupied")
    private Boolean isOccupied = true;
    
    @Column(name = "occupation_type")
    @Enumerated(EnumType.STRING)
    private OccupationType occupationType;
    
    @Column(name = "security_system")
    private Boolean securitySystem = false;
    
    @Column(name = "alarm_system")
    private Boolean alarmSystem = false;
    
    @Column(name = "fire_detection")
    private Boolean fireDetection = false;
    
    @Column(name = "burglar_proof")
    private Boolean burglarProof = false;
    
    @Column(name = "last_renovation_year")
    private Integer lastRenovationYear;
    
    @Column(name = "roof_condition")
    @Enumerated(EnumType.STRING)
    private Condition roofCondition;
    
    @Column(name = "electrical_condition")
    @Enumerated(EnumType.STRING)
    private Condition electricalCondition;
    
    @Column(name = "plumbing_condition")
    @Enumerated(EnumType.STRING)
    private Condition plumbingCondition;
    
    @Column(name = "flood_risk")
    @Enumerated(EnumType.STRING)
    private RiskLevel floodRisk;
    
    @Column(name = "earthquake_risk")
    @Enumerated(EnumType.STRING)
    private RiskLevel earthquakeRisk;
    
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
    public enum PropertyType {
        APARTMENT, HOUSE, STUDIO, LOFT, PENTHOUSE, VILLA, TOWNHOUSE, DUPLEX
    }
    
    public enum HeatingType {
        GAS, ELECTRIC, OIL, WOOD, SOLAR, HEAT_PUMP, DISTRICT_HEATING
    }
    
    public enum OccupationType {
        OWNER_OCCUPIED, RENTED, VACANT, SECONDARY_RESIDENCE, COMMERCIAL
    }
    
    public enum Condition {
        EXCELLENT, GOOD, FAIR, POOR, CRITICAL
    }
    
    public enum RiskLevel {
        LOW, MEDIUM, HIGH, VERY_HIGH
    }
    
    // Constructors
    public Property() {
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
    }
    
    public Property(String propertyReference, String address, String city, String postalCode, PropertyType propertyType) {
        this();
        this.propertyReference = propertyReference;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
        this.propertyType = propertyType;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getPropertyReference() {
        return propertyReference;
    }
    
    public void setPropertyReference(String propertyReference) {
        this.propertyReference = propertyReference;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getPostalCode() {
        return postalCode;
    }
    
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public PropertyType getPropertyType() {
        return propertyType;
    }
    
    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }
    
    public Integer getConstructionYear() {
        return constructionYear;
    }
    
    public void setConstructionYear(Integer constructionYear) {
        this.constructionYear = constructionYear;
    }
    
    public Double getSurfaceArea() {
        return surfaceArea;
    }
    
    public void setSurfaceArea(Double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }
    
    public Integer getNumberOfRooms() {
        return numberOfRooms;
    }
    
    public void setNumberOfRooms(Integer numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }
    
    public Integer getNumberOfBathrooms() {
        return numberOfBathrooms;
    }
    
    public void setNumberOfBathrooms(Integer numberOfBathrooms) {
        this.numberOfBathrooms = numberOfBathrooms;
    }
    
    public Integer getNumberOfFloors() {
        return numberOfFloors;
    }
    
    public void setNumberOfFloors(Integer numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }
    
    public Integer getFloorNumber() {
        return floorNumber;
    }
    
    public void setFloorNumber(Integer floorNumber) {
        this.floorNumber = floorNumber;
    }
    
    public Boolean getHasElevator() {
        return hasElevator;
    }
    
    public void setHasElevator(Boolean hasElevator) {
        this.hasElevator = hasElevator;
    }
    
    public Boolean getHasBalcony() {
        return hasBalcony;
    }
    
    public void setHasBalcony(Boolean hasBalcony) {
        this.hasBalcony = hasBalcony;
    }
    
    public Boolean getHasTerrace() {
        return hasTerrace;
    }
    
    public void setHasTerrace(Boolean hasTerrace) {
        this.hasTerrace = hasTerrace;
    }
    
    public Boolean getHasGarden() {
        return hasGarden;
    }
    
    public void setHasGarden(Boolean hasGarden) {
        this.hasGarden = hasGarden;
    }
    
    public Boolean getHasParking() {
        return hasParking;
    }
    
    public void setHasParking(Boolean hasParking) {
        this.hasParking = hasParking;
    }
    
    public HeatingType getHeatingType() {
        return heatingType;
    }
    
    public void setHeatingType(HeatingType heatingType) {
        this.heatingType = heatingType;
    }
    
    public BigDecimal getPropertyValue() {
        return propertyValue;
    }
    
    public void setPropertyValue(BigDecimal propertyValue) {
        this.propertyValue = propertyValue;
    }
    
    public BigDecimal getRentalValue() {
        return rentalValue;
    }
    
    public void setRentalValue(BigDecimal rentalValue) {
        this.rentalValue = rentalValue;
    }
    
    public Boolean getIsRented() {
        return isRented;
    }
    
    public void setIsRented(Boolean isRented) {
        this.isRented = isRented;
    }
    
    public Boolean getIsOccupied() {
        return isOccupied;
    }
    
    public void setIsOccupied(Boolean isOccupied) {
        this.isOccupied = isOccupied;
    }
    
    public OccupationType getOccupationType() {
        return occupationType;
    }
    
    public void setOccupationType(OccupationType occupationType) {
        this.occupationType = occupationType;
    }
    
    public Boolean getSecuritySystem() {
        return securitySystem;
    }
    
    public void setSecuritySystem(Boolean securitySystem) {
        this.securitySystem = securitySystem;
    }
    
    public Boolean getAlarmSystem() {
        return alarmSystem;
    }
    
    public void setAlarmSystem(Boolean alarmSystem) {
        this.alarmSystem = alarmSystem;
    }
    
    public Boolean getFireDetection() {
        return fireDetection;
    }
    
    public void setFireDetection(Boolean fireDetection) {
        this.fireDetection = fireDetection;
    }
    
    public Boolean getBurglarProof() {
        return burglarProof;
    }
    
    public void setBurglarProof(Boolean burglarProof) {
        this.burglarProof = burglarProof;
    }
    
    public Integer getLastRenovationYear() {
        return lastRenovationYear;
    }
    
    public void setLastRenovationYear(Integer lastRenovationYear) {
        this.lastRenovationYear = lastRenovationYear;
    }
    
    public Condition getRoofCondition() {
        return roofCondition;
    }
    
    public void setRoofCondition(Condition roofCondition) {
        this.roofCondition = roofCondition;
    }
    
    public Condition getElectricalCondition() {
        return electricalCondition;
    }
    
    public void setElectricalCondition(Condition electricalCondition) {
        this.electricalCondition = electricalCondition;
    }
    
    public Condition getPlumbingCondition() {
        return plumbingCondition;
    }
    
    public void setPlumbingCondition(Condition plumbingCondition) {
        this.plumbingCondition = plumbingCondition;
    }
    
    public RiskLevel getFloodRisk() {
        return floodRisk;
    }
    
    public void setFloodRisk(RiskLevel floodRisk) {
        this.floodRisk = floodRisk;
    }
    
    public RiskLevel getEarthquakeRisk() {
        return earthquakeRisk;
    }
    
    public void setEarthquakeRisk(RiskLevel earthquakeRisk) {
        this.earthquakeRisk = earthquakeRisk;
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
    public String getFullAddress() {
        return address + ", " + postalCode + " " + city + ", " + country;
    }
    
    public Integer getPropertyAge() {
        if (constructionYear != null) {
            return LocalDate.now().getYear() - constructionYear;
        }
        return null;
    }
    
    public String getPropertyDescription() {
        StringBuilder desc = new StringBuilder();
        desc.append(propertyType != null ? propertyType.toString() : "Propriété");
        if (surfaceArea != null) {
            desc.append(" de ").append(surfaceArea).append(" m²");
        }
        if (numberOfRooms != null) {
            desc.append(", ").append(numberOfRooms).append(" pièces");
        }
        return desc.toString();
    }
    
    public boolean isNewConstruction() {
        return getPropertyAge() != null && getPropertyAge() <= 5;
    }
    
    public boolean isOldConstruction() {
        return getPropertyAge() != null && getPropertyAge() > 50;
    }
    
    public boolean hasSecurityFeatures() {
        return (securitySystem != null && securitySystem) ||
               (alarmSystem != null && alarmSystem) ||
               (fireDetection != null && fireDetection) ||
               (burglarProof != null && burglarProof);
    }
}

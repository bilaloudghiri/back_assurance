package com.lic.Springbootinsurancemanagementplatform.repository;

import com.lic.Springbootinsurancemanagementplatform.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    
    Optional<Property> findByPropertyReference(String propertyReference);
    
    boolean existsByPropertyReference(String propertyReference);
    
    List<Property> findByClientId(Long clientId);
    
    List<Property> findByPropertyType(Property.PropertyType propertyType);
    
    List<Property> findByCity(String city);
    
    List<Property> findByPostalCode(String postalCode);
    
    List<Property> findByCountry(String country);
    
    List<Property> findByIsRented(Boolean isRented);
    
    List<Property> findByIsOccupied(Boolean isOccupied);
    
    List<Property> findByOccupationType(Property.OccupationType occupationType);
    
    List<Property> findBySecuritySystem(Boolean securitySystem);
    
    List<Property> findByAlarmSystem(Boolean alarmSystem);
    
    List<Property> findByFireDetection(Boolean fireDetection);
    
    List<Property> findByBurglarProof(Boolean burglarProof);
    
    @Query("SELECT p FROM Property p WHERE p.constructionYear BETWEEN :startYear AND :endYear")
    List<Property> findByConstructionYearRange(@Param("startYear") Integer startYear, @Param("endYear") Integer endYear);
    
    @Query("SELECT p FROM Property p WHERE p.surfaceArea BETWEEN :minArea AND :maxArea")
    List<Property> findBySurfaceAreaRange(@Param("minArea") Double minArea, @Param("maxArea") Double maxArea);
    
    @Query("SELECT p FROM Property p WHERE p.numberOfRooms BETWEEN :minRooms AND :maxRooms")
    List<Property> findByNumberOfRoomsRange(@Param("minRooms") Integer minRooms, @Param("maxRooms") Integer maxRooms);
    
    @Query("SELECT p FROM Property p WHERE p.propertyValue BETWEEN :minValue AND :maxValue")
    List<Property> findByPropertyValueRange(@Param("minValue") BigDecimal minValue, @Param("maxValue") BigDecimal maxValue);
    
    @Query("SELECT p FROM Property p WHERE p.rentalValue BETWEEN :minRent AND :maxRent")
    List<Property> findByRentalValueRange(@Param("minRent") BigDecimal minRent, @Param("maxRent") BigDecimal maxRent);
    
    @Query("SELECT p FROM Property p WHERE p.floodRisk = :riskLevel")
    List<Property> findByFloodRisk(@Param("riskLevel") Property.RiskLevel riskLevel);
    
    @Query("SELECT p FROM Property p WHERE p.earthquakeRisk = :riskLevel")
    List<Property> findByEarthquakeRisk(@Param("riskLevel") Property.RiskLevel riskLevel);
    
    @Query("SELECT p FROM Property p WHERE p.roofCondition = :condition")
    List<Property> findByRoofCondition(@Param("condition") Property.Condition condition);
    
    @Query("SELECT p FROM Property p WHERE p.electricalCondition = :condition")
    List<Property> findByElectricalCondition(@Param("condition") Property.Condition condition);
    
    @Query("SELECT p FROM Property p WHERE p.plumbingCondition = :condition")
    List<Property> findByPlumbingCondition(@Param("condition") Property.Condition condition);
    
    @Query("SELECT p FROM Property p WHERE p.heatingType = :heatingType")
    List<Property> findByHeatingType(@Param("heatingType") Property.HeatingType heatingType);
    
    @Query("SELECT p FROM Property p WHERE p.hasElevator = true")
    List<Property> findPropertiesWithElevator();
    
    @Query("SELECT p FROM Property p WHERE p.hasBalcony = true")
    List<Property> findPropertiesWithBalcony();
    
    @Query("SELECT p FROM Property p WHERE p.hasTerrace = true")
    List<Property> findPropertiesWithTerrace();
    
    @Query("SELECT p FROM Property p WHERE p.hasGarden = true")
    List<Property> findPropertiesWithGarden();
    
    @Query("SELECT p FROM Property p WHERE p.hasParking = true")
    List<Property> findPropertiesWithParking();
    
    @Query("SELECT p FROM Property p WHERE p.lastRenovationYear BETWEEN :startYear AND :endYear")
    List<Property> findByLastRenovationYearRange(@Param("startYear") Integer startYear, @Param("endYear") Integer endYear);
    
    @Query("SELECT p FROM Property p WHERE p.lastRenovationYear IS NULL OR p.lastRenovationYear < :year")
    List<Property> findPropertiesNotRenovatedSince(@Param("year") Integer year);
    
    @Query("SELECT COUNT(p) FROM Property p WHERE p.client.id = :clientId")
    Long countByClientId(@Param("clientId") Long clientId);
    
    @Query("SELECT p.propertyType, COUNT(p) FROM Property p GROUP BY p.propertyType ORDER BY COUNT(p) DESC")
    List<Object[]> findPropertyCountByType();
    
    @Query("SELECT p.city, COUNT(p) FROM Property p GROUP BY p.city ORDER BY COUNT(p) DESC")
    List<Object[]> findPropertyCountByCity();
    
    @Query("SELECT p.heatingType, COUNT(p) FROM Property p WHERE p.heatingType IS NOT NULL GROUP BY p.heatingType")
    List<Object[]> findPropertyCountByHeatingType();
    
    @Query("SELECT p.occupationType, COUNT(p) FROM Property p WHERE p.occupationType IS NOT NULL GROUP BY p.occupationType")
    List<Object[]> findPropertyCountByOccupationType();
    
    @Query("SELECT p.floodRisk, COUNT(p) FROM Property p WHERE p.floodRisk IS NOT NULL GROUP BY p.floodRisk")
    List<Object[]> findPropertyCountByFloodRisk();
    
    @Query("SELECT p.earthquakeRisk, COUNT(p) FROM Property p WHERE p.earthquakeRisk IS NOT NULL GROUP BY p.earthquakeRisk")
    List<Object[]> findPropertyCountByEarthquakeRisk();
    
    @Query("SELECT AVG(p.propertyValue) FROM Property p WHERE p.propertyValue IS NOT NULL")
    Double findAveragePropertyValue();
    
    @Query("SELECT AVG(p.rentalValue) FROM Property p WHERE p.rentalValue IS NOT NULL")
    Double findAverageRentalValue();
    
    @Query("SELECT AVG(p.surfaceArea) FROM Property p WHERE p.surfaceArea IS NOT NULL")
    Double findAverageSurfaceArea();
    
    @Query("SELECT p FROM Property p WHERE p.propertyValue IS NOT NULL ORDER BY p.propertyValue DESC")
    List<Property> findMostExpensiveProperties();
    
    @Query("SELECT p FROM Property p WHERE p.rentalValue IS NOT NULL ORDER BY p.rentalValue DESC")
    List<Property> findHighestRentalValueProperties();
    
    @Query("SELECT p FROM Property p WHERE p.surfaceArea IS NOT NULL ORDER BY p.surfaceArea DESC")
    List<Property> findLargestProperties();
    
    @Query("SELECT p FROM Property p WHERE p.constructionYear IS NOT NULL ORDER BY p.constructionYear DESC")
    List<Property> findNewestProperties();
    
    @Query("SELECT p FROM Property p WHERE p.constructionYear IS NOT NULL ORDER BY p.constructionYear ASC")
    List<Property> findOldestProperties();
    
    @Query("SELECT p FROM Property p WHERE p.isRented = true AND p.rentalValue IS NOT NULL ORDER BY p.rentalValue DESC")
    List<Property> findRentedPropertiesByRentalValue();
    
    @Query("SELECT p FROM Property p WHERE p.isOccupied = false")
    List<Property> findVacantProperties();
    
    @Query("SELECT p FROM Property p WHERE p.securitySystem = true OR p.alarmSystem = true OR p.fireDetection = true OR p.burglarProof = true")
    List<Property> findPropertiesWithSecurityFeatures();
    
    @Query("SELECT p FROM Property p WHERE p.roofCondition = 'POOR' OR p.roofCondition = 'CRITICAL' OR p.electricalCondition = 'POOR' OR p.electricalCondition = 'CRITICAL' OR p.plumbingCondition = 'POOR' OR p.plumbingCondition = 'CRITICAL'")
    List<Property> findPropertiesWithPoorCondition();
}

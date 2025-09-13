package com.lic.Springbootinsurancemanagementplatform.repository;

import com.lic.Springbootinsurancemanagementplatform.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    
    boolean existsByLicenseNumber(String licenseNumber);
    
    List<Driver> findByClientId(Long clientId);
    
    List<Driver> findByVehicleId(Long vehicleId);
    
    List<Driver> findByLicenseType(Driver.LicenseType licenseType);
    
    List<Driver> findByIsPrimaryDriver(Boolean isPrimaryDriver);
    
    List<Driver> findByHasAccidentHistory(Boolean hasAccidentHistory);
    
    List<Driver> findByHasTrafficViolations(Boolean hasTrafficViolations);
    
    @Query("SELECT d FROM Driver d WHERE d.licenseExpiryDate < CURRENT_DATE")
    List<Driver> findDriversWithExpiredLicense();
    
    @Query("SELECT d FROM Driver d WHERE d.licenseExpiryDate BETWEEN CURRENT_DATE AND :futureDate")
    List<Driver> findDriversWithExpiringLicense(@Param("futureDate") LocalDate futureDate);
    
    @Query("SELECT d FROM Driver d WHERE d.drivingExperienceYears < :years")
    List<Driver> findInexperiencedDrivers(@Param("years") Integer years);
    
    @Query("SELECT d FROM Driver d WHERE d.ageAtLicense < :age")
    List<Driver> findYoungDrivers(@Param("age") Integer age);
    
    @Query("SELECT d FROM Driver d WHERE d.accidentCount > :count")
    List<Driver> findDriversWithMultipleAccidents(@Param("count") Integer count);
    
    @Query("SELECT d FROM Driver d WHERE d.violationCount > :count")
    List<Driver> findDriversWithMultipleViolations(@Param("count") Integer count);
    
    @Query("SELECT COUNT(d) FROM Driver d WHERE d.client.id = :clientId")
    Long countByClientId(@Param("clientId") Long clientId);
    
    @Query("SELECT d.licenseType, COUNT(d) FROM Driver d GROUP BY d.licenseType")
    List<Object[]> findDriverCountByLicenseType();
    
    @Query("SELECT d.occupation, COUNT(d) FROM Driver d WHERE d.occupation IS NOT NULL GROUP BY d.occupation ORDER BY COUNT(d) DESC")
    List<Object[]> findDriverCountByOccupation();
    
    @Query("SELECT d FROM Driver d WHERE d.drivingExperienceYears BETWEEN :minYears AND :maxYears")
    List<Driver> findByExperienceRange(@Param("minYears") Integer minYears, @Param("maxYears") Integer maxYears);
    
    @Query("SELECT d FROM Driver d WHERE d.annualMileage > :mileage")
    List<Driver> findHighMileageDrivers(@Param("mileage") Integer mileage);
}

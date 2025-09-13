package com.lic.Springbootinsurancemanagementplatform.repository;

import com.lic.Springbootinsurancemanagementplatform.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    
    Optional<Vehicle> findByLicensePlate(String licensePlate);
    
    Optional<Vehicle> findByVinNumber(String vinNumber);
    
    boolean existsByLicensePlate(String licensePlate);
    
    boolean existsByVinNumber(String vinNumber);
    
    List<Vehicle> findByClientId(Long clientId);
    
    List<Vehicle> findByBrand(String brand);
    
    List<Vehicle> findByModel(String model);
    
    List<Vehicle> findByYearManufactured(Integer year);
    
    List<Vehicle> findByVehicleType(Vehicle.VehicleType vehicleType);
    
    List<Vehicle> findByFuelType(Vehicle.FuelType fuelType);
    
    @Query("SELECT v FROM Vehicle v WHERE v.brand = :brand AND v.model = :model")
    List<Vehicle> findByBrandAndModel(@Param("brand") String brand, @Param("model") String model);
    
    @Query("SELECT v FROM Vehicle v WHERE v.yearManufactured BETWEEN :startYear AND :endYear")
    List<Vehicle> findByYearRange(@Param("startYear") Integer startYear, @Param("endYear") Integer endYear);
    
    @Query("SELECT v FROM Vehicle v WHERE v.currentValue BETWEEN :minValue AND :maxValue")
    List<Vehicle> findByValueRange(@Param("minValue") Double minValue, @Param("maxValue") Double maxValue);
    
    @Query("SELECT v FROM Vehicle v WHERE v.isStolen = true")
    List<Vehicle> findStolenVehicles();
    
    @Query("SELECT v FROM Vehicle v WHERE v.isDamaged = true")
    List<Vehicle> findDamagedVehicles();
    
    @Query("SELECT v FROM Vehicle v WHERE v.nextInspectionDate < CURRENT_DATE")
    List<Vehicle> findVehiclesWithExpiredInspection();
    
    @Query("SELECT COUNT(v) FROM Vehicle v WHERE v.client.id = :clientId")
    Long countByClientId(@Param("clientId") Long clientId);
    
    @Query("SELECT v.brand, COUNT(v) FROM Vehicle v GROUP BY v.brand ORDER BY COUNT(v) DESC")
    List<Object[]> findVehicleCountByBrand();
    
    @Query("SELECT v.vehicleType, COUNT(v) FROM Vehicle v GROUP BY v.vehicleType")
    List<Object[]> findVehicleCountByType();
}

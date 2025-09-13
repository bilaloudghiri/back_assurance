package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Driver;
import com.lic.Springbootinsurancemanagementplatform.entity.Client;
import com.lic.Springbootinsurancemanagementplatform.entity.Vehicle;
import com.lic.Springbootinsurancemanagementplatform.repository.DriverRepository;
import com.lic.Springbootinsurancemanagementplatform.repository.ClientRepository;
import com.lic.Springbootinsurancemanagementplatform.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    
    @Autowired
    private DriverRepository driverRepository;
    
    @Autowired
    private ClientRepository clientRepository;
    
    @Autowired
    private VehicleRepository vehicleRepository;
    
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
    
    public Optional<Driver> getDriverById(Long id) {
        return driverRepository.findById(id);
    }
    
    public Optional<Driver> getDriverByLicenseNumber(String licenseNumber) {
        return driverRepository.findByLicenseNumber(licenseNumber);
    }
    
    public List<Driver> getDriversByClientId(Long clientId) {
        return driverRepository.findByClientId(clientId);
    }
    
    public List<Driver> getDriversByVehicleId(Long vehicleId) {
        return driverRepository.findByVehicleId(vehicleId);
    }
    
    public List<Driver> getDriversByLicenseType(Driver.LicenseType licenseType) {
        return driverRepository.findByLicenseType(licenseType);
    }
    
    public List<Driver> getPrimaryDrivers() {
        return driverRepository.findByIsPrimaryDriver(true);
    }
    
    public List<Driver> getDriversWithAccidentHistory() {
        return driverRepository.findByHasAccidentHistory(true);
    }
    
    public List<Driver> getDriversWithTrafficViolations() {
        return driverRepository.findByHasTrafficViolations(true);
    }
    
    public List<Driver> getDriversWithExpiredLicense() {
        return driverRepository.findDriversWithExpiredLicense();
    }
    
    public List<Driver> getDriversWithExpiringLicense(LocalDate futureDate) {
        return driverRepository.findDriversWithExpiringLicense(futureDate);
    }
    
    public List<Driver> getInexperiencedDrivers(Integer years) {
        return driverRepository.findInexperiencedDrivers(years);
    }
    
    public List<Driver> getYoungDrivers(Integer age) {
        return driverRepository.findYoungDrivers(age);
    }
    
    public Driver saveDriver(Driver driver) {
        driver.setUpdatedAt(LocalDateTime.now());
        return driverRepository.save(driver);
    }
    
    public Driver createDriver(Driver driver, Long clientId, Long vehicleId) {
        // Vérifier que le client existe
        Optional<Client> clientOpt = clientRepository.findById(clientId);
        if (clientOpt.isEmpty()) {
            throw new RuntimeException("Client non trouvé avec l'ID: " + clientId);
        }
        
        // Vérifier que le véhicule existe
        Optional<Vehicle> vehicleOpt = vehicleRepository.findById(vehicleId);
        if (vehicleOpt.isEmpty()) {
            throw new RuntimeException("Véhicule non trouvé avec l'ID: " + vehicleId);
        }
        
        // Vérifier l'unicité du numéro de permis
        if (driverRepository.existsByLicenseNumber(driver.getLicenseNumber())) {
            throw new RuntimeException("Conducteur avec ce numéro de permis existe déjà");
        }
        
        driver.setClient(clientOpt.get());
        driver.setVehicle(vehicleOpt.get());
        driver.setCreatedAt(LocalDateTime.now());
        driver.setUpdatedAt(LocalDateTime.now());
        
        return driverRepository.save(driver);
    }
    
    public Driver updateDriver(Long id, Driver driverDetails) {
        Optional<Driver> driverOpt = driverRepository.findById(id);
        if (driverOpt.isEmpty()) {
            throw new RuntimeException("Conducteur non trouvé avec l'ID: " + id);
        }
        
        Driver driver = driverOpt.get();
        
        // Mettre à jour les champs
        if (driverDetails.getLicenseType() != null) {
            driver.setLicenseType(driverDetails.getLicenseType());
        }
        if (driverDetails.getLicenseIssueDate() != null) {
            driver.setLicenseIssueDate(driverDetails.getLicenseIssueDate());
        }
        if (driverDetails.getLicenseExpiryDate() != null) {
            driver.setLicenseExpiryDate(driverDetails.getLicenseExpiryDate());
        }
        if (driverDetails.getDrivingExperienceYears() != null) {
            driver.setDrivingExperienceYears(driverDetails.getDrivingExperienceYears());
        }
        if (driverDetails.getAgeAtLicense() != null) {
            driver.setAgeAtLicense(driverDetails.getAgeAtLicense());
        }
        if (driverDetails.getHasAccidentHistory() != null) {
            driver.setHasAccidentHistory(driverDetails.getHasAccidentHistory());
        }
        if (driverDetails.getAccidentCount() != null) {
            driver.setAccidentCount(driverDetails.getAccidentCount());
        }
        if (driverDetails.getLastAccidentDate() != null) {
            driver.setLastAccidentDate(driverDetails.getLastAccidentDate());
        }
        if (driverDetails.getHasTrafficViolations() != null) {
            driver.setHasTrafficViolations(driverDetails.getHasTrafficViolations());
        }
        if (driverDetails.getViolationCount() != null) {
            driver.setViolationCount(driverDetails.getViolationCount());
        }
        if (driverDetails.getLastViolationDate() != null) {
            driver.setLastViolationDate(driverDetails.getLastViolationDate());
        }
        if (driverDetails.getIsPrimaryDriver() != null) {
            driver.setIsPrimaryDriver(driverDetails.getIsPrimaryDriver());
        }
        if (driverDetails.getOccupation() != null) {
            driver.setOccupation(driverDetails.getOccupation());
        }
        if (driverDetails.getAnnualMileage() != null) {
            driver.setAnnualMileage(driverDetails.getAnnualMileage());
        }
        if (driverDetails.getParkingLocation() != null) {
            driver.setParkingLocation(driverDetails.getParkingLocation());
        }
        if (driverDetails.getAntiTheftSystem() != null) {
            driver.setAntiTheftSystem(driverDetails.getAntiTheftSystem());
        }
        if (driverDetails.getGpsTracking() != null) {
            driver.setGpsTracking(driverDetails.getGpsTracking());
        }
        
        driver.setUpdatedAt(LocalDateTime.now());
        return driverRepository.save(driver);
    }
    
    public void deleteDriver(Long id) {
        if (!driverRepository.existsById(id)) {
            throw new RuntimeException("Conducteur non trouvé avec l'ID: " + id);
        }
        driverRepository.deleteById(id);
    }
    
    public boolean existsByLicenseNumber(String licenseNumber) {
        return driverRepository.existsByLicenseNumber(licenseNumber);
    }
    
    public Long countDriversByClientId(Long clientId) {
        return driverRepository.countByClientId(clientId);
    }
    
    public List<Object[]> getDriverCountByLicenseType() {
        return driverRepository.findDriverCountByLicenseType();
    }
    
    public List<Object[]> getDriverCountByOccupation() {
        return driverRepository.findDriverCountByOccupation();
    }
    
    // Méthodes de calcul de risque
    public String calculateDriverRiskLevel(Driver driver) {
        return driver.getRiskLevel();
    }
    
    public Double calculateDriverRiskScore(Driver driver) {
        double riskScore = 0.0;
        
        // Expérience de conduite
        if (driver.getDrivingExperienceYears() != null) {
            if (driver.getDrivingExperienceYears() < 1) {
                riskScore += 0.5;
            } else if (driver.getDrivingExperienceYears() < 3) {
                riskScore += 0.3;
            } else if (driver.getDrivingExperienceYears() < 5) {
                riskScore += 0.1;
            }
        }
        
        // Âge au permis
        if (driver.getAgeAtLicense() != null) {
            if (driver.getAgeAtLicense() < 21) {
                riskScore += 0.4;
            } else if (driver.getAgeAtLicense() < 25) {
                riskScore += 0.2;
            }
        }
        
        // Historique d'accidents
        if (driver.getAccidentCount() != null && driver.getAccidentCount() > 0) {
            riskScore += driver.getAccidentCount() * 0.3;
        }
        
        // Violations
        if (driver.getViolationCount() != null && driver.getViolationCount() > 0) {
            riskScore += driver.getViolationCount() * 0.1;
        }
        
        // Kilométrage annuel
        if (driver.getAnnualMileage() != null) {
            if (driver.getAnnualMileage() > 30000) {
                riskScore += 0.2;
            } else if (driver.getAnnualMileage() > 20000) {
                riskScore += 0.1;
            }
        }
        
        // Lieu de stationnement
        if (driver.getParkingLocation() != null) {
            switch (driver.getParkingLocation()) {
                case STREET:
                    riskScore += 0.2;
                    break;
                case PARKING_LOT:
                    riskScore += 0.1;
                    break;
                case GARAGE:
                case SECURE_PARKING:
                    riskScore -= 0.1; // Réduction du risque
                    break;
                default:
                    break;
            }
        }
        
        // Systèmes de sécurité
        if (driver.getAntiTheftSystem() != null && driver.getAntiTheftSystem()) {
            riskScore -= 0.1;
        }
        if (driver.getGpsTracking() != null && driver.getGpsTracking()) {
            riskScore -= 0.05;
        }
        
        return Math.max(0.0, Math.min(1.0, riskScore)); // Entre 0 et 1
    }
    
    public boolean isDriverEligibleForInsurance(Driver driver) {
        // Vérifier si le permis n'est pas expiré
        if (driver.isLicenseExpired()) {
            return false;
        }
        
        // Vérifier l'expérience minimale (1 an)
        if (driver.getDrivingExperienceYears() != null && driver.getDrivingExperienceYears() < 1) {
            return false;
        }
        
        // Vérifier l'âge minimum (18 ans)
        if (driver.getAgeAtLicense() != null && driver.getAgeAtLicense() < 18) {
            return false;
        }
        
        return true;
    }
}

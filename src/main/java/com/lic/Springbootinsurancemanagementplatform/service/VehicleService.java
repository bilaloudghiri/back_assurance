package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Vehicle;
import com.lic.Springbootinsurancemanagementplatform.entity.Client;
import com.lic.Springbootinsurancemanagementplatform.repository.VehicleRepository;
import com.lic.Springbootinsurancemanagementplatform.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    
    @Autowired
    private VehicleRepository vehicleRepository;
    
    @Autowired
    private ClientRepository clientRepository;
    
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    
    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }
    
    public Optional<Vehicle> getVehicleByLicensePlate(String licensePlate) {
        return vehicleRepository.findByLicensePlate(licensePlate);
    }
    
    public Optional<Vehicle> getVehicleByVinNumber(String vinNumber) {
        return vehicleRepository.findByVinNumber(vinNumber);
    }
    
    public List<Vehicle> getVehiclesByClientId(Long clientId) {
        return vehicleRepository.findByClientId(clientId);
    }
    
    public List<Vehicle> getVehiclesByBrand(String brand) {
        return vehicleRepository.findByBrand(brand);
    }
    
    public List<Vehicle> getVehiclesByModel(String model) {
        return vehicleRepository.findByModel(model);
    }
    
    public List<Vehicle> getVehiclesByYear(Integer year) {
        return vehicleRepository.findByYearManufactured(year);
    }
    
    public List<Vehicle> getVehiclesByType(Vehicle.VehicleType vehicleType) {
        return vehicleRepository.findByVehicleType(vehicleType);
    }
    
    public List<Vehicle> getVehiclesByFuelType(Vehicle.FuelType fuelType) {
        return vehicleRepository.findByFuelType(fuelType);
    }
    
    public List<Vehicle> getStolenVehicles() {
        return vehicleRepository.findStolenVehicles();
    }
    
    public List<Vehicle> getDamagedVehicles() {
        return vehicleRepository.findDamagedVehicles();
    }
    
    public List<Vehicle> getVehiclesWithExpiredInspection() {
        return vehicleRepository.findVehiclesWithExpiredInspection();
    }
    
    public Vehicle saveVehicle(Vehicle vehicle) {
        vehicle.setUpdatedAt(LocalDate.now());
        return vehicleRepository.save(vehicle);
    }
    
    public Vehicle createVehicle(Vehicle vehicle, Long clientId) {
        // Vérifier que le client existe
        Optional<Client> clientOpt = clientRepository.findById(clientId);
        if (clientOpt.isEmpty()) {
            throw new RuntimeException("Client non trouvé avec l'ID: " + clientId);
        }
        
        // Vérifier l'unicité de la plaque d'immatriculation
        if (vehicleRepository.existsByLicensePlate(vehicle.getLicensePlate())) {
            throw new RuntimeException("Véhicule avec cette plaque d'immatriculation existe déjà");
        }
        
        // Vérifier l'unicité du VIN si fourni
        if (vehicle.getVinNumber() != null && vehicleRepository.existsByVinNumber(vehicle.getVinNumber())) {
            throw new RuntimeException("Véhicule avec ce numéro VIN existe déjà");
        }
        
        vehicle.setClient(clientOpt.get());
        vehicle.setCreatedAt(LocalDate.now());
        vehicle.setUpdatedAt(LocalDate.now());
        
        return vehicleRepository.save(vehicle);
    }
    
    public Vehicle updateVehicle(Long id, Vehicle vehicleDetails) {
        Optional<Vehicle> vehicleOpt = vehicleRepository.findById(id);
        if (vehicleOpt.isEmpty()) {
            throw new RuntimeException("Véhicule non trouvé avec l'ID: " + id);
        }
        
        Vehicle vehicle = vehicleOpt.get();
        
        // Mettre à jour les champs
        if (vehicleDetails.getBrand() != null) {
            vehicle.setBrand(vehicleDetails.getBrand());
        }
        if (vehicleDetails.getModel() != null) {
            vehicle.setModel(vehicleDetails.getModel());
        }
        if (vehicleDetails.getYearManufactured() != null) {
            vehicle.setYearManufactured(vehicleDetails.getYearManufactured());
        }
        if (vehicleDetails.getColor() != null) {
            vehicle.setColor(vehicleDetails.getColor());
        }
        if (vehicleDetails.getEngineCapacity() != null) {
            vehicle.setEngineCapacity(vehicleDetails.getEngineCapacity());
        }
        if (vehicleDetails.getFuelType() != null) {
            vehicle.setFuelType(vehicleDetails.getFuelType());
        }
        if (vehicleDetails.getVehicleType() != null) {
            vehicle.setVehicleType(vehicleDetails.getVehicleType());
        }
        if (vehicleDetails.getPurchasePrice() != null) {
            vehicle.setPurchasePrice(vehicleDetails.getPurchasePrice());
        }
        if (vehicleDetails.getCurrentValue() != null) {
            vehicle.setCurrentValue(vehicleDetails.getCurrentValue());
        }
        if (vehicleDetails.getMileage() != null) {
            vehicle.setMileage(vehicleDetails.getMileage());
        }
        if (vehicleDetails.getRegistrationDate() != null) {
            vehicle.setRegistrationDate(vehicleDetails.getRegistrationDate());
        }
        if (vehicleDetails.getLastInspectionDate() != null) {
            vehicle.setLastInspectionDate(vehicleDetails.getLastInspectionDate());
        }
        if (vehicleDetails.getNextInspectionDate() != null) {
            vehicle.setNextInspectionDate(vehicleDetails.getNextInspectionDate());
        }
        if (vehicleDetails.getIsStolen() != null) {
            vehicle.setIsStolen(vehicleDetails.getIsStolen());
        }
        if (vehicleDetails.getIsDamaged() != null) {
            vehicle.setIsDamaged(vehicleDetails.getIsDamaged());
        }
        if (vehicleDetails.getDamageDescription() != null) {
            vehicle.setDamageDescription(vehicleDetails.getDamageDescription());
        }
        
        vehicle.setUpdatedAt(LocalDate.now());
        return vehicleRepository.save(vehicle);
    }
    
    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("Véhicule non trouvé avec l'ID: " + id);
        }
        vehicleRepository.deleteById(id);
    }
    
    public boolean existsByLicensePlate(String licensePlate) {
        return vehicleRepository.existsByLicensePlate(licensePlate);
    }
    
    public boolean existsByVinNumber(String vinNumber) {
        return vehicleRepository.existsByVinNumber(vinNumber);
    }
    
    public Long countVehiclesByClientId(Long clientId) {
        return vehicleRepository.countByClientId(clientId);
    }
    
    public List<Object[]> getVehicleCountByBrand() {
        return vehicleRepository.findVehicleCountByBrand();
    }
    
    public List<Object[]> getVehicleCountByType() {
        return vehicleRepository.findVehicleCountByType();
    }
    
    // Méthodes de calcul de risque
    public String calculateVehicleRiskLevel(Vehicle vehicle) {
        int riskScore = 0;
        
        // Âge du véhicule
        Integer vehicleAge = vehicle.getVehicleAge();
        if (vehicleAge != null) {
            if (vehicleAge > 15) riskScore += 3;
            else if (vehicleAge > 10) riskScore += 2;
            else if (vehicleAge > 5) riskScore += 1;
        }
        
        // Type de véhicule
        if (vehicle.getVehicleType() != null) {
            switch (vehicle.getVehicleType()) {
                case MOTORCYCLE:
                    riskScore += 3;
                    break;
                case TRUCK:
                    riskScore += 2;
                    break;
                case VAN:
                    riskScore += 1;
                    break;
                case CAR:
                default:
                    break;
            }
        }
        
        // Type de carburant
        if (vehicle.getFuelType() != null) {
            switch (vehicle.getFuelType()) {
                case ELECTRIC:
                    riskScore -= 1; // Moins de risque
                    break;
                case DIESEL:
                    riskScore += 1;
                    break;
                default:
                    break;
            }
        }
        
        // État du véhicule
        if (vehicle.getIsStolen() != null && vehicle.getIsStolen()) {
            riskScore += 5;
        }
        if (vehicle.getIsDamaged() != null && vehicle.getIsDamaged()) {
            riskScore += 2;
        }
        
        // Inspection
        if (vehicle.isInspectionDue()) {
            riskScore += 2;
        }
        
        if (riskScore >= 5) return "HIGH";
        else if (riskScore >= 3) return "MEDIUM";
        else return "LOW";
    }
    
    public Double calculateVehicleDepreciation(Vehicle vehicle) {
        if (vehicle.getPurchasePrice() == null || vehicle.getYearManufactured() == null) {
            return null;
        }
        
        Integer vehicleAge = vehicle.getVehicleAge();
        if (vehicleAge == null) return null;
        
        // Taux de dépréciation annuel (15% pour les voitures)
        double annualDepreciationRate = 0.15;
        double depreciationFactor = Math.pow(1 - annualDepreciationRate, vehicleAge);
        
        return vehicle.getPurchasePrice().doubleValue() * depreciationFactor;
    }
}

package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Vehicle;
import com.lic.Springbootinsurancemanagementplatform.entity.Driver;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class AutoInsuranceCalculator {
    
    // Primes de base par type de véhicule
    private static final BigDecimal BASE_PRIME_CAR = new BigDecimal("400.00");
    private static final BigDecimal BASE_PRIME_MOTORCYCLE = new BigDecimal("200.00");
    private static final BigDecimal BASE_PRIME_TRUCK = new BigDecimal("800.00");
    private static final BigDecimal BASE_PRIME_VAN = new BigDecimal("600.00");
    private static final BigDecimal BASE_PRIME_BUS = new BigDecimal("1000.00");
    private static final BigDecimal BASE_PRIME_TRAILER = new BigDecimal("300.00");
    
    public BigDecimal calculatePremium(Vehicle vehicle, Driver driver) {
        if (vehicle == null || driver == null) {
            throw new IllegalArgumentException("Véhicule et conducteur sont requis");
        }
        
        // 1. Prime de base selon le type de véhicule
        BigDecimal basePrime = getBasePrime(vehicle.getVehicleType());
        
        // 2. Calcul des facteurs de risque
        BigDecimal riskMultiplier = calculateRiskMultiplier(vehicle, driver);
        
        // 3. Calcul des facteurs de réduction
        BigDecimal reductionFactor = calculateReductionFactor(vehicle, driver);
        
        // 4. Calcul de la prime finale
        BigDecimal finalPrime = basePrime
            .multiply(riskMultiplier)
            .multiply(reductionFactor);
        
        // Arrondir à 2 décimales
        return finalPrime.setScale(2, RoundingMode.HALF_UP);
    }
    
    private BigDecimal getBasePrime(Vehicle.VehicleType vehicleType) {
        if (vehicleType == null) {
            return BASE_PRIME_CAR; // Par défaut
        }
        
        switch (vehicleType) {
            case CAR:
                return BASE_PRIME_CAR;
            case MOTORCYCLE:
                return BASE_PRIME_MOTORCYCLE;
            case TRUCK:
                return BASE_PRIME_TRUCK;
            case VAN:
                return BASE_PRIME_VAN;
            case BUS:
                return BASE_PRIME_BUS;
            case TRAILER:
                return BASE_PRIME_TRAILER;
            default:
                return BASE_PRIME_CAR;
        }
    }
    
    private BigDecimal calculateRiskMultiplier(Vehicle vehicle, Driver driver) {
        BigDecimal multiplier = BigDecimal.ONE; // Commence à 1.0 (pas de modification)
        
        // Facteurs de risque du véhicule
        multiplier = multiplier.add(calculateVehicleRiskFactors(vehicle));
        
        // Facteurs de risque du conducteur
        multiplier = multiplier.add(calculateDriverRiskFactors(driver));
        
        // Le multiplicateur ne peut pas être inférieur à 0.5 (prime minimum)
        return multiplier.max(new BigDecimal("0.5"));
    }
    
    private BigDecimal calculateVehicleRiskFactors(Vehicle vehicle) {
        BigDecimal riskFactor = BigDecimal.ZERO;
        
        // Âge du véhicule
        Integer vehicleAge = vehicle.getVehicleAge();
        if (vehicleAge != null && vehicleAge > 5) {
            // +5% par an au-delà de 5 ans
            int extraYears = vehicleAge - 5;
            riskFactor = riskFactor.add(new BigDecimal(extraYears * 0.05));
        }
        
        // Type de véhicule
        if (vehicle.getVehicleType() != null) {
            switch (vehicle.getVehicleType()) {
                case MOTORCYCLE:
                    riskFactor = riskFactor.add(new BigDecimal("0.50")); // +50%
                    break;
                case TRUCK:
                    riskFactor = riskFactor.add(new BigDecimal("0.30")); // +30%
                    break;
                case VAN:
                    riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
                    break;
                case BUS:
                    riskFactor = riskFactor.add(new BigDecimal("0.40")); // +40%
                    break;
                default:
                    break;
            }
        }
        
        // État du véhicule
        if (vehicle.getIsStolen() != null && vehicle.getIsStolen()) {
            riskFactor = riskFactor.add(new BigDecimal("1.00")); // +100%
        }
        
        if (vehicle.getIsDamaged() != null && vehicle.getIsDamaged()) {
            riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
        }
        
        // Inspection expirée
        if (vehicle.isInspectionDue()) {
            riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
        }
        
        return riskFactor;
    }
    
    private BigDecimal calculateDriverRiskFactors(Driver driver) {
        BigDecimal riskFactor = BigDecimal.ZERO;
        
        // Expérience de conduite
        if (driver.getDrivingExperienceYears() != null) {
            if (driver.getDrivingExperienceYears() < 2) {
                riskFactor = riskFactor.add(new BigDecimal("0.30")); // +30%
            } else if (driver.getDrivingExperienceYears() < 5) {
                riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
            }
        }
        
        // Âge au permis
        if (driver.getAgeAtLicense() != null && driver.getAgeAtLicense() < 21) {
            riskFactor = riskFactor.add(new BigDecimal("0.25")); // +25%
        }
        
        // Historique d'accidents
        if (driver.getAccidentCount() != null && driver.getAccidentCount() > 0) {
            riskFactor = riskFactor.add(new BigDecimal(driver.getAccidentCount() * 0.20)); // +20% par accident
        }
        
        // Violations
        if (driver.getViolationCount() != null && driver.getViolationCount() > 0) {
            riskFactor = riskFactor.add(new BigDecimal(driver.getViolationCount() * 0.10)); // +10% par violation
        }
        
        // Kilométrage annuel
        if (driver.getAnnualMileage() != null) {
            if (driver.getAnnualMileage() > 30000) {
                riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
            } else if (driver.getAnnualMileage() > 20000) {
                riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
            }
        }
        
        return riskFactor;
    }
    
    private BigDecimal calculateReductionFactor(Vehicle vehicle, Driver driver) {
        BigDecimal reductionFactor = BigDecimal.ONE; // Commence à 1.0 (pas de réduction)
        
        // Facteurs de réduction du véhicule
        reductionFactor = reductionFactor.subtract(calculateVehicleReductionFactors(vehicle));
        
        // Facteurs de réduction du conducteur
        reductionFactor = reductionFactor.subtract(calculateDriverReductionFactors(driver));
        
        // La réduction ne peut pas dépasser 50% (prime minimum)
        return reductionFactor.max(new BigDecimal("0.5"));
    }
    
    private BigDecimal calculateVehicleReductionFactors(Vehicle vehicle) {
        BigDecimal reduction = BigDecimal.ZERO;
        
        // Système anti-vol (sera géré côté conducteur)
        // Pas de réduction spécifique au véhicule pour l'instant
        
        return reduction;
    }
    
    private BigDecimal calculateDriverReductionFactors(Driver driver) {
        BigDecimal reduction = BigDecimal.ZERO;
        
        // Lieu de stationnement
        if (driver.getParkingLocation() != null) {
            switch (driver.getParkingLocation()) {
                case GARAGE:
                    reduction = reduction.add(new BigDecimal("0.10")); // -10%
                    break;
                case SECURE_PARKING:
                    reduction = reduction.add(new BigDecimal("0.10")); // -10%
                    break;
                case DRIVEWAY:
                    reduction = reduction.add(new BigDecimal("0.05")); // -5%
                    break;
                default:
                    break;
            }
        }
        
        // Système anti-vol
        if (driver.getAntiTheftSystem() != null && driver.getAntiTheftSystem()) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        // GPS tracking
        if (driver.getGpsTracking() != null && driver.getGpsTracking()) {
            reduction = reduction.add(new BigDecimal("0.03")); // -3%
        }
        
        // Expérience de conduite
        if (driver.getDrivingExperienceYears() != null && driver.getDrivingExperienceYears() >= 10) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        // Pas d'accidents
        if (driver.getAccidentCount() == null || driver.getAccidentCount() == 0) {
            reduction = reduction.add(new BigDecimal("0.10")); // -10%
        }
        
        return reduction;
    }
    
    // Méthode utilitaire pour obtenir le détail du calcul
    public PremiumCalculationDetail getCalculationDetail(Vehicle vehicle, Driver driver) {
        BigDecimal basePrime = getBasePrime(vehicle.getVehicleType());
        BigDecimal riskMultiplier = calculateRiskMultiplier(vehicle, driver);
        BigDecimal reductionFactor = calculateReductionFactor(vehicle, driver);
        BigDecimal finalPrime = calculatePremium(vehicle, driver);
        
        return new PremiumCalculationDetail(
            basePrime,
            riskMultiplier,
            reductionFactor,
            finalPrime,
            vehicle.getVehicleType().toString(),
            vehicle.getVehicleAge(),
            driver.getDrivingExperienceYears(),
            driver.getAccidentCount(),
            driver.getViolationCount()
        );
    }
    
    // Classe pour détailler le calcul
    public static class PremiumCalculationDetail {
        private final BigDecimal basePrime;
        private final BigDecimal riskMultiplier;
        private final BigDecimal reductionFactor;
        private final BigDecimal finalPrime;
        private final String vehicleType;
        private final Integer vehicleAge;
        private final Integer drivingExperience;
        private final Integer accidentCount;
        private final Integer violationCount;
        
        public PremiumCalculationDetail(BigDecimal basePrime, BigDecimal riskMultiplier, 
                                      BigDecimal reductionFactor, BigDecimal finalPrime,
                                      String vehicleType, Integer vehicleAge, 
                                      Integer drivingExperience, Integer accidentCount, 
                                      Integer violationCount) {
            this.basePrime = basePrime;
            this.riskMultiplier = riskMultiplier;
            this.reductionFactor = reductionFactor;
            this.finalPrime = finalPrime;
            this.vehicleType = vehicleType;
            this.vehicleAge = vehicleAge;
            this.drivingExperience = drivingExperience;
            this.accidentCount = accidentCount;
            this.violationCount = violationCount;
        }
        
        // Getters
        public BigDecimal getBasePrime() { return basePrime; }
        public BigDecimal getRiskMultiplier() { return riskMultiplier; }
        public BigDecimal getReductionFactor() { return reductionFactor; }
        public BigDecimal getFinalPrime() { return finalPrime; }
        public String getVehicleType() { return vehicleType; }
        public Integer getVehicleAge() { return vehicleAge; }
        public Integer getDrivingExperience() { return drivingExperience; }
        public Integer getAccidentCount() { return accidentCount; }
        public Integer getViolationCount() { return violationCount; }
    }
}

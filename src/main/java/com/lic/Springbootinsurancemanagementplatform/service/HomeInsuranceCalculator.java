package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Property;
import com.lic.Springbootinsurancemanagementplatform.entity.Tenant;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class HomeInsuranceCalculator {
    
    // Primes de base par type de propriété
    private static final BigDecimal BASE_PRIME_APARTMENT = new BigDecimal("200.00");
    private static final BigDecimal BASE_PRIME_HOUSE = new BigDecimal("300.00");
    private static final BigDecimal BASE_PRIME_STUDIO = new BigDecimal("150.00");
    private static final BigDecimal BASE_PRIME_LOFT = new BigDecimal("250.00");
    private static final BigDecimal BASE_PRIME_PENTHOUSE = new BigDecimal("400.00");
    private static final BigDecimal BASE_PRIME_VILLA = new BigDecimal("500.00");
    private static final BigDecimal BASE_PRIME_TOWNHOUSE = new BigDecimal("350.00");
    private static final BigDecimal BASE_PRIME_DUPLEX = new BigDecimal("300.00");
    
    public BigDecimal calculatePremium(Property property, Tenant tenant) {
        if (property == null) {
            throw new IllegalArgumentException("Propriété est requise");
        }
        
        // 1. Prime de base selon le type de propriété
        BigDecimal basePrime = getBasePrime(property.getPropertyType());
        
        // 2. Calcul des facteurs de risque
        BigDecimal riskMultiplier = calculateRiskMultiplier(property, tenant);
        
        // 3. Calcul des facteurs de réduction
        BigDecimal reductionFactor = calculateReductionFactor(property, tenant);
        
        // 4. Calcul de la prime finale
        BigDecimal finalPrime = basePrime
            .multiply(riskMultiplier)
            .multiply(reductionFactor);
        
        // Arrondir à 2 décimales
        return finalPrime.setScale(2, RoundingMode.HALF_UP);
    }
    
    private BigDecimal getBasePrime(Property.PropertyType propertyType) {
        if (propertyType == null) {
            return BASE_PRIME_APARTMENT; // Par défaut
        }
        
        switch (propertyType) {
            case APARTMENT:
                return BASE_PRIME_APARTMENT;
            case HOUSE:
                return BASE_PRIME_HOUSE;
            case STUDIO:
                return BASE_PRIME_STUDIO;
            case LOFT:
                return BASE_PRIME_LOFT;
            case PENTHOUSE:
                return BASE_PRIME_PENTHOUSE;
            case VILLA:
                return BASE_PRIME_VILLA;
            case TOWNHOUSE:
                return BASE_PRIME_TOWNHOUSE;
            case DUPLEX:
                return BASE_PRIME_DUPLEX;
            default:
                return BASE_PRIME_APARTMENT;
        }
    }
    
    private BigDecimal calculateRiskMultiplier(Property property, Tenant tenant) {
        BigDecimal multiplier = BigDecimal.ONE; // Commence à 1.0 (pas de modification)
        
        // Facteurs de risque de la propriété
        multiplier = multiplier.add(calculatePropertyRiskFactors(property));
        
        // Facteurs de risque du locataire (si fourni)
        if (tenant != null) {
            multiplier = multiplier.add(calculateTenantRiskFactors(tenant));
        }
        
        // Le multiplicateur ne peut pas être inférieur à 0.5 (prime minimum)
        return multiplier.max(new BigDecimal("0.5"));
    }
    
    private BigDecimal calculatePropertyRiskFactors(Property property) {
        BigDecimal riskFactor = BigDecimal.ZERO;
        
        // Âge de la propriété
        Integer propertyAge = property.getPropertyAge();
        if (propertyAge != null) {
            if (propertyAge > 50) {
                riskFactor = riskFactor.add(new BigDecimal("0.30")); // +30%
            } else if (propertyAge > 30) {
                riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
            } else if (propertyAge > 15) {
                riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
            }
        }
        
        // Type de propriété
        if (property.getPropertyType() != null) {
            switch (property.getPropertyType()) {
                case HOUSE:
                case VILLA:
                    riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
                    break;
                case STUDIO:
                    riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
                    break;
                case PENTHOUSE:
                    riskFactor = riskFactor.add(new BigDecimal("0.25")); // +25%
                    break;
                default:
                    break;
            }
        }
        
        // État de la propriété
        if (property.getRoofCondition() != null) {
            switch (property.getRoofCondition()) {
                case POOR:
                    riskFactor = riskFactor.add(new BigDecimal("0.25")); // +25%
                    break;
                case CRITICAL:
                    riskFactor = riskFactor.add(new BigDecimal("0.40")); // +40%
                    break;
                default:
                    break;
            }
        }
        
        if (property.getElectricalCondition() != null) {
            switch (property.getElectricalCondition()) {
                case POOR:
                    riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
                    break;
                case CRITICAL:
                    riskFactor = riskFactor.add(new BigDecimal("0.35")); // +35%
                    break;
                default:
                    break;
            }
        }
        
        if (property.getPlumbingCondition() != null) {
            switch (property.getPlumbingCondition()) {
                case POOR:
                    riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
                    break;
                case CRITICAL:
                    riskFactor = riskFactor.add(new BigDecimal("0.35")); // +35%
                    break;
                default:
                    break;
            }
        }
        
        // Risques naturels
        if (property.getFloodRisk() != null) {
            switch (property.getFloodRisk()) {
                case MEDIUM:
                    riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
                    break;
                case HIGH:
                    riskFactor = riskFactor.add(new BigDecimal("0.30")); // +30%
                    break;
                case VERY_HIGH:
                    riskFactor = riskFactor.add(new BigDecimal("0.50")); // +50%
                    break;
                default:
                    break;
            }
        }
        
        if (property.getEarthquakeRisk() != null) {
            switch (property.getEarthquakeRisk()) {
                case MEDIUM:
                    riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
                    break;
                case HIGH:
                    riskFactor = riskFactor.add(new BigDecimal("0.25")); // +25%
                    break;
                case VERY_HIGH:
                    riskFactor = riskFactor.add(new BigDecimal("0.40")); // +40%
                    break;
                default:
                    break;
            }
        }
        
        // Occupation
        if (property.getIsOccupied() != null && !property.getIsOccupied()) {
            riskFactor = riskFactor.add(new BigDecimal("0.25")); // +25% (propriété vacante)
        }
        
        // Surface (plus grande = plus de risques)
        if (property.getSurfaceArea() != null) {
            if (property.getSurfaceArea() > 200) {
                riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
            } else if (property.getSurfaceArea() > 100) {
                riskFactor = riskFactor.add(new BigDecimal("0.05")); // +5%
            }
        }
        
        return riskFactor;
    }
    
    private BigDecimal calculateTenantRiskFactors(Tenant tenant) {
        BigDecimal riskFactor = BigDecimal.ZERO;
        
        // Âge du locataire
        Integer age = tenant.getAge();
        if (age != null) {
            if (age < 25) {
                riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
            } else if (age > 65) {
                riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
            }
        }
        
        // Statut d'emploi
        if (tenant.getEmploymentStatus() != null) {
            switch (tenant.getEmploymentStatus()) {
                case UNEMPLOYED:
                    riskFactor = riskFactor.add(new BigDecimal("0.30")); // +30%
                    break;
                case STUDENT:
                    riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
                    break;
                case SELF_EMPLOYED:
                case FREELANCE:
                    riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
                    break;
                default:
                    break;
            }
        }
        
        // Revenus vs loyer
        if (tenant.getMonthlyIncome() != null && tenant.getMonthlyRent() != null) {
            double rentToIncomeRatio = tenant.getMonthlyRent() / tenant.getMonthlyIncome();
            if (rentToIncomeRatio > 0.4) {
                riskFactor = riskFactor.add(new BigDecimal("0.20")); // +20%
            } else if (rentToIncomeRatio > 0.3) {
                riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
            }
        }
        
        // Garant
        if (tenant.getHasGuarantor() != null && !tenant.getHasGuarantor()) {
            riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
        }
        
        // Animaux
        if (tenant.getHasPets() != null && tenant.getHasPets()) {
            riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
        }
        
        // Fumeur
        if (tenant.getSmokingStatus() == Tenant.SmokingStatus.SMOKER) {
            riskFactor = riskFactor.add(new BigDecimal("0.15")); // +15%
        }
        
        // Nombre d'occupants
        if (tenant.getNumberOfOccupants() != null && tenant.getNumberOfOccupants() > 4) {
            riskFactor = riskFactor.add(new BigDecimal("0.10")); // +10%
        }
        
        return riskFactor;
    }
    
    private BigDecimal calculateReductionFactor(Property property, Tenant tenant) {
        BigDecimal reductionFactor = BigDecimal.ONE; // Commence à 1.0 (pas de réduction)
        
        // Facteurs de réduction de la propriété
        reductionFactor = reductionFactor.subtract(calculatePropertyReductionFactors(property));
        
        // Facteurs de réduction du locataire (si fourni)
        if (tenant != null) {
            reductionFactor = reductionFactor.subtract(calculateTenantReductionFactors(tenant));
        }
        
        // La réduction ne peut pas dépasser 50% (prime minimum)
        return reductionFactor.max(new BigDecimal("0.5"));
    }
    
    private BigDecimal calculatePropertyReductionFactors(Property property) {
        BigDecimal reduction = BigDecimal.ZERO;
        
        // Systèmes de sécurité
        if (property.getSecuritySystem() != null && property.getSecuritySystem()) {
            reduction = reduction.add(new BigDecimal("0.10")); // -10%
        }
        
        if (property.getAlarmSystem() != null && property.getAlarmSystem()) {
            reduction = reduction.add(new BigDecimal("0.08")); // -8%
        }
        
        if (property.getFireDetection() != null && property.getFireDetection()) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        if (property.getBurglarProof() != null && property.getBurglarProof()) {
            reduction = reduction.add(new BigDecimal("0.07")); // -7%
        }
        
        // État excellent
        if (property.getRoofCondition() == Property.Condition.EXCELLENT) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        if (property.getElectricalCondition() == Property.Condition.EXCELLENT) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        if (property.getPlumbingCondition() == Property.Condition.EXCELLENT) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        // Rénovation récente
        if (property.getLastRenovationYear() != null) {
            int currentYear = java.time.LocalDate.now().getYear();
            int yearsSinceRenovation = currentYear - property.getLastRenovationYear();
            if (yearsSinceRenovation <= 5) {
                reduction = reduction.add(new BigDecimal("0.10")); // -10%
            } else if (yearsSinceRenovation <= 10) {
                reduction = reduction.add(new BigDecimal("0.05")); // -5%
            }
        }
        
        // Construction récente
        if (property.isNewConstruction()) {
            reduction = reduction.add(new BigDecimal("0.15")); // -15%
        }
        
        return reduction;
    }
    
    private BigDecimal calculateTenantReductionFactors(Tenant tenant) {
        BigDecimal reduction = BigDecimal.ZERO;
        
        // Assurance locative
        if (tenant.getHasRentalInsurance() != null && tenant.getHasRentalInsurance()) {
            reduction = reduction.add(new BigDecimal("0.10")); // -10%
        }
        
        // Garant
        if (tenant.getHasGuarantor() != null && tenant.getHasGuarantor()) {
            reduction = reduction.add(new BigDecimal("0.08")); // -8%
        }
        
        // Statut d'emploi stable
        if (tenant.getEmploymentStatus() != null) {
            switch (tenant.getEmploymentStatus()) {
                case EMPLOYED:
                    if (tenant.getEmploymentContractType() == Tenant.ContractType.CDI) {
                        reduction = reduction.add(new BigDecimal("0.05")); // -5%
                    }
                    break;
                default:
                    break;
            }
        }
        
        // Revenus élevés
        if (tenant.getMonthlyIncome() != null && tenant.getMonthlyIncome() > 5000) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        // Pas d'animaux
        if (tenant.getHasPets() != null && !tenant.getHasPets()) {
            reduction = reduction.add(new BigDecimal("0.03")); // -3%
        }
        
        // Non-fumeur
        if (tenant.getSmokingStatus() == Tenant.SmokingStatus.NON_SMOKER) {
            reduction = reduction.add(new BigDecimal("0.05")); // -5%
        }
        
        // Peu d'occupants
        if (tenant.getNumberOfOccupants() != null && tenant.getNumberOfOccupants() <= 2) {
            reduction = reduction.add(new BigDecimal("0.03")); // -3%
        }
        
        return reduction;
    }
    
    // Méthode utilitaire pour obtenir le détail du calcul
    public HomeInsuranceCalculationDetail getCalculationDetail(Property property, Tenant tenant) {
        BigDecimal basePrime = getBasePrime(property.getPropertyType());
        BigDecimal riskMultiplier = calculateRiskMultiplier(property, tenant);
        BigDecimal reductionFactor = calculateReductionFactor(property, tenant);
        BigDecimal finalPrime = calculatePremium(property, tenant);
        
        return new HomeInsuranceCalculationDetail(
            basePrime,
            riskMultiplier,
            reductionFactor,
            finalPrime,
            property.getPropertyType().toString(),
            property.getPropertyAge(),
            property.getSurfaceArea(),
            property.getIsOccupied(),
            tenant != null ? tenant.getAge() : null,
            tenant != null ? tenant.getEmploymentStatus() != null ? tenant.getEmploymentStatus().toString() : null : null,
            tenant != null ? tenant.getHasGuarantor() : null,
            tenant != null ? tenant.getHasRentalInsurance() : null
        );
    }
    
    // Classe pour détailler le calcul
    public static class HomeInsuranceCalculationDetail {
        private final BigDecimal basePrime;
        private final BigDecimal riskMultiplier;
        private final BigDecimal reductionFactor;
        private final BigDecimal finalPrime;
        private final String propertyType;
        private final Integer propertyAge;
        private final Double surfaceArea;
        private final Boolean isOccupied;
        private final Integer tenantAge;
        private final String employmentStatus;
        private final Boolean hasGuarantor;
        private final Boolean hasRentalInsurance;
        
        public HomeInsuranceCalculationDetail(BigDecimal basePrime, BigDecimal riskMultiplier, 
                                            BigDecimal reductionFactor, BigDecimal finalPrime,
                                            String propertyType, Integer propertyAge, 
                                            Double surfaceArea, Boolean isOccupied,
                                            Integer tenantAge, String employmentStatus,
                                            Boolean hasGuarantor, Boolean hasRentalInsurance) {
            this.basePrime = basePrime;
            this.riskMultiplier = riskMultiplier;
            this.reductionFactor = reductionFactor;
            this.finalPrime = finalPrime;
            this.propertyType = propertyType;
            this.propertyAge = propertyAge;
            this.surfaceArea = surfaceArea;
            this.isOccupied = isOccupied;
            this.tenantAge = tenantAge;
            this.employmentStatus = employmentStatus;
            this.hasGuarantor = hasGuarantor;
            this.hasRentalInsurance = hasRentalInsurance;
        }
        
        // Getters
        public BigDecimal getBasePrime() { return basePrime; }
        public BigDecimal getRiskMultiplier() { return riskMultiplier; }
        public BigDecimal getReductionFactor() { return reductionFactor; }
        public BigDecimal getFinalPrime() { return finalPrime; }
        public String getPropertyType() { return propertyType; }
        public Integer getPropertyAge() { return propertyAge; }
        public Double getSurfaceArea() { return surfaceArea; }
        public Boolean getIsOccupied() { return isOccupied; }
        public Integer getTenantAge() { return tenantAge; }
        public String getEmploymentStatus() { return employmentStatus; }
        public Boolean getHasGuarantor() { return hasGuarantor; }
        public Boolean getHasRentalInsurance() { return hasRentalInsurance; }
    }
}

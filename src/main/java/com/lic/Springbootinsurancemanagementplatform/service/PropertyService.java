package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Property;
import com.lic.Springbootinsurancemanagementplatform.entity.Client;
import com.lic.Springbootinsurancemanagementplatform.repository.PropertyRepository;
import com.lic.Springbootinsurancemanagementplatform.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {
    
    @Autowired
    private PropertyRepository propertyRepository;
    
    @Autowired
    private ClientRepository clientRepository;
    
    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }
    
    public Optional<Property> getPropertyById(Long id) {
        return propertyRepository.findById(id);
    }
    
    public Optional<Property> getPropertyByReference(String propertyReference) {
        return propertyRepository.findByPropertyReference(propertyReference);
    }
    
    public List<Property> getPropertiesByClientId(Long clientId) {
        return propertyRepository.findByClientId(clientId);
    }
    
    public List<Property> getPropertiesByType(Property.PropertyType propertyType) {
        return propertyRepository.findByPropertyType(propertyType);
    }
    
    public List<Property> getPropertiesByCity(String city) {
        return propertyRepository.findByCity(city);
    }
    
    public List<Property> getPropertiesByPostalCode(String postalCode) {
        return propertyRepository.findByPostalCode(postalCode);
    }
    
    public List<Property> getRentedProperties() {
        return propertyRepository.findByIsRented(true);
    }
    
    public List<Property> getOccupiedProperties() {
        return propertyRepository.findByIsOccupied(true);
    }
    
    public List<Property> getPropertiesWithSecurityFeatures() {
        return propertyRepository.findPropertiesWithSecurityFeatures();
    }
    
    public List<Property> getPropertiesWithPoorCondition() {
        return propertyRepository.findPropertiesWithPoorCondition();
    }
    
    public List<Property> getVacantProperties() {
        return propertyRepository.findVacantProperties();
    }
    
    public Property saveProperty(Property property) {
        property.setUpdatedAt(LocalDate.now());
        return propertyRepository.save(property);
    }
    
    public Property createProperty(Property property, Long clientId) {
        // Vérifier que le client existe
        Optional<Client> clientOpt = clientRepository.findById(clientId);
        if (clientOpt.isEmpty()) {
            throw new RuntimeException("Client non trouvé avec l'ID: " + clientId);
        }
        
        // Vérifier l'unicité de la référence
        if (propertyRepository.existsByPropertyReference(property.getPropertyReference())) {
            throw new RuntimeException("Propriété avec cette référence existe déjà");
        }
        
        property.setClient(clientOpt.get());
        property.setCreatedAt(LocalDate.now());
        property.setUpdatedAt(LocalDate.now());
        
        return propertyRepository.save(property);
    }
    
    public Property updateProperty(Long id, Property propertyDetails) {
        Optional<Property> propertyOpt = propertyRepository.findById(id);
        if (propertyOpt.isEmpty()) {
            throw new RuntimeException("Propriété non trouvée avec l'ID: " + id);
        }
        
        Property property = propertyOpt.get();
        
        // Mettre à jour les champs
        if (propertyDetails.getAddress() != null) {
            property.setAddress(propertyDetails.getAddress());
        }
        if (propertyDetails.getCity() != null) {
            property.setCity(propertyDetails.getCity());
        }
        if (propertyDetails.getPostalCode() != null) {
            property.setPostalCode(propertyDetails.getPostalCode());
        }
        if (propertyDetails.getPropertyType() != null) {
            property.setPropertyType(propertyDetails.getPropertyType());
        }
        if (propertyDetails.getConstructionYear() != null) {
            property.setConstructionYear(propertyDetails.getConstructionYear());
        }
        if (propertyDetails.getSurfaceArea() != null) {
            property.setSurfaceArea(propertyDetails.getSurfaceArea());
        }
        if (propertyDetails.getNumberOfRooms() != null) {
            property.setNumberOfRooms(propertyDetails.getNumberOfRooms());
        }
        if (propertyDetails.getPropertyValue() != null) {
            property.setPropertyValue(propertyDetails.getPropertyValue());
        }
        if (propertyDetails.getRentalValue() != null) {
            property.setRentalValue(propertyDetails.getRentalValue());
        }
        if (propertyDetails.getIsRented() != null) {
            property.setIsRented(propertyDetails.getIsRented());
        }
        if (propertyDetails.getIsOccupied() != null) {
            property.setIsOccupied(propertyDetails.getIsOccupied());
        }
        if (propertyDetails.getSecuritySystem() != null) {
            property.setSecuritySystem(propertyDetails.getSecuritySystem());
        }
        if (propertyDetails.getAlarmSystem() != null) {
            property.setAlarmSystem(propertyDetails.getAlarmSystem());
        }
        if (propertyDetails.getFireDetection() != null) {
            property.setFireDetection(propertyDetails.getFireDetection());
        }
        if (propertyDetails.getBurglarProof() != null) {
            property.setBurglarProof(propertyDetails.getBurglarProof());
        }
        if (propertyDetails.getFloodRisk() != null) {
            property.setFloodRisk(propertyDetails.getFloodRisk());
        }
        if (propertyDetails.getEarthquakeRisk() != null) {
            property.setEarthquakeRisk(propertyDetails.getEarthquakeRisk());
        }
        
        property.setUpdatedAt(LocalDate.now());
        return propertyRepository.save(property);
    }
    
    public void deleteProperty(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new RuntimeException("Propriété non trouvée avec l'ID: " + id);
        }
        propertyRepository.deleteById(id);
    }
    
    public boolean existsByPropertyReference(String propertyReference) {
        return propertyRepository.existsByPropertyReference(propertyReference);
    }
    
    public Long countPropertiesByClientId(Long clientId) {
        return propertyRepository.countByClientId(clientId);
    }
    
    public List<Object[]> getPropertyCountByType() {
        return propertyRepository.findPropertyCountByType();
    }
    
    public List<Object[]> getPropertyCountByCity() {
        return propertyRepository.findPropertyCountByCity();
    }
    
    public List<Object[]> getPropertyCountByHeatingType() {
        return propertyRepository.findPropertyCountByHeatingType();
    }
    
    public List<Object[]> getPropertyCountByOccupationType() {
        return propertyRepository.findPropertyCountByOccupationType();
    }
    
    public List<Object[]> getPropertyCountByFloodRisk() {
        return propertyRepository.findPropertyCountByFloodRisk();
    }
    
    public List<Object[]> getPropertyCountByEarthquakeRisk() {
        return propertyRepository.findPropertyCountByEarthquakeRisk();
    }
    
    public Double getAveragePropertyValue() {
        return propertyRepository.findAveragePropertyValue();
    }
    
    public Double getAverageRentalValue() {
        return propertyRepository.findAverageRentalValue();
    }
    
    public Double getAverageSurfaceArea() {
        return propertyRepository.findAverageSurfaceArea();
    }
    
    public List<Property> getMostExpensiveProperties() {
        return propertyRepository.findMostExpensiveProperties();
    }
    
    public List<Property> getHighestRentalValueProperties() {
        return propertyRepository.findHighestRentalValueProperties();
    }
    
    public List<Property> getLargestProperties() {
        return propertyRepository.findLargestProperties();
    }
    
    public List<Property> getNewestProperties() {
        return propertyRepository.findNewestProperties();
    }
    
    public List<Property> getOldestProperties() {
        return propertyRepository.findOldestProperties();
    }
    
    // Méthodes de calcul de risque
    public String calculatePropertyRiskLevel(Property property) {
        int riskScore = 0;
        
        // Âge de la propriété
        Integer propertyAge = property.getPropertyAge();
        if (propertyAge != null) {
            if (propertyAge > 50) riskScore += 3;
            else if (propertyAge > 30) riskScore += 2;
            else if (propertyAge > 15) riskScore += 1;
        }
        
        // Type de propriété
        if (property.getPropertyType() != null) {
            switch (property.getPropertyType()) {
                case HOUSE:
                case VILLA:
                    riskScore += 1; // Plus de risques
                    break;
                case STUDIO:
                    riskScore += 1; // Plus petit, plus de risques
                    break;
                default:
                    break;
            }
        }
        
        // État de la propriété
        if (property.getRoofCondition() != null) {
            switch (property.getRoofCondition()) {
                case POOR:
                    riskScore += 2;
                    break;
                case CRITICAL:
                    riskScore += 3;
                    break;
                default:
                    break;
            }
        }
        
        if (property.getElectricalCondition() != null) {
            switch (property.getElectricalCondition()) {
                case POOR:
                    riskScore += 2;
                    break;
                case CRITICAL:
                    riskScore += 3;
                    break;
                default:
                    break;
            }
        }
        
        if (property.getPlumbingCondition() != null) {
            switch (property.getPlumbingCondition()) {
                case POOR:
                    riskScore += 2;
                    break;
                case CRITICAL:
                    riskScore += 3;
                    break;
                default:
                    break;
            }
        }
        
        // Risques naturels
        if (property.getFloodRisk() != null) {
            switch (property.getFloodRisk()) {
                case MEDIUM:
                    riskScore += 1;
                    break;
                case HIGH:
                    riskScore += 2;
                    break;
                case VERY_HIGH:
                    riskScore += 3;
                    break;
                default:
                    break;
            }
        }
        
        if (property.getEarthquakeRisk() != null) {
            switch (property.getEarthquakeRisk()) {
                case MEDIUM:
                    riskScore += 1;
                    break;
                case HIGH:
                    riskScore += 2;
                    break;
                case VERY_HIGH:
                    riskScore += 3;
                    break;
                default:
                    break;
            }
        }
        
        // Occupation
        if (property.getIsOccupied() != null && !property.getIsOccupied()) {
            riskScore += 2; // Propriété vacante = plus de risques
        }
        
        if (riskScore >= 6) return "HIGH";
        else if (riskScore >= 3) return "MEDIUM";
        else return "LOW";
    }
    
    public Double calculatePropertyDepreciation(Property property) {
        if (property.getPropertyValue() == null || property.getConstructionYear() == null) {
            return null;
        }
        
        Integer propertyAge = property.getPropertyAge();
        if (propertyAge == null) return null;
        
        // Taux de dépréciation annuel (2% pour l'immobilier)
        double annualDepreciationRate = 0.02;
        double depreciationFactor = Math.pow(1 - annualDepreciationRate, propertyAge);
        
        return property.getPropertyValue().doubleValue() * depreciationFactor;
    }
}

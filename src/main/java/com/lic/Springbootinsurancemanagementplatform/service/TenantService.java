package com.lic.Springbootinsurancemanagementplatform.service;

import com.lic.Springbootinsurancemanagementplatform.entity.Tenant;
import com.lic.Springbootinsurancemanagementplatform.entity.Client;
import com.lic.Springbootinsurancemanagementplatform.entity.Property;
import com.lic.Springbootinsurancemanagementplatform.repository.TenantRepository;
import com.lic.Springbootinsurancemanagementplatform.repository.ClientRepository;
import com.lic.Springbootinsurancemanagementplatform.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TenantService {
    
    @Autowired
    private TenantRepository tenantRepository;
    
    @Autowired
    private ClientRepository clientRepository;
    
    @Autowired
    private PropertyRepository propertyRepository;
    
    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }
    
    public Optional<Tenant> getTenantById(Long id) {
        return tenantRepository.findById(id);
    }
    
    public Optional<Tenant> getTenantByReference(String tenantReference) {
        return tenantRepository.findByTenantReference(tenantReference);
    }
    
    public Optional<Tenant> getTenantByEmail(String email) {
        return tenantRepository.findByEmail(email);
    }
    
    public List<Tenant> getTenantsByClientId(Long clientId) {
        return tenantRepository.findByClientId(clientId);
    }
    
    public List<Tenant> getTenantsByPropertyId(Long propertyId) {
        return tenantRepository.findByPropertyId(propertyId);
    }
    
    public List<Tenant> getTenantsByEmploymentStatus(Tenant.EmploymentStatus employmentStatus) {
        return tenantRepository.findByEmploymentStatus(employmentStatus);
    }
    
    public List<Tenant> getPrimaryTenants() {
        return tenantRepository.findByIsPrimaryTenant(true);
    }
    
    public List<Tenant> getTenantsWithGuarantor() {
        return tenantRepository.findByHasGuarantor(true);
    }
    
    public List<Tenant> getTenantsWithRentalInsurance() {
        return tenantRepository.findByHasRentalInsurance(true);
    }
    
    public List<Tenant> getTenantsWithPets() {
        return tenantRepository.findByHasPets(true);
    }
    
    public List<Tenant> getActiveTenants() {
        return tenantRepository.findActiveTenants();
    }
    
    public List<Tenant> getTenantsWithExpiredLease() {
        return tenantRepository.findTenantsWithExpiredLease();
    }
    
    public List<Tenant> getTenantsWithExpiringLease(LocalDate futureDate) {
        return tenantRepository.findTenantsWithExpiringLease(futureDate);
    }
    
    public List<Tenant> getUnemployedTenants() {
        return tenantRepository.findUnemployedTenants();
    }
    
    public List<Tenant> getStudentTenants() {
        return tenantRepository.findStudentTenants();
    }
    
    public List<Tenant> getSelfEmployedTenants() {
        return tenantRepository.findSelfEmployedTenants();
    }
    
    public List<Tenant> getTenantsWithHighRentToIncomeRatio() {
        return tenantRepository.findTenantsWithHighRentToIncomeRatio();
    }
    
    public List<Tenant> getTenantsWithoutGuarantor() {
        return tenantRepository.findTenantsWithoutGuarantor();
    }
    
    public List<Tenant> getTenantsWithoutRentalInsurance() {
        return tenantRepository.findTenantsWithoutRentalInsurance();
    }
    
    public Tenant saveTenant(Tenant tenant) {
        tenant.setUpdatedAt(LocalDateTime.now());
        return tenantRepository.save(tenant);
    }
    
    public Tenant createTenant(Tenant tenant, Long clientId, Long propertyId) {
        // Vérifier que le client existe
        Optional<Client> clientOpt = clientRepository.findById(clientId);
        if (clientOpt.isEmpty()) {
            throw new RuntimeException("Client non trouvé avec l'ID: " + clientId);
        }
        
        // Vérifier que la propriété existe
        Optional<Property> propertyOpt = propertyRepository.findById(propertyId);
        if (propertyOpt.isEmpty()) {
            throw new RuntimeException("Propriété non trouvée avec l'ID: " + propertyId);
        }
        
        // Vérifier l'unicité de la référence
        if (tenantRepository.existsByTenantReference(tenant.getTenantReference())) {
            throw new RuntimeException("Locataire avec cette référence existe déjà");
        }
        
        // Vérifier l'unicité de l'email
        if (tenantRepository.existsByEmail(tenant.getEmail())) {
            throw new RuntimeException("Locataire avec cet email existe déjà");
        }
        
        tenant.setClient(clientOpt.get());
        tenant.setProperty(propertyOpt.get());
        tenant.setCreatedAt(LocalDateTime.now());
        tenant.setUpdatedAt(LocalDateTime.now());
        
        return tenantRepository.save(tenant);
    }
    
    public Tenant updateTenant(Long id, Tenant tenantDetails) {
        Optional<Tenant> tenantOpt = tenantRepository.findById(id);
        if (tenantOpt.isEmpty()) {
            throw new RuntimeException("Locataire non trouvé avec l'ID: " + id);
        }
        
        Tenant tenant = tenantOpt.get();
        
        // Mettre à jour les champs
        if (tenantDetails.getFirstName() != null) {
            tenant.setFirstName(tenantDetails.getFirstName());
        }
        if (tenantDetails.getLastName() != null) {
            tenant.setLastName(tenantDetails.getLastName());
        }
        if (tenantDetails.getEmail() != null) {
            tenant.setEmail(tenantDetails.getEmail());
        }
        if (tenantDetails.getPhone() != null) {
            tenant.setPhone(tenantDetails.getPhone());
        }
        if (tenantDetails.getDateOfBirth() != null) {
            tenant.setDateOfBirth(tenantDetails.getDateOfBirth());
        }
        if (tenantDetails.getOccupation() != null) {
            tenant.setOccupation(tenantDetails.getOccupation());
        }
        if (tenantDetails.getMonthlyIncome() != null) {
            tenant.setMonthlyIncome(tenantDetails.getMonthlyIncome());
        }
        if (tenantDetails.getEmploymentStatus() != null) {
            tenant.setEmploymentStatus(tenantDetails.getEmploymentStatus());
        }
        if (tenantDetails.getEmployerName() != null) {
            tenant.setEmployerName(tenantDetails.getEmployerName());
        }
        if (tenantDetails.getEmploymentContractType() != null) {
            tenant.setEmploymentContractType(tenantDetails.getEmploymentContractType());
        }
        if (tenantDetails.getLeaseStartDate() != null) {
            tenant.setLeaseStartDate(tenantDetails.getLeaseStartDate());
        }
        if (tenantDetails.getLeaseEndDate() != null) {
            tenant.setLeaseEndDate(tenantDetails.getLeaseEndDate());
        }
        if (tenantDetails.getMonthlyRent() != null) {
            tenant.setMonthlyRent(tenantDetails.getMonthlyRent());
        }
        if (tenantDetails.getSecurityDeposit() != null) {
            tenant.setSecurityDeposit(tenantDetails.getSecurityDeposit());
        }
        if (tenantDetails.getIsPrimaryTenant() != null) {
            tenant.setIsPrimaryTenant(tenantDetails.getIsPrimaryTenant());
        }
        if (tenantDetails.getHasGuarantor() != null) {
            tenant.setHasGuarantor(tenantDetails.getHasGuarantor());
        }
        if (tenantDetails.getGuarantorName() != null) {
            tenant.setGuarantorName(tenantDetails.getGuarantorName());
        }
        if (tenantDetails.getGuarantorPhone() != null) {
            tenant.setGuarantorPhone(tenantDetails.getGuarantorPhone());
        }
        if (tenantDetails.getGuarantorIncome() != null) {
            tenant.setGuarantorIncome(tenantDetails.getGuarantorIncome());
        }
        if (tenantDetails.getHasRentalInsurance() != null) {
            tenant.setHasRentalInsurance(tenantDetails.getHasRentalInsurance());
        }
        if (tenantDetails.getInsuranceCompany() != null) {
            tenant.setInsuranceCompany(tenantDetails.getInsuranceCompany());
        }
        if (tenantDetails.getInsurancePolicyNumber() != null) {
            tenant.setInsurancePolicyNumber(tenantDetails.getInsurancePolicyNumber());
        }
        if (tenantDetails.getHasPets() != null) {
            tenant.setHasPets(tenantDetails.getHasPets());
        }
        if (tenantDetails.getPetDescription() != null) {
            tenant.setPetDescription(tenantDetails.getPetDescription());
        }
        if (tenantDetails.getSmokingStatus() != null) {
            tenant.setSmokingStatus(tenantDetails.getSmokingStatus());
        }
        if (tenantDetails.getNumberOfOccupants() != null) {
            tenant.setNumberOfOccupants(tenantDetails.getNumberOfOccupants());
        }
        if (tenantDetails.getRelationshipStatus() != null) {
            tenant.setRelationshipStatus(tenantDetails.getRelationshipStatus());
        }
        if (tenantDetails.getHasChildren() != null) {
            tenant.setHasChildren(tenantDetails.getHasChildren());
        }
        if (tenantDetails.getNumberOfChildren() != null) {
            tenant.setNumberOfChildren(tenantDetails.getNumberOfChildren());
        }
        if (tenantDetails.getEmergencyContactName() != null) {
            tenant.setEmergencyContactName(tenantDetails.getEmergencyContactName());
        }
        if (tenantDetails.getEmergencyContactPhone() != null) {
            tenant.setEmergencyContactPhone(tenantDetails.getEmergencyContactPhone());
        }
        if (tenantDetails.getEmergencyContactRelationship() != null) {
            tenant.setEmergencyContactRelationship(tenantDetails.getEmergencyContactRelationship());
        }
        
        tenant.setUpdatedAt(LocalDateTime.now());
        return tenantRepository.save(tenant);
    }
    
    public void deleteTenant(Long id) {
        if (!tenantRepository.existsById(id)) {
            throw new RuntimeException("Locataire non trouvé avec l'ID: " + id);
        }
        tenantRepository.deleteById(id);
    }
    
    public boolean existsByTenantReference(String tenantReference) {
        return tenantRepository.existsByTenantReference(tenantReference);
    }
    
    public boolean existsByEmail(String email) {
        return tenantRepository.existsByEmail(email);
    }
    
    public Long countTenantsByClientId(Long clientId) {
        return tenantRepository.countByClientId(clientId);
    }
    
    public Long countTenantsByPropertyId(Long propertyId) {
        return tenantRepository.countByPropertyId(propertyId);
    }
    
    public List<Object[]> getTenantCountByEmploymentStatus() {
        return tenantRepository.findTenantCountByEmploymentStatus();
    }
    
    public List<Object[]> getTenantCountByContractType() {
        return tenantRepository.findTenantCountByContractType();
    }
    
    public List<Object[]> getTenantCountByOccupation() {
        return tenantRepository.findTenantCountByOccupation();
    }
    
    public List<Object[]> getTenantCountByEmployer() {
        return tenantRepository.findTenantCountByEmployer();
    }
    
    public List<Object[]> getTenantCountByInsuranceCompany() {
        return tenantRepository.findTenantCountByInsuranceCompany();
    }
    
    public List<Object[]> getTenantCountBySmokingStatus() {
        return tenantRepository.findTenantCountBySmokingStatus();
    }
    
    public List<Object[]> getTenantCountByRelationshipStatus() {
        return tenantRepository.findTenantCountByRelationshipStatus();
    }
    
    public Double getAverageMonthlyIncome() {
        return tenantRepository.findAverageMonthlyIncome();
    }
    
    public Double getAverageMonthlyRent() {
        return tenantRepository.findAverageMonthlyRent();
    }
    
    public Double getAverageSecurityDeposit() {
        return tenantRepository.findAverageSecurityDeposit();
    }
    
    public Double getAverageNumberOfOccupants() {
        return tenantRepository.findAverageNumberOfOccupants();
    }
    
    public List<Tenant> getTenantsByHighestIncome() {
        return tenantRepository.findTenantsByHighestIncome();
    }
    
    public List<Tenant> getTenantsByHighestRent() {
        return tenantRepository.findTenantsByHighestRent();
    }
    
    public List<Tenant> getOldestTenants() {
        return tenantRepository.findOldestTenants();
    }
    
    public List<Tenant> getYoungestTenants() {
        return tenantRepository.findYoungestTenants();
    }
    
    public List<Tenant> getNewestTenants() {
        return tenantRepository.findNewestTenants();
    }
    
    public List<Tenant> getLongestTenants() {
        return tenantRepository.findLongestTenants();
    }
    
    // Méthodes de calcul de risque
    public String calculateTenantRiskLevel(Tenant tenant) {
        return tenant.getRiskLevel();
    }
    
    public Double calculateTenantRiskScore(Tenant tenant) {
        double riskScore = 0.0;
        
        // Âge
        Integer age = tenant.getAge();
        if (age != null) {
            if (age < 25) {
                riskScore += 0.3;
            } else if (age > 65) {
                riskScore += 0.2;
            }
        }
        
        // Statut d'emploi
        if (tenant.getEmploymentStatus() != null) {
            switch (tenant.getEmploymentStatus()) {
                case UNEMPLOYED:
                    riskScore += 0.4;
                    break;
                case STUDENT:
                    riskScore += 0.3;
                    break;
                case SELF_EMPLOYED:
                case FREELANCE:
                    riskScore += 0.2;
                    break;
                default:
                    break;
            }
        }
        
        // Revenus vs loyer
        if (tenant.getMonthlyIncome() != null && tenant.getMonthlyRent() != null) {
            double rentToIncomeRatio = tenant.getMonthlyRent() / tenant.getMonthlyIncome();
            if (rentToIncomeRatio > 0.4) {
                riskScore += 0.3;
            } else if (rentToIncomeRatio > 0.3) {
                riskScore += 0.2;
            }
        }
        
        // Garant
        if (tenant.getHasGuarantor() != null && !tenant.getHasGuarantor()) {
            riskScore += 0.2;
        }
        
        // Animaux
        if (tenant.getHasPets() != null && tenant.getHasPets()) {
            riskScore += 0.1;
        }
        
        // Fumeur
        if (tenant.getSmokingStatus() == Tenant.SmokingStatus.SMOKER) {
            riskScore += 0.1;
        }
        
        // Assurance locative
        if (tenant.getHasRentalInsurance() != null && !tenant.getHasRentalInsurance()) {
            riskScore += 0.1;
        }
        
        return Math.max(0.0, Math.min(1.0, riskScore)); // Entre 0 et 1
    }
    
    public boolean isTenantEligibleForInsurance(Tenant tenant) {
        // Vérifier l'âge minimum (18 ans)
        Integer age = tenant.getAge();
        if (age != null && age < 18) {
            return false;
        }
        
        // Vérifier les revenus minimum
        if (tenant.getMonthlyIncome() != null && tenant.getMonthlyIncome() < 1000) {
            return false;
        }
        
        // Vérifier le ratio loyer/revenus
        if (tenant.getMonthlyIncome() != null && tenant.getMonthlyRent() != null) {
            double rentToIncomeRatio = tenant.getMonthlyRent() / tenant.getMonthlyIncome();
            if (rentToIncomeRatio > 0.5) {
                return false; // Loyer trop élevé par rapport aux revenus
            }
        }
        
        return true;
    }
}

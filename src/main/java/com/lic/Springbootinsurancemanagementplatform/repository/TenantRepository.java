package com.lic.Springbootinsurancemanagementplatform.repository;

import com.lic.Springbootinsurancemanagementplatform.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {
    
    Optional<Tenant> findByTenantReference(String tenantReference);
    
    Optional<Tenant> findByEmail(String email);
    
    boolean existsByTenantReference(String tenantReference);
    
    boolean existsByEmail(String email);
    
    List<Tenant> findByClientId(Long clientId);
    
    List<Tenant> findByPropertyId(Long propertyId);
    
    List<Tenant> findByFirstName(String firstName);
    
    List<Tenant> findByLastName(String lastName);
    
    List<Tenant> findByEmploymentStatus(Tenant.EmploymentStatus employmentStatus);
    
    List<Tenant> findByEmploymentContractType(Tenant.ContractType contractType);
    
    List<Tenant> findByIsPrimaryTenant(Boolean isPrimaryTenant);
    
    List<Tenant> findByHasGuarantor(Boolean hasGuarantor);
    
    List<Tenant> findByHasRentalInsurance(Boolean hasRentalInsurance);
    
    List<Tenant> findByHasPets(Boolean hasPets);
    
    List<Tenant> findBySmokingStatus(Tenant.SmokingStatus smokingStatus);
    
    List<Tenant> findByRelationshipStatus(Tenant.RelationshipStatus relationshipStatus);
    
    List<Tenant> findByHasChildren(Boolean hasChildren);
    
    @Query("SELECT t FROM Tenant t WHERE t.dateOfBirth BETWEEN :startDate AND :endDate")
    List<Tenant> findByDateOfBirthRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT t FROM Tenant t WHERE t.monthlyIncome BETWEEN :minIncome AND :maxIncome")
    List<Tenant> findByMonthlyIncomeRange(@Param("minIncome") Double minIncome, @Param("maxIncome") Double maxIncome);
    
    @Query("SELECT t FROM Tenant t WHERE t.monthlyRent BETWEEN :minRent AND :maxRent")
    List<Tenant> findByMonthlyRentRange(@Param("minRent") Double minRent, @Param("maxRent") Double maxRent);
    
    @Query("SELECT t FROM Tenant t WHERE t.securityDeposit BETWEEN :minDeposit AND :maxDeposit")
    List<Tenant> findBySecurityDepositRange(@Param("minDeposit") Double minDeposit, @Param("maxDeposit") Double maxDeposit);
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseStartDate BETWEEN :startDate AND :endDate")
    List<Tenant> findByLeaseStartDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseEndDate BETWEEN :startDate AND :endDate")
    List<Tenant> findByLeaseEndDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseEndDate < CURRENT_DATE")
    List<Tenant> findTenantsWithExpiredLease();
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseEndDate BETWEEN CURRENT_DATE AND :futureDate")
    List<Tenant> findTenantsWithExpiringLease(@Param("futureDate") LocalDate futureDate);
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseStartDate <= CURRENT_DATE AND t.leaseEndDate >= CURRENT_DATE")
    List<Tenant> findActiveTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.numberOfOccupants BETWEEN :minOccupants AND :maxOccupants")
    List<Tenant> findByNumberOfOccupantsRange(@Param("minOccupants") Integer minOccupants, @Param("maxOccupants") Integer maxOccupants);
    
    @Query("SELECT t FROM Tenant t WHERE t.numberOfChildren BETWEEN :minChildren AND :maxChildren")
    List<Tenant> findByNumberOfChildrenRange(@Param("minChildren") Integer minChildren, @Param("maxChildren") Integer maxChildren);
    
    @Query("SELECT t FROM Tenant t WHERE t.occupation = :occupation")
    List<Tenant> findByOccupation(@Param("occupation") String occupation);
    
    @Query("SELECT t FROM Tenant t WHERE t.employerName = :employerName")
    List<Tenant> findByEmployerName(@Param("employerName") String employerName);
    
    @Query("SELECT t FROM Tenant t WHERE t.insuranceCompany = :insuranceCompany")
    List<Tenant> findByInsuranceCompany(@Param("insuranceCompany") String insuranceCompany);
    
    @Query("SELECT t FROM Tenant t WHERE t.guarantorName = :guarantorName")
    List<Tenant> findByGuarantorName(@Param("guarantorName") String guarantorName);
    
    @Query("SELECT t FROM Tenant t WHERE t.guarantorIncome BETWEEN :minIncome AND :maxIncome")
    List<Tenant> findByGuarantorIncomeRange(@Param("minIncome") Double minIncome, @Param("maxIncome") Double maxIncome);
    
    @Query("SELECT COUNT(t) FROM Tenant t WHERE t.client.id = :clientId")
    Long countByClientId(@Param("clientId") Long clientId);
    
    @Query("SELECT COUNT(t) FROM Tenant t WHERE t.property.id = :propertyId")
    Long countByPropertyId(@Param("propertyId") Long propertyId);
    
    @Query("SELECT t.employmentStatus, COUNT(t) FROM Tenant t GROUP BY t.employmentStatus")
    List<Object[]> findTenantCountByEmploymentStatus();
    
    @Query("SELECT t.employmentContractType, COUNT(t) FROM Tenant t WHERE t.employmentContractType IS NOT NULL GROUP BY t.employmentContractType")
    List<Object[]> findTenantCountByContractType();
    
    @Query("SELECT t.occupation, COUNT(t) FROM Tenant t WHERE t.occupation IS NOT NULL GROUP BY t.occupation ORDER BY COUNT(t) DESC")
    List<Object[]> findTenantCountByOccupation();
    
    @Query("SELECT t.employerName, COUNT(t) FROM Tenant t WHERE t.employerName IS NOT NULL GROUP BY t.employerName ORDER BY COUNT(t) DESC")
    List<Object[]> findTenantCountByEmployer();
    
    @Query("SELECT t.insuranceCompany, COUNT(t) FROM Tenant t WHERE t.insuranceCompany IS NOT NULL GROUP BY t.insuranceCompany ORDER BY COUNT(t) DESC")
    List<Object[]> findTenantCountByInsuranceCompany();
    
    @Query("SELECT t.smokingStatus, COUNT(t) FROM Tenant t WHERE t.smokingStatus IS NOT NULL GROUP BY t.smokingStatus")
    List<Object[]> findTenantCountBySmokingStatus();
    
    @Query("SELECT t.relationshipStatus, COUNT(t) FROM Tenant t WHERE t.relationshipStatus IS NOT NULL GROUP BY t.relationshipStatus")
    List<Object[]> findTenantCountByRelationshipStatus();
    
    @Query("SELECT AVG(t.monthlyIncome) FROM Tenant t WHERE t.monthlyIncome IS NOT NULL")
    Double findAverageMonthlyIncome();
    
    @Query("SELECT AVG(t.monthlyRent) FROM Tenant t WHERE t.monthlyRent IS NOT NULL")
    Double findAverageMonthlyRent();
    
    @Query("SELECT AVG(t.securityDeposit) FROM Tenant t WHERE t.securityDeposit IS NOT NULL")
    Double findAverageSecurityDeposit();
    
    @Query("SELECT AVG(t.numberOfOccupants) FROM Tenant t WHERE t.numberOfOccupants IS NOT NULL")
    Double findAverageNumberOfOccupants();
    
    @Query("SELECT t FROM Tenant t WHERE t.monthlyIncome IS NOT NULL ORDER BY t.monthlyIncome DESC")
    List<Tenant> findTenantsByHighestIncome();
    
    @Query("SELECT t FROM Tenant t WHERE t.monthlyRent IS NOT NULL ORDER BY t.monthlyRent DESC")
    List<Tenant> findTenantsByHighestRent();
    
    @Query("SELECT t FROM Tenant t WHERE t.dateOfBirth IS NOT NULL ORDER BY t.dateOfBirth ASC")
    List<Tenant> findOldestTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.dateOfBirth IS NOT NULL ORDER BY t.dateOfBirth DESC")
    List<Tenant> findYoungestTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseStartDate IS NOT NULL ORDER BY t.leaseStartDate DESC")
    List<Tenant> findNewestTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.leaseStartDate IS NOT NULL ORDER BY t.leaseStartDate ASC")
    List<Tenant> findLongestTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.hasGuarantor = false")
    List<Tenant> findTenantsWithoutGuarantor();
    
    @Query("SELECT t FROM Tenant t WHERE t.hasRentalInsurance = false")
    List<Tenant> findTenantsWithoutRentalInsurance();
    
    @Query("SELECT t FROM Tenant t WHERE t.hasPets = true")
    List<Tenant> findTenantsWithPets();
    
    @Query("SELECT t FROM Tenant t WHERE t.smokingStatus = 'SMOKER'")
    List<Tenant> findSmokingTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.hasChildren = true")
    List<Tenant> findTenantsWithChildren();
    
    @Query("SELECT t FROM Tenant t WHERE t.employmentStatus = 'UNEMPLOYED'")
    List<Tenant> findUnemployedTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.employmentStatus = 'STUDENT'")
    List<Tenant> findStudentTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.employmentStatus = 'SELF_EMPLOYED' OR t.employmentStatus = 'FREELANCE'")
    List<Tenant> findSelfEmployedTenants();
    
    @Query("SELECT t FROM Tenant t WHERE t.monthlyIncome IS NOT NULL AND t.monthlyRent IS NOT NULL AND (t.monthlyRent / t.monthlyIncome) > 0.4")
    List<Tenant> findTenantsWithHighRentToIncomeRatio();
    
    @Query("SELECT t FROM Tenant t WHERE t.monthlyIncome IS NOT NULL AND t.monthlyRent IS NOT NULL AND (t.monthlyRent / t.monthlyIncome) < 0.2")
    List<Tenant> findTenantsWithLowRentToIncomeRatio();
}

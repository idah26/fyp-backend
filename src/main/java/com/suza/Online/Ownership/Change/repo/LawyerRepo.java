package com.suza.Online.Ownership.Change.repo;

import com.suza.Online.Ownership.Change.model.Lawyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LawyerRepo extends JpaRepository<Lawyer, Long> {
    
    Optional<Lawyer> findByEmail(String email);
    
    Optional<Lawyer> findByBarNumber(String barNumber);
    
    List<Lawyer> findByLicenseStatus(Lawyer.LicenseStatus licenseStatus);
    
    List<Lawyer> findBySpecialization(String specialization);
    
    List<Lawyer> findByLawFirm(String lawFirm);
    
    @Query("SELECT l FROM Lawyer l WHERE l.licenseStatus = 'ACTIVE' AND l.specialization LIKE %:specialization%")
    List<Lawyer> findActiveLawyersBySpecialization(@Param("specialization") String specialization);
    
    @Query("SELECT l FROM Lawyer l WHERE l.yearsOfExperience >= :minYears AND l.licenseStatus = 'ACTIVE'")
    List<Lawyer> findExperiencedActiveLawyers(@Param("minYears") Integer minYears);
    
    // Find lawyers with court orders
    @Query("SELECT l FROM Lawyer l WHERE l.courtOrders IS NOT EMPTY")
    List<Lawyer> findLawyersWithCourtOrders();
    
    // Find lawyers by number of court orders
    @Query("SELECT l FROM Lawyer l WHERE SIZE(l.courtOrders) >= :minCases")
    List<Lawyer> findLawyersWithMinimumCases(@Param("minCases") int minCases);
    
    boolean existsByBarNumber(String barNumber);
    
    boolean existsByEmail(String email);
}
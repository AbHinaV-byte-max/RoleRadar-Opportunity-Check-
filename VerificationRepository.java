package com.example.Opportunity_Detector.Repository;

import com.example.Opportunity_Detector.Entity.Verification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationRepository extends JpaRepository<Verification,Long> {
}

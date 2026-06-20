package com.example.Opportunity_Detector.Repository;

import com.example.Opportunity_Detector.Entity.Opportunity;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OpportunityRepository extends JpaRepository<Opportunity,Long> {
}

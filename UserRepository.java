package com.example.Opportunity_Detector.Repository;

import com.example.Opportunity_Detector.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    User findByEmail(String Email);
    void deleteByEmail(String Email);
}

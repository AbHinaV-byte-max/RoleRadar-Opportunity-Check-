package com.example.Opportunity_Detector.Service;

import com.example.Opportunity_Detector.Entity.Opportunity;
import com.example.Opportunity_Detector.Entity.User;
import com.example.Opportunity_Detector.Entity.Verification;
import com.example.Opportunity_Detector.Repository.OpportunityRepository;
import com.example.Opportunity_Detector.Repository.VerificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class VerificationService {

    @Autowired
    private VerificationRepository verificationRepository;
    @Autowired
    private OpportunityRepository opportunityRepository;

    @Autowired
    private OpportunityService opportunityService;
    @Autowired
    private UserService userService;

    public void SaveVoting(Long id,Verification vote,String key,int data,String Email){

        Opportunity opportunity = opportunityService.findById(id).orElse(null);

        User user = userService.findByEmail_1(Email);
        if(user == null){
            throw new RuntimeException("User not found with email: "+Email);
        }

        if(opportunity.equals("")){
            throw new RuntimeException("No Application is there for id: "+id);
        }

        Verification saved = verificationRepository.save(vote);
            opportunity.getStatus().put(key,data);

        userService.saveUser(user);
        opportunityService.saveApplication(opportunity);
        }
}

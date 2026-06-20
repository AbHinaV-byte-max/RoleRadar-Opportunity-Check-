package com.example.Opportunity_Detector.Service;

import com.example.Opportunity_Detector.Entity.Opportunity;
import com.example.Opportunity_Detector.Entity.User;
import com.example.Opportunity_Detector.Repository.OpportunityRepository;
import com.example.Opportunity_Detector.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Component
public class OpportunityService {

    @Autowired
    private OpportunityRepository opportunityRepository;
    @Autowired
    private UserService userService;

    @Transactional
    public void saveApplication(Opportunity application,String Email){

        User user = userService.findByEmail(Email);
        if(user == null){
            throw new RuntimeException("Email not found with this EmailId:"+Email);
        }
        application.setCreatedAt(LocalDate.now());
        Opportunity saved =  opportunityRepository.save(application);
        user.getPlacement_Opportunity().add(saved);
        userService.saveUser(user);
     }

     public Optional<Opportunity> findById(Long id){
        return opportunityRepository.findById(id);
     }

     public void saveInfo(Opportunity application){
        opportunityRepository.save(application);
     }

     @Transactional
    public boolean deleteInfoById(Long id,String Email){

       User user = userService.findByEmail(Email);

       boolean removed = user.getPlacement_Opportunity().removeIf(
               x -> x.getId().equals(id));

       if(removed){
           userService.saveUser(user);
           opportunityRepository.deleteById(id);
       }
       return removed;
    }

    public void saveApplication(Opportunity info){
        opportunityRepository.save(info);
    }
}

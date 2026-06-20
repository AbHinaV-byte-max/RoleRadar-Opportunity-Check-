package com.example.Opportunity_Detector.Controller;

import com.example.Opportunity_Detector.Entity.Opportunity;
import com.example.Opportunity_Detector.Entity.User;
import com.example.Opportunity_Detector.Repository.OpportunityRepository;
import com.example.Opportunity_Detector.Service.OpportunityService;
import com.example.Opportunity_Detector.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequestMapping("/Opportunity")
@RestController
public class OpportunityController {

    @Autowired
    private OpportunityService opportunityService;
    @Autowired
    private UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getOpportunity(){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String Email = authentication.getName();
        User user = userService.findByEmail(Email);

        if(user == null){
            return new ResponseEntity<>("User not found",HttpStatus.NOT_FOUND);
        }

        List<Opportunity> info = user.getPlacement_Opportunity();

        if(info != null && !info.isEmpty()){
            return new ResponseEntity<>(info,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/CreateContent")
    public ResponseEntity<?> createInfo(@RequestBody Opportunity application) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String Email = authentication.getName();
            opportunityService.saveApplication(application, Email);
            return new ResponseEntity<>(HttpStatus.OK);
        }

        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApplication(@PathVariable Long id){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String Email = authentication.getName();
        User user = userService.findByEmail(Email);

        boolean removed = opportunityService.deleteInfoById(id,Email);
        user.getPlacement_Opportunity().removeIf(x -> x.getId().equals(id));

        if(removed) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> UpdateInfo(@PathVariable Long id,
                                        @RequestBody Opportunity newInfo){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String Email = authentication.getName();

        User user = userService.findByEmail(Email);

        List<Opportunity> collect = user.getPlacement_Opportunity().stream().filter(
                x -> x.getId().equals(id)).collect(Collectors.toList());

        if(!collect.isEmpty()){
            Optional<Opportunity> Details = opportunityService.findById(id);

            if(Details.isPresent()){

                Opportunity old = opportunityService.findById(id).orElse(null);

                old.setCompanyName(newInfo.getCompanyName() != null && !newInfo.getCompanyName().isEmpty()
                        ? newInfo.getCompanyName() : old.getCompanyName());

                old.setApplicationLink(newInfo.getApplicationLink() != null && !newInfo.getApplicationLink().equals("")
                        ? newInfo.getApplicationLink() : old.getApplicationLink());

                old.setCreatedAt(LocalDate.now());

                old.setDescription(newInfo.getDescription() != null && !newInfo.getDescription().isEmpty()
                        ? newInfo.getDescription() : old.getDescription());

                old.setSource(newInfo.getSource() != null && !newInfo.getSource().isEmpty()
                        ? newInfo.getSource() : old.getSource());

                old.setRole(newInfo.getRole() != null && !newInfo.getRole().isEmpty()
                        ? newInfo.getRole() : old.getRole());

                opportunityService.saveInfo(old);
                return new ResponseEntity<>(old,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}


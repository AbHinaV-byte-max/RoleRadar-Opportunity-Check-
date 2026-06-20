package com.example.Opportunity_Detector.Controller;

import com.example.Opportunity_Detector.Entity.Verification;
import com.example.Opportunity_Detector.Service.VerificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vote")
public class VerificationController {

    @Autowired
    private VerificationService verificationService;

    @PostMapping("/userVote/{id}")
    public ResponseEntity<?> votingLong (@PathVariable Long id, @RequestBody Verification info){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        if(info.getSUSPICIOUS() == 1 ) {
            int vote_suspicious = info.getSUSPICIOUS();
            vote_suspicious += 1;
            verificationService.SaveVoting(id, info, "SUSPICIOUS", vote_suspicious, email);

        }
        if(info.getSPAM() == 1 ) {
            int vote_spam = info.getSPAM();
            vote_spam += 1;
            verificationService.SaveVoting(id, info,"SPAM",vote_spam, email);
        }
        if(info.getAUTHENTIC() == 1 ) {
            int vote_authentic = info.getAUTHENTIC();
            vote_authentic += 1;
            verificationService.SaveVoting(id, info,"AUTHENTIC",vote_authentic, email);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

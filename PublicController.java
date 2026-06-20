package com.example.Opportunity_Detector.Controller;

import com.example.Opportunity_Detector.Entity.User;
import com.example.Opportunity_Detector.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@RequestBody User user){
        User detail= userService.saveNewUser(user);
        return new ResponseEntity<>(detail, HttpStatus.OK);
    }
}

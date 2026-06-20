package com.example.Opportunity_Detector.Controller;
import com.example.Opportunity_Detector.Service.UserService;
import com.example.Opportunity_Detector.Entity.User;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userservice;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public ResponseEntity<?> getUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String Email = authentication.getName();
        User user = userservice.findByEmail(Email);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> DeleteUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String Email = authentication.getName();
        userservice.DeleteByEmail(Email);
        return new ResponseEntity<>(HttpStatus.OK);
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody User user){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String Email = authentication.getName();
        User UserInDb = userservice.findByEmail(Email);

        UserInDb.setPassword(passwordEncoder.encode(user.getPassword()));
        UserInDb.setEmail(user.getEmail());
        UserInDb.setName(user.getName());
        User detail=userservice.saveUser(UserInDb);
        return new ResponseEntity<>(detail,HttpStatus.OK);
    }
}

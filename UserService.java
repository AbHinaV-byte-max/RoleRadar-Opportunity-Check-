package com.example.Opportunity_Detector.Service;

import com.example.Opportunity_Detector.Repository.UserRepository;
import com.example.Opportunity_Detector.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User saveNewUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    String Voted = "";

    public User saveUser(User user){
         return userRepository.save(user);
    }

    public User findByEmail(String Email){
        return userRepository.findByEmail(Email);
    }


    public User findByEmail_1(String Email){
        if(Email.equals(Voted)){
            return null;
        }
        Voted = Email;
        return userRepository.findByEmail(Email);
    }


    @Transactional
    public void DeleteByEmail(String Email){
          userRepository.deleteByEmail(Email);
    }

//    public User updateName(User user){
//
//    }
}

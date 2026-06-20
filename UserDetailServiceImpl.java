package com.example.Opportunity_Detector.Service;

import com.example.Opportunity_Detector.Entity.User;
import com.example.Opportunity_Detector.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    public UserDetails loadUserByUsername(String Email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(Email);

        if(user != null){

            return org.springframework.security.core.userdetails.User.builder().
                    username(user.getEmail()).
                    password(user.getPassword()).
                    build();
        }

        throw new UsernameNotFoundException("This Email don't exists: "+Email);
    }
}

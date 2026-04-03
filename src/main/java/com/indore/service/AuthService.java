package com.indore.service;

import com.indore.entity.User;
import com.indore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
//    SLF4J
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public boolean validatedLogin(String username, String password){
        try{
            log.info("attempting login for user:{}", username);

            //find user by username
            User user = userRepository.findByUsername(username);
            if (user==null){
                log.warn("USER NOT FOUND", username);
                return false;
            }
            //check if user is active or not
            if (!user.getActive()){
                log.warn("user is inactive:{}", username);
            }


            //password validate

            boolean passwordMatches = passwordEncoder.matches(password, user.getPassword());
            if(passwordMatches){
                log.warn("Login successfully for user :{}",username);
                return true;
            }else {
                log.warn("invalid user for user:{}",username);
            }
        } catch (Exception e) {
            log.error("login validation error for user{}:",e.getMessage());
        }
        return false;
    }
}

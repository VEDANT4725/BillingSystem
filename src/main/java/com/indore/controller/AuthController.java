package com.indore.controller;

import com.indore.dto.LoginRequest;
import com.indore.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    public ResponseEntity<Map<String,String>> Login(@Valid @RequestBody LoginRequest loginRequest){
        try{
            boolean isvalid = authService.validatedLogin(loginRequest.getUseranme(), loginRequest.getPassword());
           if (isvalid){
               Map<String,String> response = new HashMap<>();
               response.put("message","authorized successfully");
               return ResponseEntity.ok(response);
           }else {
               Map<String,String> response = new HashMap<>();
               response.put("message","unauthorized enter correct username and password");
               return ResponseEntity.status(401).body(response);
           }
        } catch (Exception e) {
            Map<String,String> response = new HashMap<>();
            response.put("message","Login failed");
            return ResponseEntity.status(500).body(response);
        }
    }

    public ResponseEntity<Map<String,String>> logout(){
        try{
            Map<String,String> response = new HashMap<>();
            response.put("message","Looout successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String,String> response = new HashMap<>();
            response.put("message","Logout failed");
            return ResponseEntity.status(500).body(response);
        }
    }
}

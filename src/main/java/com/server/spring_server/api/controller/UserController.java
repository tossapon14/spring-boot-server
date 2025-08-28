package com.server.spring_server.api.controller;

import org.springframework.web.bind.annotation.RestController;

import com.server.spring_server.api.model.Login;
import com.server.spring_server.api.model.Signup;
import com.server.spring_server.api.model.User;
import com.server.spring_server.api.service.*;

import graphql.com.google.common.base.Optional;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {
    UserService userservice;

    public UserController() {
     userservice = UserService.getInstance();
    }
    @GetMapping("/")
    public String home() {
        return "application is running provide py tor.";
    }
    
   @PostMapping("/signup/up")
   public Signup postSignup(@RequestBody User data) {
      Signup s = userservice.setSignUp(data.getName(), data.getPassword(), data.getIspaId());
       return s ;
   }
   @PostMapping("/login/in")
   public User postMethodName(@RequestBody Login data) {  
     User user =  userservice.loginMatch(data); 
     return user;
   }
   
   @GetMapping("/user")
   public List<User> getMethodName() {
       return userservice.getAllUser();
   }
   

}

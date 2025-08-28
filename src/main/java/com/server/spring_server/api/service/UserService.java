package com.server.spring_server.api.service;

import java.util.ArrayList;
import java.util.List;

import com.server.spring_server.api.model.Ispa;
import com.server.spring_server.api.model.Login;
import com.server.spring_server.api.model.Signup;
import com.server.spring_server.api.model.User;

public class UserService {
      private List<User> allUser;
     private IspaService spaService;
     private static UserService instance;
     private UserService() {
          allUser = new ArrayList<>();
          spaService = IspaService.getInstance();
     }

     public Signup setSignUp(String name, String password, String ispaId) {
          try {
               for (User u : allUser) {
                    if (u.getName().equals(name)) {
                         return new Signup(false, "Can not use this name");
                    }
               }
               String sysId = AlphaString.ramdomText();
               User user = new User(name, password, ispaId, sysId);
               allUser.add(user);
               spaService.addIspa(ispaId, name, sysId);
               return new Signup(true, "Server save your name ready");

          } catch (Exception e) {
               e.printStackTrace();
          }

          return new Signup(false, "can not signup your name to Server");
     }

     public User loginMatch(Login login) {
          for (User user : allUser) {
               if (login.getName().equals(user.getName()) && login.getPassword().equals(user.getPassword())) {
                    User newUser = new User(user.getName(), null, user.getIspaId(), user.getSystemId());
                    return newUser;
               }
          }
          return new User();
     }

     public List<User> getAllUser() {
          for(User u:allUser){
              for(Ispa is:spaService.getAll()){
                 if(u.getIspaId().equals(is.getIspaId())){
                     u.setMode(is.getMode());
                 }
              }
          }
          return allUser;
     }

     public static UserService getInstance() {
          if (instance == null) {
               instance = new UserService();
          }
          return instance;
     }

}

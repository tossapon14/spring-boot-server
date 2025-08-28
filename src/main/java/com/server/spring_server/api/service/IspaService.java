package com.server.spring_server.api.service;

import java.util.ArrayList;
import java.util.List;

import com.server.spring_server.api.model.Ispa;

import graphql.com.google.common.base.Optional;


public class IspaService {
    private List<Ispa> ispa;
    private static IspaService instance;
    
   
    private IspaService() {
        ispa = new ArrayList<>();
    }
    public void addIspa(String id,String name,String system){
        Ispa one = new Ispa(ispa.size()+1,name, id, system, "0");
        ispa.add(one);
    } 
    public List<Ispa> getAll(){
        return ispa;
    }
    public Optional<Ispa> setIspaMode(String _id,String mode) {
        for(Ispa is:ispa){
            if(is.getIspaId().equals(_id)){
                is.setMode(mode);
              return Optional.of(is);
            }
        }
        return Optional.absent();
    }
    public Optional<Ispa> getIspa(String _id) {
        for(Ispa is:ispa){
            if(is.getIspaId().equals(_id)){
              return Optional.of(is);
            }
        }
        return Optional.absent();
    }
    public static IspaService getInstance() {
        if (instance == null) {
            instance = new IspaService();
        }
        return instance;
    }

}

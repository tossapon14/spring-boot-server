package com.server.spring_server.api.model;

public class Login {
    private String name;
    private String password;
    public String getName() {
        return name;
    }
    public String getPassword() {
        return password;
    }
    @Override
    public String toString(){
        return name+" "+password;
    }

}

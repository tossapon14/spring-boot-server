package com.server.spring_server.api.model;

import java.text.SimpleDateFormat;

public class User {
    private String name;
    private String password;
    private String ispaId;
    private String systemId;
    private String mode;
    private String time_stamp;

    public User() {
    }

    public User(String name, String password, String spaId, String systemId) {
        this.name = name;
        this.password = password;
        this.ispaId = spaId;
        this.systemId = systemId;
        this.mode = "0";

        this.time_stamp = new SimpleDateFormat("yyyy.MM.dd-HH.mm.ss").format(new java.util.Date());

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIspaId() {
        return ispaId;
    }

    public void setIspaId(String ispaId) {
        this.ispaId = ispaId;
    }

    public String getSystemId() {
        return systemId;
    }

    public void setSystemId(String systemId) {
        this.systemId = systemId;
    }
    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
    public String getTime_stamp() {
    return time_stamp;
    }
    public void setTime_stamp(String time_stamp) {
    this.time_stamp = time_stamp;
    }
}

package com.server.spring_server.api.model;

public class Ispa {
    private Integer num;
    private String name;
    private String ispaId;
    private String systemId;
    private String mode;

    public Ispa(Integer num, String name, String ispaId, String systemId, String mode) {
        this.num = num;
        this.name = name;
        this.ispaId = ispaId;
        this.systemId = systemId;
        this.mode = mode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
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

}

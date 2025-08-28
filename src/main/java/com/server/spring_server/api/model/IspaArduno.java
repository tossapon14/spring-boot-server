package com.server.spring_server.api.model;

public class IspaArduno {
    private Boolean exist;
    private String mode;
    private String ispaId;

    public IspaArduno(Boolean exist, String ispaId, String mode) {
        this.exist = exist;
        this.mode = mode;
        this.ispaId = ispaId;
    }

    public Boolean getExist() {
        return exist;
    }

    public void setExist(Boolean exist) {
        this.exist = exist;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getIspaId() {
        return ispaId;
    }

    public void setIspaId(String ispaId) {
        this.ispaId = ispaId;
    }

   

    
}

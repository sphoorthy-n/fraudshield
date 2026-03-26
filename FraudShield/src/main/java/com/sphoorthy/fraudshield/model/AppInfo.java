package com.sphoorthy.fraudshield.model;

public class AppInfo {

    private String name;
    private String status;
    private String version;
    private String owner;

    public AppInfo(String name, String status, String version, String owner) {
        this.name = name;
        this.status = status;
        this.version = version;
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getVersion() {
        return version;
    }

    public String getOwner() {
        return owner;
    }
}
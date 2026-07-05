/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yourclimateapp;

/**
 *
 * @author User
 */
public class warningInfo {
    public class Location {
    private String locationName;

    // Constructors
    public Location(String locationName) {
        this.locationName = locationName;
    }

    // Getters and Setters
    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }
    
    public class Danger {
    private String danger;

    // Constructors
    public Danger(String danger) {
        this.danger = danger;
    }

    // Getters and Setters
    public String getDanger() {
        return danger;
    }

    public void setDescription(String description) {
        this.danger = description;
    }
    
    public class PreventiveMeasures {
    private String preventiveMeasures;

    // Constructors
    public PreventiveMeasures(String preventiveMeasures) {
        this.preventiveMeasures = preventiveMeasures;
    }

    // Getters and Setters
    public String getMeasure() {
        return preventiveMeasures;
    }

    public void setMeasure(String preventiveMeasures) {
        this.preventiveMeasures = preventiveMeasures;
    }


    
}
    }
}
}

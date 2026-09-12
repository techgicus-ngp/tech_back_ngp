package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

@Entity
public class FreeConsultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String phoneNumber;
    private String preferredAreaOrProject;
    private String bestTimeToCall;

    public FreeConsultation() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPreferredAreaOrProject() {
        return preferredAreaOrProject;
    }

    public void setPreferredAreaOrProject(String preferredAreaOrProject) {
        this.preferredAreaOrProject = preferredAreaOrProject;
    }

    public String getBestTimeToCall() {
        return bestTimeToCall;
    }

    public void setBestTimeToCall(String bestTimeToCall) {
        this.bestTimeToCall = bestTimeToCall;
    }
}
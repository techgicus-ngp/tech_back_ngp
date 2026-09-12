package com.nagpurproperty.NagpurProperty.DTO;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerLoginResponse;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerLoginResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;

public class JwtResponse {

    private Admin admin;
    private String jwtToken;
    private Accountant accountant;
    private EmployeeRegister employee;
    private EngineerLoginResponse engineerResponse;
    private PartnerLoginResponse partner;
    private Head head;
    private Driver driver;
    private SuperEnginner superEnginner;
    private SuperAdmin superAdmin;



    public JwtResponse(Admin admin, String jwtToken, Accountant accountant, EmployeeRegister employee, EngineerLoginResponse engineerResponse, PartnerLoginResponse partner, Head head,Driver driver,SuperEnginner superEnginner,SuperAdmin superAdmin) {
        this.admin = admin;
        this.jwtToken = jwtToken;
        this.accountant = accountant;
        this.employee = employee;
        this.engineerResponse = engineerResponse;
        this.partner = partner;
        this.head = head;
        this.driver=driver;
        this.superEnginner=superEnginner;
        this.superAdmin=superAdmin;

    }

    public SuperAdmin getSuperAdmin() {
        return superAdmin;
    }

    public void setSuperAdmin(SuperAdmin superAdmin) {
        this.superAdmin = superAdmin;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public Accountant getAccountant() {
        return accountant;
    }

    public void setAccountant(Accountant accountant) {
        this.accountant = accountant;
    }

    public EmployeeRegister getEmployee() {
        return employee;
    }

    public void setEmployee(EmployeeRegister employee) {
        this.employee = employee;
    }

    public PartnerLoginResponse getPartner() {
        return partner;
    }

    public void setPartner(PartnerLoginResponse partner) {
        this.partner = partner;
    }


    public EngineerLoginResponse getEngineerResponse() {
        return engineerResponse;
    }

    public void setEngineerResponse(EngineerLoginResponse engineerResponse) {
        this.engineerResponse = engineerResponse;
    }

    public Head getHead() {
        return head;
    }

    public void setHead(Head head) {
        this.head = head;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public SuperEnginner getSuperEnginner() {
        return superEnginner;
    }

    public void setSuperEnginner(SuperEnginner superEnginner) {
        this.superEnginner = superEnginner;
    } }
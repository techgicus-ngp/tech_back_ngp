package com.nagpurproperty.NagpurProperty.Entity;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.MachineUsageType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class AddMachine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private String MachineName;
    private String Mechinetype;
    private String Manufacturer;
    private String model;
    private String ManufactureringYear;
    private String SerialNumber;
    private LocalDate PurchaseDate;
   // private Double PurchasePrice;
    private String CurrentLocation;
    private String OperatorName;
    private String fuleCapacity;
    @Enumerated(EnumType.STRING)
    private MachineUsageType usageType;

    private Double kmPerLiter;
    private Double literPerHour;
    private Double currentFuel;
    private String Description;

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL)
    private List<Trip> trips; // A machine can be used in many trips

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL)
    private List<MachineEmi> emis;

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL)
    private List<VehicleInsurance> insurances;

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL)
    private List<Maintenance> maintenances;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMachineName() {
        return MachineName;
    }

    public void setMachineName(String machineName) {
        MachineName = machineName;
    }

    public String getMechinetype() {
        return Mechinetype;
    }

    public void setMechinetype(String mechinetype) {
        Mechinetype = mechinetype;
    }

    public String getManufacturer() {
        return Manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        Manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufactureringYear() {
        return ManufactureringYear;
    }

    public void setManufactureringYear(String manufactureringYear) {
        ManufactureringYear = manufactureringYear;
    }

    public String getSerialNumber() {
        return SerialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        SerialNumber = serialNumber;
    }

    public LocalDate getPurchaseDate() {
        return PurchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        PurchaseDate = purchaseDate;
    }

//    public Double getPurchasePrice() {
//        return PurchasePrice;
//    }
//
//    public void setPurchasePrice(Double purchasePrice) {
//        PurchasePrice = purchasePrice;
//    }

    public String getCurrentLocation() {
        return CurrentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        CurrentLocation = currentLocation;
    }

    public String getOperatorName() {
        return OperatorName;
    }

    public void setOperatorName(String operatorName) {
        OperatorName = operatorName;
    }

    public String getFuleCapacity() {
        return fuleCapacity;
    }

    public void setFuleCapacity(String fuleCapacity) {
        this.fuleCapacity = fuleCapacity;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }

    public List<MachineEmi> getEmis() {
        return emis;
    }

    public void setEmis(List<MachineEmi> emis) {
        this.emis = emis;
    }

    public MachineUsageType getUsageType() {
        return usageType;
    }

    public void setUsageType(MachineUsageType usageType) {
        this.usageType = usageType;
    }

    public Double getKmPerLiter() {
        return kmPerLiter;
    }

    public void setKmPerLiter(Double kmPerLiter) {
        this.kmPerLiter = kmPerLiter;
    }

    public Double getLiterPerHour() {
        return literPerHour;
    }

    public void setLiterPerHour(Double literPerHour) {
        this.literPerHour = literPerHour;
    }

    public Double getCurrentFuel() {
        return currentFuel;
    }

    public void setCurrentFuel(Double currentFuel) {
        this.currentFuel = currentFuel;
    }

    public List<VehicleInsurance> getInsurances() {
        return insurances;
    }

    public void setInsurances(List<VehicleInsurance> insurances) {
        this.insurances = insurances;
    }

    public List<Maintenance> getMaintenances() {
        return maintenances;
    }

    public void setMaintenances(List<Maintenance> maintenances) {
        this.maintenances = maintenances;
    }
}

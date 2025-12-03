package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.Entity.VehicleInsurance;
import com.nagpurproperty.NagpurProperty.Repository.VehicleInsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleInsuranceService {
    @Autowired
    private VehicleInsuranceRepository vehicleInsuranceRepository;


    public VehicleInsurance create(VehicleInsurance insurance) {
        return vehicleInsuranceRepository.save(insurance);
    }

    public List<VehicleInsurance> getAll() {
        return vehicleInsuranceRepository.findAll();
    }

    public VehicleInsurance getById(Long id) {
        return vehicleInsuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found: " + id));
    }

    public VehicleInsurance update(Long id, VehicleInsurance updatedData) {
        VehicleInsurance existing = getById(id);

        existing.setMechineName(updatedData.getMechineName());
        existing.setInsuranceCompanyName(updatedData.getInsuranceCompanyName());
        existing.setAmount(updatedData.getAmount());
        existing.setStartDate(updatedData.getStartDate());
        existing.setEndDate(updatedData.getEndDate());
        existing.setInsuranceType(updatedData.getInsuranceType());

        if (updatedData.getImages() != null) {
            existing.setImages(updatedData.getImages());
        }

        existing.setForwhom(updatedData.getForwhom());

        return vehicleInsuranceRepository.save(existing);
    }

    public void delete(Long id) {
        vehicleInsuranceRepository.deleteById(id);
    }
}

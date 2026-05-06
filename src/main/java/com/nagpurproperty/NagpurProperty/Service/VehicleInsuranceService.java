package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.MachineDto.VehicleInsuranceResponse;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.VehicleInsurance;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.VehicleInsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
public class VehicleInsuranceService {
    @Autowired
    private VehicleInsuranceRepository vehicleInsuranceRepository;

    @Autowired
    private AddMachineRepository machineRepository;
//    @Autowired
//    private FileService fileService;

    @Autowired
    private FirebaseStorageService firebaseStorageService;


    public VehicleInsurance create(
            String mechineName,
            String insuranceCompanyName,
            Double amount,
            LocalDate startDate,
            LocalDate endDate,
            String insuranceType,
            String forwhom,
            Long machineId,
            MultipartFile insuranceImage,
            MultipartFile rcImage,
            MultipartFile driverLicenseImage,
            String IDBvalue
    ) throws IOException {

        AddMachine machine = machineRepository.findById(machineId)
                .orElseThrow(() -> new RuntimeException("Machine not found"));

        VehicleInsurance insurance = new VehicleInsurance();
        insurance.setMechineName(mechineName);
        insurance.setInsuranceCompanyName(insuranceCompanyName);
        insurance.setAmount(amount);
        insurance.setStartDate(startDate);
        insurance.setEndDate(endDate);
        insurance.setInsuranceType(insuranceType);
        insurance.setForwhom(forwhom);
        insurance.setMachine(machine);
        insurance.setIDBvalue(IDBvalue);

        if (insuranceImage != null && !insuranceImage.isEmpty()) {
            insurance.setImages(firebaseStorageService.uploadFile(insuranceImage));
        }

        if (rcImage != null && !rcImage.isEmpty()) {
            insurance.setRcimage(firebaseStorageService.uploadFile(rcImage));
        }

        if (driverLicenseImage != null && !driverLicenseImage.isEmpty()) {
            insurance.setDriverlicenceimage(firebaseStorageService.uploadFile(driverLicenseImage));
        }

        return vehicleInsuranceRepository.save(insurance);
    }




    public List<VehicleInsurance> getAll() {
        return vehicleInsuranceRepository.findAll();
    }

    public VehicleInsurance getById(Long id) {
        return vehicleInsuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found: " + id));
    }



    public void delete(Long id) {
        vehicleInsuranceRepository.deleteById(id);
    }

    public List<VehicleInsuranceResponse> getByMachineId(Long machineId) {

        List<VehicleInsurance> insurances =
                vehicleInsuranceRepository.findByMachine_IdOrderByEndDateDesc(machineId);

        return insurances.stream().map(insurance -> {

            VehicleInsuranceResponse response = new VehicleInsuranceResponse();
            response.setId(insurance.getId());
            response.setMechineName(insurance.getMechineName());
            response.setInsuranceCompanyName(insurance.getInsuranceCompanyName());
            response.setAmount(insurance.getAmount());
            response.setStartDate(insurance.getStartDate());
            response.setEndDate(insurance.getEndDate());
            response.setInsuranceType(insurance.getInsuranceType());
            response.setImages(insurance.getImages());
            response.setRcimage(insurance.getRcimage());
            response.setDriverlicenceimage(insurance.getDriverlicenceimage());
            response.setForwhom(insurance.getForwhom());
            response.setIDBvalue(insurance.getIDBvalue());

            return response;
        }).toList();
    }


    public VehicleInsuranceResponse getInsuranceResponseById(Long id) {

        VehicleInsurance insurance = vehicleInsuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));

        VehicleInsuranceResponse response = new VehicleInsuranceResponse();

        response.setId(insurance.getId());
        response.setMechineName(insurance.getMachine().getMachineName() );
        response.setInsuranceCompanyName(insurance.getInsuranceCompanyName());
        response.setAmount(insurance.getAmount());
        response.setStartDate(insurance.getStartDate());
        response.setEndDate(insurance.getEndDate());
        response.setInsuranceType(insurance.getInsuranceType());
        response.setImages(insurance.getImages());
        response.setRcimage(insurance.getRcimage());
        response.setDriverlicenceimage(insurance.getDriverlicenceimage());
        response.setForwhom(insurance.getForwhom());
        response.setIDBvalue(insurance.getIDBvalue());

        return response;
    }

    public VehicleInsuranceResponse updateUsingRequestParam(
            Long id,
            String insuranceCompanyName,
            Double amount,
            LocalDate startDate,
            LocalDate endDate,
            String insuranceType,
            String forwhom,
            MultipartFile image,
            MultipartFile rcimage,
            MultipartFile driverlicenceimage,
             String IDBvalue

    ) throws IOException {

        VehicleInsurance insurance = vehicleInsuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));

        insurance.setInsuranceCompanyName(insuranceCompanyName);
        insurance.setAmount(amount);
        insurance.setStartDate(startDate);
        insurance.setEndDate(endDate);
        insurance.setInsuranceType(insuranceType);
        insurance.setForwhom(forwhom);

        if (image != null && !image.isEmpty()) {
            insurance.setImages(firebaseStorageService.uploadFile(image));
        }
        if (rcimage != null && !rcimage.isEmpty()) {
            insurance.setRcimage(firebaseStorageService.uploadFile(rcimage));
        }
        if (driverlicenceimage != null && !driverlicenceimage.isEmpty()) {
            insurance.setDriverlicenceimage(firebaseStorageService.uploadFile(driverlicenceimage));
        }

        VehicleInsurance saved = vehicleInsuranceRepository.save(insurance);

        VehicleInsuranceResponse response = new VehicleInsuranceResponse();
        response.setId(saved.getId());
        response.setMechineName(saved.getMachine().getMachineName());
        response.setInsuranceCompanyName(saved.getInsuranceCompanyName());
        response.setAmount(saved.getAmount());
        response.setStartDate(saved.getStartDate());
        response.setEndDate(saved.getEndDate());
        response.setInsuranceType(saved.getInsuranceType());
        response.setImages(saved.getImages());
        response.setRcimage(saved.getRcimage());
        response.setDriverlicenceimage(saved.getDriverlicenceimage());
        response.setForwhom(saved.getForwhom());
        response.setIDBvalue(saved.getIDBvalue());

        return response;
    }

}

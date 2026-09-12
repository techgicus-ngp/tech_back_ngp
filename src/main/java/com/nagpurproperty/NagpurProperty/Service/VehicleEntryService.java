package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.VehicleEntryDto.VehicleEntryRequest;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
import com.nagpurproperty.NagpurProperty.Repository.AdminRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.PurchaseOrderRepository;
import com.nagpurproperty.NagpurProperty.Repository.VehicleEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleEntryService {

    @Autowired
    private VehicleEntryRepository vehicleEntryRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private AdminRepository adminRepository;

//    @Autowired
//    private firebaseStorageService firebaseStorageService;

    @Autowired
    private FirebaseStorageService firebaseStorageService;

//    @Autowired
//    private FileService fileService;

    public VehicleEntry createVehicleEntry(VehicleEntryRequest request, String email, MultipartFile file) throws IOException, IOException {
        Optional<Engineer> engineerOpt = engineerRepository.findByEmail(email);
        Optional<Admin> adminOpt = adminRepository.findByEmail(email);

        if (engineerOpt.isEmpty() && adminOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        PurchaseOrder purchaseOrder = purchaseOrderRepository
                .findByPoNumber(request.getPoNumber())
                .orElseThrow(() -> new RuntimeException("PurchaseOrder not found with poNumber: " + request.getPoNumber()));

        purchaseOrder.setOrderItemStatus(OrderItemStatus.DELIVERED);

        VehicleEntry entry = new VehicleEntry();
        entry.setDate(LocalDate.now());
        entry.setTime(LocalTime.now());
        entry.setVehicleNo(request.getVehicleNo());


        if (file != null && !file.isEmpty()) {
            String imageUrl = firebaseStorageService.uploadFile(file);
            entry.setImages(imageUrl);
        }

        entry.setPurchaseOrder(purchaseOrder);

        if (engineerOpt.isPresent()) {
            Engineer engineer = engineerOpt.get();
            entry.setEngineerId(engineer.getId());
            entry.setEngineerName(engineer.getName());
        } else {
            entry.setEngineerId(null);
            entry.setEngineerName("Admin");
        }

        return vehicleEntryRepository.save(entry);
    }

    public List<VehicleEntry> getAllVehicleEntries() {
        return vehicleEntryRepository.findAll();
    }

    public void deleteVehicleEntry(Long id) {
        VehicleEntry entry = vehicleEntryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("VehicleEntry not found with ID: " + id));

        // Optionally delete associated uploaded image
        if (entry.getImages() != null && !entry.getImages().isEmpty()) {
            firebaseStorageService.deleteFile(entry.getImages()); // Ensure this method exists in firebaseStorageService
        }

        vehicleEntryRepository.delete(entry);
    }

}

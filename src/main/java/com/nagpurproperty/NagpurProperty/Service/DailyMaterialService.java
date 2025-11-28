package com.nagpurproperty.NagpurProperty.Service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialRequestDTO;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterialitem;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.SuperEnginner;
import com.nagpurproperty.NagpurProperty.Mapper.DailyMaterialMapper;
import com.nagpurproperty.NagpurProperty.Repository.AdminRepository;
import com.nagpurproperty.NagpurProperty.Repository.DailyMaterialRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.SuperEnginnerRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DailyMaterialService {

    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private DailyMaterialMapper dailyMaterialMapper;

    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;
    private final DailyMaterialRepository dailyMaterialRepository;
    private final FileService fileService;
    private final TaskNotificationService taskNotificationService;

    public DailyMaterialService(DailyMaterialRepository dailyMaterialRepository, FileService fileService,TaskNotificationService taskNotificationService) {
        this.dailyMaterialRepository = dailyMaterialRepository;
        this.fileService = fileService;
        this.taskNotificationService=taskNotificationService;
    }

    public DailyMaterial addDailyMaterial(
            DailyMaterialRequestDTO dto,
            String currentUsername,
            boolean isAdmin,
            MultipartFile vehicalImg) throws FirebaseMessagingException, IOException {

        String engineerEmailToSave;

        if (isAdmin) {
            if (dto.getEngineerName() != null && !dto.getEngineerName().isBlank()) {
                engineerEmailToSave = dto.getEngineerName();
            } else {
                engineerEmailToSave = "unassigned@admin";
            }
        } else {
            Engineer engineer = engineerRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));

            engineerEmailToSave = engineer.getEmail();   // FIX: store email
        }

        DailyMaterial dl = new DailyMaterial();
        dl.setVehicleNo(dto.getVehicleNo());
        dl.setSiteName(dto.getSiteName());
        dl.setSupplierName(dto.getSupplierName());
        dl.setEngineerName(engineerEmailToSave);      // FIXED
        dl.setRemark(dto.getRemark());
        dl.setDate(LocalDate.now());
        dl.setTime(LocalTime.now());

        if (vehicalImg != null && !vehicalImg.isEmpty()) {
            String uploadedUrl = fileService.uploadFile(vehicalImg);
            dl.setVehicalImg(uploadedUrl);
        }

        dl.setMaterialItems(
                dto.getMaterialItems().stream().map(i -> {
                    DailyMaterialitem item = new DailyMaterialitem();
                    item.setDailyMaterialName(i.getDailyMaterialName());
                    item.setMaterialQty(i.getMaterialQty());
                    item.setUnit(i.getUnit());
                    item.setDailyMaterial(dl);
                    return item;
                }).collect(Collectors.toList())
        );

        // notify super engineers
        List<SuperEnginner> superEngineers = superEnginnerRepository.findAll();
        for (SuperEnginner s : superEngineers) {
            String message =
                    "Daily Material recorded.\n" +
                            "Site: " + dto.getSiteName() + "\n" +
                            "Engineer Email: " + engineerEmailToSave;

            taskNotificationService.sendNotificationToUser(
                    s.getId(),
                    "SuperEngineer",
                    "Material Delivery",
                    message,
                    LocalDateTime.now(),
                    null
            );
        }

        return dailyMaterialRepository.save(dl);
    }



    public Page<DailyMaterial> getAllMaterials(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        return dailyMaterialRepository.findAll(pageable);
    }



    public Page<DailyMaterialResponseDTO> getEngineerMaterials(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());

        Page<DailyMaterial> materials =
                dailyMaterialRepository.findByEngineerName(username, pageable);

        return materials.map(dailyMaterialMapper::toDto);
    }


    public void deleteDailyMaterial(Long id, String currentUsername) {
        DailyMaterial material = dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Material not found"));

        boolean isAdmin = adminRepository.findByEmail(currentUsername).isPresent();
        boolean isSuperEngineer = superEnginnerRepository.findByEmail(currentUsername).isPresent();

        if (!isAdmin && !isSuperEngineer) {
            throw new AccessDeniedException("You are not authorized to delete materials");
        }

        dailyMaterialRepository.delete(material);
    }


    public DailyMaterial updateDailyMaterial(Long id, DailyMaterialRequestDTO dto, String currentUsername, boolean isAdmin, MultipartFile vehicalImg) {

        DailyMaterial existing = dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Daily Material not found with ID: " + id));

        String engineerNameToSave;

        if (isAdmin) {
            if (dto.getEngineerName() != null && !dto.getEngineerName().isBlank()) {
                engineerNameToSave = dto.getEngineerName();
            } else {
                engineerNameToSave = existing.getEngineerName(); // keep existing if not provided
            }
        } else {
            Engineer engineer = (Engineer) engineerRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
            engineerNameToSave = engineer.getName();
        }

        existing.setVehicleNo(dto.getVehicleNo());
        existing.setSiteName(dto.getSiteName());
        existing.setSupplierName(dto.getSupplierName());
        existing.setEngineerName(engineerNameToSave);
        existing.setRemark(dto.getRemark());
        existing.setDate(LocalDate.now());
        existing.setTime(LocalTime.now());

        try {
            if (vehicalImg != null && !vehicalImg.isEmpty()) {
                String uploadedUrl = fileService.uploadFile(vehicalImg);
                existing.setVehicalImg(uploadedUrl);
            }
        } catch (Exception e) {
            throw new RuntimeException("Vehicle image upload failed: " + e.getMessage());
        }

        // Remove old items and add updated ones
        existing.getMaterialItems().clear();
        List<DailyMaterialitem> updatedItems = dto.getMaterialItems().stream().map(i -> {
            DailyMaterialitem item = new DailyMaterialitem();
            item.setDailyMaterialName(i.getDailyMaterialName());
            item.setMaterialQty(i.getMaterialQty());
            item.setUnit(i.getUnit());
            item.setDailyMaterial(existing);
            return item;
        }).collect(Collectors.toList());
        existing.getMaterialItems().addAll(updatedItems);

        return dailyMaterialRepository.save(existing);
    }


    public DailyMaterial getDailyMaterialById(Long id) {
        return dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Daily Material not found with ID: " + id));
    }


}
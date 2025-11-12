package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialRequestDTO;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterialitem;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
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

import java.time.LocalDate;
import java.time.LocalTime;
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

    public DailyMaterialService(DailyMaterialRepository dailyMaterialRepository, FileService fileService) {
        this.dailyMaterialRepository = dailyMaterialRepository;
        this.fileService = fileService;
    }

    public DailyMaterial addDailyMaterial(DailyMaterialRequestDTO dto, String currentUsername, boolean isAdmin, MultipartFile vehicalImg) {

        String engineerNameToSave;

        if (isAdmin) {
            // Admin user — can assign manually or leave blank
            if (dto.getEngineerName() != null && !dto.getEngineerName().isBlank()) {
                engineerNameToSave = dto.getEngineerName();
            } else {
                engineerNameToSave = "Unassigned (Added by Admin)";
            }
        } else {
            // Engineer logged in — fetch name from database
            Engineer engineer = (Engineer) engineerRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
            engineerNameToSave = engineer.getName();
        }

        DailyMaterial dl = new DailyMaterial();
        dl.setVehicleNo(dto.getVehicleNo());
        dl.setSiteName(dto.getSiteName());
        dl.setSupplierName(dto.getSupplierName());
        dl.setEngineerName(engineerNameToSave);
        dl.setRemark(dto.getRemark());
        dl.setDate(LocalDate.now());
        dl.setTime(LocalTime.now());

        try {
            if (vehicalImg != null && !vehicalImg.isEmpty()) {
                String uploadedUrl = fileService.uploadFile(vehicalImg);
                dl.setVehicalImg(uploadedUrl);
            }
        } catch (Exception e) {
            throw new RuntimeException("Vehicle image upload failed: " + e.getMessage());
        }

        dl.setMaterialItems(dto.getMaterialItems().stream().map(i -> {
            DailyMaterialitem item = new DailyMaterialitem();
            item.setDailyMaterialName(i.getDailyMaterialName());
            item.setMaterialQty(i.getMaterialQty());
            item.setUnit(i.getUnit());
            item.setDailyMaterial(dl);
            return item;
        }).collect(Collectors.toList()));

        return dailyMaterialRepository.save(dl);
    }




    public Page<DailyMaterial> getAllMaterials(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        return dailyMaterialRepository.findAll(pageable);
    }



    public Page<DailyMaterialResponseDTO> dailyMaterialService(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        Page<DailyMaterial> materials = dailyMaterialRepository.findByEngineerName(username, pageable);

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


}
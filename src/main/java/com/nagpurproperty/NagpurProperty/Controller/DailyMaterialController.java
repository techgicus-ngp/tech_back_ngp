package com.nagpurproperty.NagpurProperty.Controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialRequestDTO;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.DailyMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.UpdateDailyMaterialPriceDTO;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterialitem;
import com.nagpurproperty.NagpurProperty.Repository.DailyMaterialItemRepository;
import com.nagpurproperty.NagpurProperty.Service.DailyMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/DailyMaterial")
public class DailyMaterialController {

    @Autowired
    private DailyMaterialService dailyMaterialService;

    @Autowired
    private DailyMaterialItemRepository dailyMaterialItemRepository;


    @PostMapping(value = "/add", consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasAnyRole('Admin','SuperEngineer', 'Engineer')")
    public ResponseEntity<?> addDailyMaterial(
            @RequestPart(value = "data", required = false) DailyMaterialRequestDTO dto,
            @RequestPart(value = "vehicalImg", required = false) MultipartFile vehicalImg,
            @AuthenticationPrincipal UserDetails userDetails) throws FirebaseMessagingException, IOException {

        boolean isAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_Admin"));

        DailyMaterial saved = dailyMaterialService. addDailyMaterial(dto, userDetails.getUsername(), isAdmin, vehicalImg);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/my-materials")
    @PreAuthorize("hasAnyRole('Admin', 'SuperEngineer')")
    public ResponseEntity<?> getAllMaterials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<DailyMaterial> materials = dailyMaterialService.getAllMaterials(page, size);
        return ResponseEntity.ok(materials);
    }


    @GetMapping("/my-materials-forEngineer")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','SuperEngineer')")
    public ResponseEntity<?> getMyMaterials(
        @AuthenticationPrincipal UserDetails userDetails,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

    Page<DailyMaterialResponseDTO> materials =
            dailyMaterialService.getEngineerMaterials(userDetails.getUsername(), page, size);

    Map<String, Object> response = new HashMap<>();
    response.put("content", materials.getContent());
    response.put("currentPage", materials.getNumber());
    response.put("totalItems", materials.getTotalElements());
    response.put("totalPages", materials.getTotalPages());

    return ResponseEntity.ok(response);
}



    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'SuperEngineer')")
    public ResponseEntity<?> deleteDailyMaterial(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        dailyMaterialService.deleteDailyMaterial(id, userDetails.getUsername());
        return ResponseEntity.ok(Map.of("message", "Material deleted successfully"));
    }

    @PutMapping(value = "/update/{id}", consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','SuperEngineer')")
    public ResponseEntity<?> updateDailyMaterial(
            @PathVariable Long id,
            @RequestPart(value = "data", required = false) DailyMaterialRequestDTO dto,
            @RequestPart(value = "vehicalImg", required = false) MultipartFile vehicalImg,
            @AuthenticationPrincipal UserDetails userDetails) {

        boolean isAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_Admin"));

        DailyMaterial updated = dailyMaterialService.updateDailyMaterial(id, dto, userDetails.getUsername(), isAdmin, vehicalImg);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{id}/price")
    public ResponseEntity<?> updatePrice(@PathVariable("id") Long dailyMaterialItemId,
                                         @RequestBody UpdateDailyMaterialPriceDTO dto) {

        DailyMaterialitem item = dailyMaterialItemRepository.findById(dailyMaterialItemId)
                .orElseThrow(() -> new RuntimeException("DailyMaterialitem not found with id: " + dailyMaterialItemId));

        item.setPrice(dto.getPrice());
        dailyMaterialItemRepository.save(item);

        return ResponseEntity.ok(item);
    }


    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','SuperEngineer')")
    public ResponseEntity<?> getDailyMaterialById(@PathVariable Long id) {
        DailyMaterial dailyMaterial = dailyMaterialService.getDailyMaterialById(id);
        return ResponseEntity.ok(dailyMaterial);
    }


}
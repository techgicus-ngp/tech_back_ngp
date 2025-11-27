package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.AddMaterial;
import com.nagpurproperty.NagpurProperty.Service.AddMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddMaterialController {

    @Autowired
    private AddMaterialService materialService;

    @PostMapping("/materials")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<AddMaterial> createMaterial(@RequestBody AddMaterial material) {
        return ResponseEntity.ok(materialService.saveMaterial(material));
    }

    @GetMapping("/materials")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<AddMaterial>> getMaterials() {
        return ResponseEntity.ok(materialService.getAllMaterials());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<AddMaterial> updateMaterial(@PathVariable Long id, @RequestBody AddMaterial updatedMaterial) {
        AddMaterial material = materialService.getMaterialById(id);
        material.setMaterialName(updatedMaterial.getMaterialName());
        return ResponseEntity.ok(materialService.saveMaterial(material));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<String> deleteMaterial(@PathVariable Long id) {
        materialService.deleteMaterial(id);
        return ResponseEntity.ok("Material deleted successfully with ID: " + id);
    }


}
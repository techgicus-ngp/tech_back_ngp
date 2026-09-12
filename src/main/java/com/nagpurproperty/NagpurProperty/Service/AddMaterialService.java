package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.Entity.AddMaterial;
import com.nagpurproperty.NagpurProperty.Repository.AddMaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddMaterialService { 

    @Autowired
    private AddMaterialRepository addMaterialRepository;

    public List<AddMaterial> getAllMaterials() {
        return addMaterialRepository.findAll();
    }

    public AddMaterial saveMaterial(AddMaterial material) {
        return addMaterialRepository.save(material);
    }

    public AddMaterial getMaterialById(Long id) {
        return addMaterialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found with ID: " + id));
    }

    public void deleteMaterial(Long id) {
        if (!addMaterialRepository.existsById(id)) {
            throw new RuntimeException("Material not found with ID: " + id);
        }
        addMaterialRepository.deleteById(id);
    }
}

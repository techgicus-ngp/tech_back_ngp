package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.MachineDto.EMIDto.MachineEmiRequestDTO;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.EMIDto.MachineEmiResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.MachineEmi;
import com.nagpurproperty.NagpurProperty.Service.MachineEmiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emi")
public class MachineEmiController {

    @Autowired
    private MachineEmiService machineEmiService;

    @PostMapping("/addEmi/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin', 'Engineer','SuperEngineer','Head')")
    public ResponseEntity<MachineEmi> addMachineEmi(@RequestBody MachineEmiRequestDTO machineEmiRequestDTO, @PathVariable Long id){
      MachineEmi machineEmi=machineEmiService.addMachineEmi(machineEmiRequestDTO,id);
      return ResponseEntity.ok().body(machineEmi);

    }


    // GET ALL EMI
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Head')")
    public ResponseEntity<List<MachineEmiResponseDTO>> getAllEmi() {
        return ResponseEntity.ok(machineEmiService.getAllEmi());
    }

    // GET EMI BY ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Head')")
    public ResponseEntity<MachineEmiResponseDTO> getEmiById(@PathVariable Long id) {
        return ResponseEntity.ok(machineEmiService.getEmiById(id));
    }

    // UPDATE EMI
    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Head')")
    public ResponseEntity<MachineEmiResponseDTO> updateEmi(
            @PathVariable Long id,
            @RequestBody MachineEmiRequestDTO dto) {

        return ResponseEntity.ok(machineEmiService.updateEmi(id, dto));
    }

    // DELETE EMI
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Head')")
    public ResponseEntity<String> deleteEmi(@PathVariable Long id) {
        machineEmiService.deleteEmi(id);
        return ResponseEntity.ok("EMI Deleted Successfully");
    }
    @GetMapping("/machine/{machineId}")
    public ResponseEntity<List<MachineEmiResponseDTO>> getEmiByMachineId(
            @PathVariable Long machineId) {

        List<MachineEmiResponseDTO> response = machineEmiService.getEmiByMachineId(machineId);

        return ResponseEntity.ok(response);
    }


}

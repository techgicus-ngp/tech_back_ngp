package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.AddMachineDto;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MachineDTO;
import com.nagpurproperty.NagpurProperty.Service.AddMachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
public class MachineController {


    @Autowired
    private AddMachineService service;

    @PostMapping
    public ResponseEntity<AddMachineDto> create(@RequestBody AddMachineDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<AddMachineDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<AddMachineDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<AddMachineDto> update(@PathVariable Long id, @RequestBody AddMachineDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/singleMechine")
    @PreAuthorize("hasRole('Admin')")
    public List<MachineDTO> getAllMachinesBasic() {
        return service.getAllMachines();
    }


}

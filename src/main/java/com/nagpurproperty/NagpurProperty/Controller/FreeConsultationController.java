package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.Entity.FreeConsultation;
import com.nagpurproperty.NagpurProperty.Service.FreeConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/free-consultation")
public class FreeConsultationController {

    @Autowired
    private FreeConsultationService service;

    @PostMapping
    public ResponseEntity<FreeConsultation> create(
            @RequestBody FreeConsultation consultation
    ) {
        return ResponseEntity.ok(service.create(consultation));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<FreeConsultation>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<FreeConsultation> getById(@PathVariable Long id) {

        FreeConsultation consultation = service.getById(id)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        return ResponseEntity.ok(consultation);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<FreeConsultation> update(
            @PathVariable Long id,
            @RequestBody FreeConsultation consultation
    ) {
        return ResponseEntity.ok(service.update(id, consultation));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok("Deleted Successfully");
    }
}
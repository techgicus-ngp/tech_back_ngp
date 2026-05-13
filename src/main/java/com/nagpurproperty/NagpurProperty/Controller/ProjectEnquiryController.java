package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.Entity.ProjectEnquiry;
import com.nagpurproperty.NagpurProperty.Service.ProjectEnquiryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plot-enquiries")
public class ProjectEnquiryController {
    @Autowired
   private ProjectEnquiryService service;

    @PostMapping("/create")
    public ResponseEntity<ProjectEnquiry> create(@RequestBody ProjectEnquiry enquiry) {
        return ResponseEntity.ok(service.create(enquiry));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<ProjectEnquiry>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<ProjectEnquiry> getById(@PathVariable Long id) {

        ProjectEnquiry enquiry = service.getById(id)
                .orElseThrow(() -> new RuntimeException("Enquiry not found"));

        return ResponseEntity.ok(enquiry);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProjectEnquiry> update(
            @PathVariable Long id,
            @RequestBody ProjectEnquiry enquiry
    ) {
        return ResponseEntity.ok(service.update(id, enquiry));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok("Deleted Successfully");
    }
}

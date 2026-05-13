package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.Entity.ProjectEnquiry;
import com.nagpurproperty.NagpurProperty.Repository.ProjectEnquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectEnquiryService {

    @Autowired
    private ProjectEnquiryRepository repository;

    public ProjectEnquiry create(ProjectEnquiry enquiry) {
        return repository.save(enquiry);
    }

    public List<ProjectEnquiry> getAll() {
        return repository.findAll();
    }

    public Optional<ProjectEnquiry> getById(Long id) {
        return repository.findById(id);
    }

    public ProjectEnquiry update(Long id, ProjectEnquiry updatedEnquiry) {

        ProjectEnquiry enquiry = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enquiry not found"));

        enquiry.setProjectName(updatedEnquiry.getProjectName());
        enquiry.setPlotNumber(updatedEnquiry.getPlotNumber());
        enquiry.setPlotType(updatedEnquiry.getPlotType());
        enquiry.setPrice(updatedEnquiry.getPrice());
        enquiry.setPlotSize(updatedEnquiry.getPlotSize());
        enquiry.setAreaSqft(updatedEnquiry.getAreaSqft());
        enquiry.setFacing(updatedEnquiry.getFacing());
        enquiry.setName(updatedEnquiry.getName());
        enquiry.setContactNo(updatedEnquiry.getContactNo());
        enquiry.setEmail(updatedEnquiry.getEmail());
        enquiry.setInterestedLayout(updatedEnquiry.getInterestedLayout());
        enquiry.setAvailability(updatedEnquiry.getAvailability());
        enquiry.setPreferredContactTime(updatedEnquiry.getPreferredContactTime());

        return repository.save(enquiry);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

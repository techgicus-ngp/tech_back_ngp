package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorDto;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorResponse;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.Vendor;
import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
import com.nagpurproperty.NagpurProperty.Repository.VendorPaymentRepository;
import com.nagpurproperty.NagpurProperty.Repository.VendorRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VendorService {
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private VendorPaymentRepository vendorPaymentRepository;
    public Vendor createVendor(VendorDto vendorDto) {
        Vendor vendor = new Vendor();
        vendor.setVendorName(vendorDto.getVendorName());
        vendor.setPhoneNo(vendorDto.getPhoneNo());

//        if (vendorDto.getProjectId() != null) {
//            Project project = projectRepository.findById(vendorDto.getProjectId())
//                    .orElseThrow(() -> new EntityNotFoundException("Project not found"));
//            vendor.setProject(project);
//        } else {
//            vendor.setProject(null); // or skip setting
//        }

        return vendorRepository.save(vendor);
    }


    public List<VendorResponse> getAllVendor() {
        List<Vendor> vendorList=vendorRepository.findAll();
        return vendorList.stream()
                .map(vendor -> {
                    VendorResponse vendorResponse = new VendorResponse();
                    vendorResponse.setId(vendor.getId());
                    vendorResponse.setVendorName(vendor.getVendorName());
                    vendorResponse.setPhoneNo(vendor.getPhoneNo());

//                    Project project = vendor.getProject();
//                    if (project != null) {
//                        vendorResponse.setProjectId(project.getId());
//                        vendorResponse.setProjectName(project.getName());
//                        vendorResponse.setProjectLocation(project.getLocation());
//                    }

                    return vendorResponse;
                })
                .collect(Collectors.toList());

    }

//    public List<VendorResponse> getAllVendorBtProjectId(Long projectId) {
//        List<Vendor> vendorList = vendorRepository.findByProjectId(projectId);
//
//        return vendorList.stream()
//                .map(vendor -> {
//                    VendorResponse response = new VendorResponse();
//                    response.setId(vendor.getId());
//                    response.setVendorName(vendor.getVendorName());
//                    response.setPhoneNo(vendor.getPhoneNo());
//
//                  //  Project project = vendor.getProject();
////if (project != null) {
////                        response.setProjectId(project.getId());
////                        response.setProjectName(project.getName());
////                        response.setProjectLocation(project.getLocation());
//                    }
//
//                    return response;
//                })
//                .collect(Collectors.toList());
//    }


    public Vendor updateVendor(Long id, VendorDto vendorDto) {
        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found with ID: " + id));

        vendor.setVendorName(vendorDto.getVendorName());
        vendor.setPhoneNo(vendorDto.getPhoneNo());

        if (vendorDto.getProjectId() != null) {
            Project project = projectRepository.findById(vendorDto.getProjectId())
                    .orElseThrow(() -> new EntityNotFoundException("Project not found"));
          //  vendor.setProject(project);
        } else {
         //   vendor.setProject(null);
        }

        return vendorRepository.save(vendor);
    }

    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));
    }

    @Transactional
    public void deleteVendorById(Long vendorId) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found with id: " + vendorId));

        // Manually delete dependent VendorPayments first
        vendorPaymentRepository.deleteAllByVendorId(vendorId);

        // Now safe to delete vendor
        vendorRepository.delete(vendor);
    }

}

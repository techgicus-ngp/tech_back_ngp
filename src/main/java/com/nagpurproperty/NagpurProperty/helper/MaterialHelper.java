//package com.nagpurproperty.NagpurProperty.helper;
//
//import com.nagpurproperty.NagpurProperty.DTO.MaterialDto.MaterialResponse;
//import com.nagpurproperty.NagpurProperty.DTO.MaterialDto.SimpleEngineerDto;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorResponse;
//import com.nagpurproperty.NagpurProperty.Entity.Material;
//import org.springframework.stereotype.Component;
//
//@Component
//public class MaterialHelper {
//
//    public MaterialResponse convertToResponse(Material material) {
//        MaterialResponse dto = new MaterialResponse();
//        dto.setId(material.getId());
//        dto.setSiteName(material.getSiteName());
//        dto.setSupplierName(material.getSupplierName());
//      //  dto.setEnginnerName(material.getEnginnerName());
//        dto.setMaterialName(material.getMaterialName());
//        dto.setUnit(material.getUnit());
//        dto.setQty(material.getQty());
//        dto.setBillNo(material.getBillNo());
//        dto.setVehicalNo(material.getVehicalNo());
//        dto.setDate(material.getDate());
//        dto.setTime(material.getTime());
//        dto.setImages(material.getImages());
//        dto.setRemark(material.getRemark());
//
//        if (material.getVendor() != null) {
//            VendorResponse vendorDto = new VendorResponse();
//
//            // Always set vendor fields
//            vendorDto.setId(material.getVendor().getId());
//            vendorDto.setPhoneNo(material.getVendor().getPhoneNo());
//            vendorDto.setVendorName(material.getVendor().getVendorName());
//
//            // Now set project fields if present
//            if (material.getProject() != null) {
//                vendorDto.setProjectId(material.getProject().getId());
//                vendorDto.setProjectName(material.getProject().getName());
//                vendorDto.setProjectLocation(material.getProject().getLocation());
//            }
//
//            dto.setVendor(vendorDto);
//        }
//
//
//        if (material.getAddedByEngineer() != null) {
//            SimpleEngineerDto engineerDto = new SimpleEngineerDto();
//            engineerDto.setId(material.getAddedByEngineer().getId());
//            engineerDto.setName(material.getAddedByEngineer().getName());
//            engineerDto.setEmail(material.getAddedByEngineer().getEmail());
//            dto.setAddedByEngineer(engineerDto);
//        }
//
//        return dto;
//    }
//
//}

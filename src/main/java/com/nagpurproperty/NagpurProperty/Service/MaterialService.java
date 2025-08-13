//package com.nagpurproperty.NagpurProperty.Service;
//
//
//import com.nagpurproperty.NagpurProperty.DTO.MaterialDto.*;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorDto;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentRequest;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentResponsed;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorResponse;
//import com.nagpurproperty.NagpurProperty.Entity.*;
//import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
//import com.nagpurproperty.NagpurProperty.Repository.*;
//import com.nagpurproperty.NagpurProperty.helper.MaterialHelper;
//import com.nagpurproperty.NagpurProperty.helper.VendorpaymentHelper;
//import jakarta.persistence.EntityNotFoundException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//@Service
//public class MaterialService {
//
//    @Autowired
//    private MaterialRepository materialRepository;
//
//    @Autowired
//    private VendorRepository vendorRepository;
//
//    @Autowired
//    private ProjectRepository projectRepository;
//    @Autowired
//    private EngineerRepository engineerRepository;
//    @Autowired
//    private AdminRepository adminRepository;
//
//    @Autowired
//    private FileService fileService;
//
//    @Autowired
//    private AddStockMaterialRepository addStockMaterialRepository;
//
//    @Autowired
//    private MaterialHelper materialHelper;
//
//    @Autowired
//    private VendorPaymentRepository vendorPaymentRepository;
//
//    @Autowired
//    private VendorpaymentHelper vendorpaymentHelper;
//
//    public Material addMaterial(MaterialRequest dto, Long projectId, Long vendorId, String email, MultipartFile file) throws IOException {
//        Optional<Engineer> engineer = engineerRepository.findByEmail(email);
//        Optional<Admin> admin = adminRepository.findByEmail(email);
//
//        if (engineer.isEmpty() && admin.isEmpty()) {
//            throw new RuntimeException("User not found");
//        }
//
//        Project project = projectRepository.findById(projectId)
//                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
//
//        Vendor vendor = vendorRepository.findById(vendorId)
//                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
//
//
//
//        Material material = new Material();
//
//        material.setSiteName(dto.getSiteName());
//        material.setSupplierName(dto.getSupplierName());
//    //    material.setEnginnerName(dto.getEnginnerName());
//        material.setMaterialName(dto.getMaterialName());
//        material.setUnit(dto.getUnit());
//        material.setQty(dto.getQty());
//        material.setBillNo(dto.getBillNo());
//        material.setVehicalNo(dto.getVehicalNo());
//        material.setRemark(dto.getRemark());
//        material.setDate(dto.getDate());
//        material.setTime(dto.getTime());
//        material.setVendor(vendor);
//        material.setProject(project);
//
//        // ✅ Handle file upload
//        if (file != null && !file.isEmpty()) {
//            String imageUrl = fileService.uploadFile(file);
//            material.setImages(imageUrl);
//        }
//
//        engineer.ifPresent(material::setAddedByEngineer);
//
//        return materialRepository.save(material);
//    }
//
//    public List<MaterialResponse> getAllMaterials() {
//        List<Material> materials = materialRepository.findAll();
//        return materials.stream()
//                .map(materialHelper::convertToResponse)
//                .collect(Collectors.toList());
//    }
//    public MaterialResponse  getMaterialById(Long id) {
//        Material material = materialRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Material not found with ID: " + id));
//        return materialHelper.convertToResponse(material);
//    }
//
//    public AddStockMaterial addStockMaterial(Long materialId, AddStockMaterialRequest dto, MultipartFile file) throws IOException {
//        Material material = materialRepository.findById(materialId)
//                .orElseThrow(() -> new ResourceNotFoundException("Material not found"));
//
//        AddStockMaterial stock = new AddStockMaterial();
//        stock.setUnit(dto.getUnit());
//        stock.setQty(dto.getQty());
//        stock.setBillNo(dto.getBillNo());
//        stock.setVehicalNo(dto.getVehicalNo());
//        stock.setDate(dto.getDate());
//        stock.setTime(dto.getTime());
//        stock.setRemark(dto.getRemark());
//        stock.setMaterial(material);
//
//        if (file != null && !file.isEmpty()) {
//            String imageUrl = fileService.uploadFile(file);
//            stock.setImage(imageUrl);
//        }
//
//        return addStockMaterialRepository.save(stock);
//    }
//
//    public List<AddStockMaterialResponse> getAllStockHistory(Long id) {
//        Material material=materialRepository.findById(id)
//                .orElseThrow(()-> new RuntimeException("Meterial Id is not found"+id));
//        return material.getStockAdditions().stream()
//                .map(stockAddition ->{
//                   AddStockMaterialResponse addStockMaterialResponse=new AddStockMaterialResponse();
//                   addStockMaterialResponse.setId(stockAddition.getId());
//                   addStockMaterialResponse.setUnit(stockAddition.getUnit());
//                   addStockMaterialResponse.setQty(stockAddition.getQty());
//                   addStockMaterialResponse.setBillNo(stockAddition.getBillNo());
//                   addStockMaterialResponse.setVehicalNo(stockAddition.getVehicalNo());
//                   addStockMaterialResponse.setDate(stockAddition.getDate());
//                   addStockMaterialResponse.setTime(stockAddition.getTime());
//                   addStockMaterialResponse.setRemark(stockAddition.getRemark());
//                   addStockMaterialResponse.setImage(stockAddition.getImage());
//                   return addStockMaterialResponse;
//                }).collect(Collectors.toList());
//    }
////public StockHistoryResponse getAllStockHistory(Long id) {
////    Material material = materialRepository.findById(id)
////            .orElseThrow(() -> new RuntimeException("Material Id is not found " + id));
////
////    List<AddStockMaterialResponse> stocks = material.getStockAdditions().stream()
////            .map(stockAddition -> {
////                AddStockMaterialResponse res = new AddStockMaterialResponse();
////                res.setId(stockAddition.getId());
////                res.setUnit(stockAddition.getUnit());
////                res.setQty(stockAddition.getQty());
////                res.setBillNo(stockAddition.getBillNo());
////                res.setVehicalNo(stockAddition.getVehicalNo());
////                res.setDate(stockAddition.getDate());
////                res.setTime(stockAddition.getTime());
////                res.setRemark(stockAddition.getRemark());
////                res.setImage(stockAddition.getImage());
////                return res;
////            })
////            .collect(Collectors.toList());
////
////    int totalQty = stocks.stream()
////            .mapToInt(AddStockMaterialResponse::getQty)
////            .sum();
////
////    StockHistoryResponse response = new StockHistoryResponse();
////    response.setTotalQty(totalQty);
////    response.setStocks(stocks);
////
////    return response;
////}
//
//    public UseStockResponse useStock(Long id, UseStockRequest request) {
//        Material material = materialRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Material id is not found"));
//
//        // Optionally check quantity
//        // if (material.getTotalQuantity() < request.getQty()) {
//        //     throw new RuntimeException("Not enough stock available!");
//        // }
//
//        StockUsage useStock = new StockUsage();
//        useStock.setUnit(request.getUnit());
//        useStock.setQty(request.getQty());
//        useStock.setRemark(request.getRemark());
//        useStock.setMaterial(material);
//
//        material.getStockUsages().add(useStock);
//
//        // Optionally deduct quantity
//        // material.setTotalQuantity(material.getTotalQuantity() - request.getQty());
//
//        // Save material (cascades new StockUsage)
//        Material savedMaterial = materialRepository.save(material);
//
//        // Convert to response DTO
//        UseStockResponse response = new UseStockResponse();
//        response.setMaterialId(savedMaterial.getId());
//        response.setMaterialName(savedMaterial.getMaterialName());
////        response.setTotalQuantity(savedMaterial.get);
//
//        List<UseStockRequest> usageDtos = savedMaterial.getStockUsages().stream()
//                .map(usage -> {
//                    UseStockRequest dto = new UseStockRequest();
//                    dto.setId(usage.getId());
//                    dto.setUnit(usage.getUnit());
//                    dto.setQty(usage.getQty());
//                    dto.setRemark(usage.getRemark());
//                    return dto;
//                })
//                .toList();
//
//        response.setStockUsages(usageDtos);
//
//        return response;
//    }
//
//    public Material updateMaterial(MaterialRequest dto,
//                                   Long projectId,
//                                   Long vendorId,
//                                   Long materialId,
//                                   String email,
//                                   MultipartFile file) throws IOException {
//
//        Material material = materialRepository.findById(materialId)
//                .orElseThrow(() -> new EntityNotFoundException("Material not found"));
//
//        // Update basic fields
//        material.setSiteName(dto.getSiteName());
//        material.setSupplierName(dto.getSupplierName());
//  //      material.setEnginnerName(dto.getEnginnerName());
//        material.setMaterialName(dto.getMaterialName());
//        material.setUnit(dto.getUnit());
//        material.setQty(dto.getQty());
//        material.setBillNo(dto.getBillNo());
//        material.setVehicalNo(dto.getVehicalNo());
//        material.setDate(dto.getDate());
//        material.setTime(dto.getTime());
//        material.setRemark(dto.getRemark());
//
//        // Handle optional file upload
//        if (file != null && !file.isEmpty()) {
//            String fileName = fileService.uploadFile(file);
//            material.setImages(fileName);
//        }
//
//        // Update vendor
//        Vendor vendor = vendorRepository.findById(vendorId)
//                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));
//        material.setVendor(vendor);
//
//        // Update project
//        Project project = projectRepository.findById(projectId)
//                .orElseThrow(() -> new EntityNotFoundException("Project not found"));
//        material.setProject(project);
//
//        // Optionally update who modified it
////        Engineer engineer = engineerRepository.findByEmail(email)
////                .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
//        Optional<Engineer> engineer = engineerRepository.findByEmail(email);
//        Optional<Admin> admin = adminRepository.findByEmail(email);
//
//        if (engineer.isEmpty() && admin.isEmpty()) {
//            throw new RuntimeException("User not found");
//        }
//
//     //   material.setAddedByEngineer(engineer);
//        engineer.ifPresent(material::setAddedByEngineer);
//        return materialRepository.save(material);
//    }
//
//    public List<MaterialResponse> getMaterialsByVendorId(Long vendorId) {
//        return materialRepository.findByVendorId(vendorId)
//                .stream()
//                .map(materialHelper::convertToResponse)
//                .collect(Collectors.toList());
//    }
//
//    public void deleteMaterial(Long id) {
//        Material material = materialRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Material not found with id: " + id));
//        materialRepository.delete(material);
//    }
//
//
////    public VendorPayment AddVendorPayment(VendorPaymentRequest vendorPaymentRequest) {
////        Project project=projectRepository.findById(vendorPaymentRequest.getProjectId())
////                .orElseThrow(()-> new RuntimeException("Project Id not Found"));
////
////        Vendor vendor= vendorRepository.findById(vendorPaymentRequest.getVendorId())
////                .orElseThrow(()->new RuntimeException(" vendor ID not Found"));
////
////        VendorPayment vendorPayment = new VendorPayment();
////        vendorPayment.setAmount(vendorPaymentRequest.getAmount());
////        vendorPayment.setPaymentMode(vendorPaymentRequest.getPaymentMode());
////        vendorPayment.setPaymentDate(vendorPaymentRequest.getPaymentDate());
////        vendorPayment.setRemark(vendorPaymentRequest.getRemark());
////        vendorPayment.setProject(project);
////        vendorPayment.setVendor(vendor);
////
////        return vendorPaymentRepository.save(vendorPayment);
////    }
//
//    public VendorPaymentResponsed AddVendorPayment(VendorPaymentRequest vendorPaymentRequest) {
//        Project project = projectRepository.findById(vendorPaymentRequest.getProjectId())
//                .orElseThrow(() -> new RuntimeException("Project Id not Found"));
//
//        Vendor vendor = vendorRepository.findById(vendorPaymentRequest.getVendorId())
//                .orElseThrow(() -> new RuntimeException("Vendor ID not Found"));
//
//        VendorPayment vendorPayment = new VendorPayment();
//        vendorPayment.setAmount(vendorPaymentRequest.getAmount());
//        vendorPayment.setPaymentMode(vendorPaymentRequest.getPaymentMode());
//        vendorPayment.setPaymentDate(vendorPaymentRequest.getPaymentDate());
//        vendorPayment.setRemark(vendorPaymentRequest.getRemark());
//        vendorPayment.setProject(project);
//        vendorPayment.setVendor(vendor);
//
//        VendorPayment saved = vendorPaymentRepository.save(vendorPayment);
//        return vendorpaymentHelper.mapToResponse(saved);
//    }
//
//
//    public VendorPaymentResponsed getVendorPaymentById(Long id) {
//        VendorPayment payment = vendorPaymentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("VendorPayment not found with id: " + id));
//        return vendorpaymentHelper.mapToResponse(payment);
//    }
//    public List<VendorPaymentResponsed> getAllVendorPayments() {
//        List<VendorPayment> payments = vendorPaymentRepository.findAll();
//        return payments.stream()
//                .map(vendorpaymentHelper::mapToResponse)
//                .collect(Collectors.toList());
//    }
//
//    public VendorPaymentResponsed updateVendorPayment(Long id, VendorPaymentRequest request) {
//        VendorPayment payment = vendorPaymentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("VendorPayment not found with id: " + id));
//
//        Project project = projectRepository.findById(request.getProjectId())
//                .orElseThrow(() -> new RuntimeException("Project Id not Found"));
//        Vendor vendor = vendorRepository.findById(request.getVendorId())
//                .orElseThrow(() -> new RuntimeException("Vendor ID not Found"));
//
//        payment.setAmount(request.getAmount());
//        payment.setPaymentMode(request.getPaymentMode());
//        payment.setPaymentDate(request.getPaymentDate());
//        payment.setRemark(request.getRemark());
//        payment.setProject(project);
//        payment.setVendor(vendor);
//
//        VendorPayment updated = vendorPaymentRepository.save(payment);
//        return vendorpaymentHelper.mapToResponse(updated);
//    }
//
//
//    public void deleteVendorPayment(Long id) {
//        VendorPayment payment = vendorPaymentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("VendorPayment not found with id: " + id));
//        vendorPaymentRepository.delete(payment);
//    }
//
//    public List<VendorPaymentResponsed> getVendorPaymentsByVendorId(Long vendorId) {
//        List<VendorPayment> payments = vendorPaymentRepository.findByVendorId(vendorId);
//
//        return payments.stream()
//                .map(vendorpaymentHelper::mapToResponse)
//                .collect(Collectors.toList());
//    }
//
//}

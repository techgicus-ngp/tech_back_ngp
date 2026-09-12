//package com.nagpurproperty.NagpurProperty.Controller;
//
//import com.nagpurproperty.NagpurProperty.DTO.MaterialDto.*;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentRequest;
//import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentResponsed;
//import com.nagpurproperty.NagpurProperty.Entity.AddStockMaterial;
//import com.nagpurproperty.NagpurProperty.Entity.Material;
//import com.nagpurproperty.NagpurProperty.Entity.VendorPayment;
//import com.nagpurproperty.NagpurProperty.Security.JwtAuthenticationFilter;
//import com.nagpurproperty.NagpurProperty.Service.MaterialService;
//import com.nagpurproperty.NagpurProperty.helper.MaterialHelper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//public class MaterialController {
//
//    @Autowired
//    private MaterialService materialService;
//    @Autowired
//    private MaterialHelper materialHelper;
//
////    @PostMapping(value = "/projects/{projectId}/{vendorId}/add-material", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
////    public ResponseEntity<MaterialResponse> addMaterial(
////            @PathVariable Long projectId,
////            @PathVariable Long vendorId,
////            @RequestPart("data") MaterialRequest dto,
////            @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {
////
////        String email = JwtAuthenticationFilter.CURRENT_USER;
////        Material saved = materialService.addMaterial(dto, projectId, vendorId, email, file);
////        MaterialResponse response = materialHelper.convertToResponse(saved);
////        return ResponseEntity.status(HttpStatus.CREATED).body(response);
////    }
//
//    @PostMapping("/projects/{projectId}/{vendorId}/add-material")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<?> addMaterial(
//            @PathVariable Long projectId ,
//            @PathVariable Long vendorId,
//            @RequestParam(value = "siteName",required = false) String siteName,
//            @RequestParam (value = "supplierName",required = false) String supplierName,
//            @RequestParam (value = "materialName",required = false) String materialName,
//            @RequestParam (value = "unit",required = false) String unit,
//            @RequestParam (value = "qty",required = false) Integer qty,
//            @RequestParam (value = "billNo",required = false) String billNo,
//            @RequestParam (value = "vehicalNo",required = false) String vehicalNo,
//            @RequestParam (value = "remark",required = false)  String remark,
//            @RequestParam (value = "date",required = false) String date,
//            @RequestParam (value = "time",required = false) String time,
//            @RequestParam(value = "file", required = false) MultipartFile file
//    ) throws IOException {
//        String email = JwtAuthenticationFilter.CURRENT_USER;
//
//        MaterialRequest dto = new MaterialRequest();
//        dto.setSiteName(siteName);
//        dto.setSupplierName(supplierName);
//        dto.setMaterialName(materialName);
//        dto.setUnit(unit);
//        dto.setQty(qty);
//        dto.setBillNo(billNo);
//        dto.setVehicalNo(vehicalNo);
//        dto.setRemark(remark);
//        dto.setDate(LocalDate.parse(date)); // assumes "yyyy-MM-dd"
//        dto.setTime(LocalTime.parse(time)); // assumes "HH:mm"
//
//        Material saved = materialService.addMaterial(dto, projectId, vendorId, email, file);
//        MaterialResponse response = materialHelper.convertToResponse(saved);
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//    }
//
//    @PostMapping(value = "/{materialId}/add-stock", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    @PreAuthorize("hasAnyRole('Admin','StoreManager')")
//    public ResponseEntity<AddStockMaterialResponse> addStockMaterial(
//            @PathVariable Long materialId,
//            @RequestPart("data") AddStockMaterialRequest dto,
//            @RequestPart(value = "file", required = false) MultipartFile file
//    ) throws IOException {
//        AddStockMaterial saved = materialService.addStockMaterial(materialId, dto, file);
//        return ResponseEntity.status(HttpStatus.CREATED).body(AddStockMaterialResponse.fromEntity(saved));
//    }
//    @GetMapping("/materials")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<List<MaterialResponse>> getAllMaterials() {
//        List<MaterialResponse> responses = materialService.getAllMaterials();
//        return ResponseEntity.ok(responses);
//    }
//
//    @GetMapping("/materials/{id}")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<MaterialResponse> getMaterialById(@PathVariable Long id) {
//        MaterialResponse response = materialService.getMaterialById(id);
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/materials/vendor/{vendorId}")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<List<MaterialResponse>> getMaterialsByVendorId(@PathVariable Long vendorId) {
//        return ResponseEntity.ok(materialService.getMaterialsByVendorId(vendorId));
//    }
//
//    @GetMapping("/{id}/Addstock-in-history")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<List<AddStockMaterialResponse>> getAllStockHistory(@PathVariable("id")  Long id){
//        return ResponseEntity.ok(materialService.getAllStockHistory(id));
//    }
////@GetMapping("/{id}/Addstock-in-history")
////@PreAuthorize("hasAnyRole('Admin', 'Engineer')")
////public ResponseEntity<StockHistoryResponse> getAllStockHistory(@PathVariable("id") Long id) {
////    return ResponseEntity.ok(materialService.getAllStockHistory(id));
////}
//
//
//    @PostMapping("/{id}/use-stock")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<UseStockResponse> useStock(
//            @PathVariable("id") Long id,
//            @RequestBody UseStockRequest request) {
//        return ResponseEntity.ok(materialService.useStock(id, request));
//    }
//
////    @PutMapping(value = "/projects/{projectId}/{vendorId}/materials/{materialId}/update",
////            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
////    public ResponseEntity<MaterialResponse> updateMaterial(
////            @PathVariable Long projectId,
////            @PathVariable Long vendorId,
////            @PathVariable Long materialId,
////            @RequestPart("data") MaterialRequest dto,
////            @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {
////
////        String email = JwtAuthenticationFilter.CURRENT_USER;
////        Material updated = materialService.updateMaterial(dto, projectId, vendorId, materialId, email, file);
////        MaterialResponse response = materialHelper.convertToResponse(updated);
////        return ResponseEntity.ok(response);
////    }
//
//    @PutMapping(value = "/projects/{projectId}/{vendorId}/materials/{materialId}/update",
//            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<MaterialResponse> updateMaterial(
//            @PathVariable Long projectId,
//            @PathVariable Long vendorId,
//            @PathVariable Long materialId,
//            @RequestParam(value = "siteName", required = false) String siteName,
//            @RequestParam(value = "supplierName", required = false) String supplierName,
//            @RequestParam(value = "materialName", required = false) String materialName,
//            @RequestParam(value = "unit", required = false) String unit,
//            @RequestParam(value = "qty", required = false) Integer qty,
//            @RequestParam(value = "billNo", required = false) String billNo,
//            @RequestParam(value = "vehicalNo", required = false) String vehicalNo,
//            @RequestParam(value = "remark", required = false) String remark,
//            @RequestParam(value = "date", required = false) String date,
//            @RequestParam(value = "time", required = false) String time,
//            @RequestParam(value = "file", required = false) MultipartFile file
//    ) throws IOException {
//
//        String email = JwtAuthenticationFilter.CURRENT_USER;
//
//        // Manually build DTO from request params
//        MaterialRequest dto = new MaterialRequest();
//        dto.setSiteName(siteName);
//        dto.setSupplierName(supplierName);
//        dto.setMaterialName(materialName);
//        dto.setUnit(unit);
//        dto.setQty(qty);
//        dto.setBillNo(billNo);
//        dto.setVehicalNo(vehicalNo);
//        dto.setRemark(remark);
//        dto.setDate(LocalDate.parse(date));
//
//
//        // Call service
//        Material updated = materialService.updateMaterial(dto, projectId, vendorId, materialId, email, file);
//        MaterialResponse response = materialHelper.convertToResponse(updated);
//
//        return ResponseEntity.ok(response);
//    }
//
//
//    @DeleteMapping("/materials/{id}")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<?> deleteMaterial(@PathVariable Long id) {
//        materialService.deleteMaterial(id);
//        return ResponseEntity.ok("Material deleted successfully");
//    }
//
//    @PostMapping("/addVendorPayment")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<VendorPaymentResponsed> addVendorPayment(@RequestBody VendorPaymentRequest vendorPaymentRequest) {
//        VendorPaymentResponsed response = materialService.AddVendorPayment(vendorPaymentRequest);
//        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//    }
//    @GetMapping("/showVendorPayment/{id}")
//    public ResponseEntity<VendorPaymentResponsed> getVendorPaymentById(@PathVariable Long id) {
//        VendorPaymentResponsed response = materialService.getVendorPaymentById(id);
//        return ResponseEntity.ok(response);
//    }
//
//    // ✅ Get All VendorPayments
//    @GetMapping("/showVendorPayment")
//    public ResponseEntity<List<VendorPaymentResponsed>> getAllVendorPayments() {
//        List<VendorPaymentResponsed> responses = materialService.getAllVendorPayments();
//        return ResponseEntity.ok(responses);
//    }
//
//    // ✅ Update VendorPayment
//    @PutMapping("/updateVendorPayment/{id}")
//    public ResponseEntity<VendorPaymentResponsed> updateVendorPayment(
//            @PathVariable Long id,
//            @RequestBody VendorPaymentRequest request) {
//        VendorPaymentResponsed response = materialService.updateVendorPayment(id, request);
//        return ResponseEntity.ok(response);
//    }
//
//    // ✅ Delete VendorPayment
//    @DeleteMapping("/deleteVendorPayment/{id}")
//    public ResponseEntity<String> deleteVendorPayment(@PathVariable Long id) {
//        materialService.deleteVendorPayment(id);
//        return ResponseEntity.ok("Vendor payment deleted successfully.");
//    }
//
//    @GetMapping("/vendor/{vendorId}/payments")
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer')")
//    public ResponseEntity<List<VendorPaymentResponsed>> getPaymentsByVendorId(@PathVariable Long vendorId) {
//        List<VendorPaymentResponsed> payments = materialService.getVendorPaymentsByVendorId(vendorId);
//        return ResponseEntity.ok(payments);
//    }
//
//
//}

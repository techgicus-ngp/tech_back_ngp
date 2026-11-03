package com.nagpurproperty.NagpurProperty.Controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.*;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.SiteMaterialUsageSummaryDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.UseItemRequest;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentRequest;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorPaymentResponsed;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;

import com.nagpurproperty.NagpurProperty.Entity.StockUsageHistory;
import com.nagpurproperty.NagpurProperty.Repository.DailyMaterialItemRepository;
import com.nagpurproperty.NagpurProperty.Repository.StockUsageHistoryRepository;
import com.nagpurproperty.NagpurProperty.Service.DailyMaterialService;
import com.nagpurproperty.NagpurProperty.Service.MaterialAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;


@RestController
@RequestMapping("/api/DailyMaterial")
public class DailyMaterialController {

    @Autowired
    private DailyMaterialService dailyMaterialService;

    @Autowired
    private DailyMaterialItemRepository dailyMaterialItemRepository;

    @Autowired
    private MaterialAccountService materialAccountService;

    @Autowired
    private StockUsageHistoryRepository historyRepository;


    @PostMapping(value = "/add", consumes = {"multipart/form-data", "application/json"})
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<DailyMaterial> addDailyMaterial(
            @RequestPart(value = "data",required = false) DailyMaterialRequestDTO dto,
            @RequestPart(value = "vehicalImg", required = false) MultipartFile vehicalImg,
            @AuthenticationPrincipal UserDetails userDetails
    ) throws FirebaseMessagingException, IOException {

        boolean isAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_Admin"));

        return ResponseEntity.ok(
                dailyMaterialService.addDailyMaterial(
                        dto,
                        userDetails.getUsername(),
                        isAdmin,
                        vehicalImg
                )
        );
    }





    @GetMapping("/my-materials")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer')")
    public ResponseEntity<MaterialAccountResponseDTO> getAllMaterials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                dailyMaterialService.getMaterialAccountWithMaterials(page, size)
        );
    }



    @GetMapping("/my-materials-forEngineer")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin', 'Engineer','SuperEngineer')")
    public ResponseEntity<?> getMyMaterials(
        @AuthenticationPrincipal UserDetails userDetails,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

    Page<DailyMaterialResponseDTO> materials =
            dailyMaterialService.getEngineerMaterials(userDetails.getUsername(), page, size);

    Map<String, Object> response = new HashMap<>();
    response.put("content", materials.getContent());
    response.put("currentPage", materials.getNumber());
    response.put("totalItems", materials.getTotalElements());
    response.put("totalPages", materials.getTotalPages());

    return ResponseEntity.ok(response);
}



    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin', 'SuperEngineer')")
    public ResponseEntity<?> deleteDailyMaterial(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        dailyMaterialService.deleteDailyMaterial(id, userDetails.getUsername());
        return ResponseEntity.ok(Map.of("message", "Material deleted successfully"));
    }

//    @PutMapping(value = "/update/{id}", consumes = {"multipart/form-data", "application/json"})
//    @PreAuthorize("hasAnyRole('Admin', 'Engineer','SuperEngineer')")
//    public ResponseEntity<?> updateDailyMaterial(
//            @PathVariable Long id,
//            @RequestPart(value = "data", required = false) DailyMaterialRequestDTO dto,
//            @RequestPart(value = "vehicalImg", required = false) MultipartFile vehicalImg,
//            @AuthenticationPrincipal UserDetails userDetails) {
//
//        boolean isAdmin = userDetails.getAuthorities().stream()
//                .anyMatch(a -> a.getAuthority().equals("ROLE_Admin"));
//
//        DailyMaterial updated = dailyMaterialService.updateDailyMaterial(id, dto, userDetails.getUsername(), isAdmin, vehicalImg);
//        return ResponseEntity.ok(updated);
//    }

    //old update code

//    @PutMapping(
//            value = "/update/{id}",
//            consumes = {
//                    MediaType.APPLICATION_JSON_VALUE,
//                    MediaType.MULTIPART_FORM_DATA_VALUE
//            }
//    )
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<DailyMaterial> updateDailyMaterial(
//            @PathVariable Long id,
//            @RequestPart(value = "data", required = false) DailyMaterialRequestDTO dto,
//            @RequestPart(value = "vehicalImg", required = false) MultipartFile vehicalImg,
//            @AuthenticationPrincipal UserDetails userDetails
//    ) throws IOException, FirebaseMessagingException {
//
//        boolean isAdmin = userDetails.getAuthorities().stream()
//                .anyMatch(a -> a.getAuthority().equals("ROLE_Admin"));
//
//        return ResponseEntity.ok(
//                dailyMaterialService.updateDailyMaterial(
//                        id,
//                        dto,
//                        userDetails.getUsername(),
//                        isAdmin,
//                        vehicalImg
//                )
//        );
//    }

    @PutMapping(
            value = "/update/{id}",
            consumes = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.MULTIPART_FORM_DATA_VALUE
            }
    )
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<DailyMaterial> updateDailyMaterial(
            @PathVariable Long id,
            @RequestPart(value = "data", required = false) DailyMaterialRequestDTO dto,
            @RequestPart(value = "vehicalImg", required = false) MultipartFile vehicalImg,
            @AuthenticationPrincipal UserDetails userDetails
    ) throws IOException, FirebaseMessagingException {

        String role = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElseThrow(() -> new AccessDeniedException("No role assigned to user"));

        return ResponseEntity.ok(
                dailyMaterialService.updateDailyMaterial(
                        id,
                        dto,
                        userDetails.getUsername(),
                        role,
                        vehicalImg
                )
        );
    }

    @PutMapping("/items/prices")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<?> updateMultipleItemPrices(
            @RequestBody BulkMaterialItemPriceUpdateDTO dto) {

        return ResponseEntity.ok(
                dailyMaterialService.updateMultipleItemPrices(dto)
        );
    }



    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin', 'Engineer','SuperEngineer')")
    public ResponseEntity<?> getDailyMaterialById(@PathVariable Long id) {
        DailyMaterial dailyMaterial = dailyMaterialService. getDailyMaterialById(id);
        return ResponseEntity.ok(dailyMaterial);
    }

    //----------------------------//new api dilly material---------

    @GetMapping("/{vendorId}/materials")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VendorMaterialResponseDTO> getVendorMaterials(
            @PathVariable Long vendorId,
            @RequestParam(required = false) String siteName) {

        return ResponseEntity.ok(
                dailyMaterialService.getVendorWithMaterials(vendorId,siteName)
        );
    }

//    @GetMapping("/{vendorId}/site-wise-summary")
//    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
//    public ResponseEntity<SiteWiseVendorSummaryDTO> getVendorSiteWiseSummary(
//            @PathVariable Long vendorId,
//            @RequestParam String siteName) {
//
//        return ResponseEntity.ok(
//                dailyMaterialService.getVendorSiteWiseSummary(
//                        vendorId,
//                        siteName
//                )
//        );
//    }


    @GetMapping("/{vendorId}/site-wise-summary")
    @PreAuthorize("""
hasAnyRole(
'Admin',
'SuperAdmin',
'SuperEngineer',
'Engineer'
)
""")
    public ResponseEntity<SiteWiseVendorSummaryDTO>
    getVendorSiteWiseSummary(

            @PathVariable Long vendorId,

            @RequestParam(required = false)
            String siteName,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size
    ) {

        return ResponseEntity.ok(
                dailyMaterialService.getVendorSiteWiseSummary(
                        vendorId,
                        siteName,
                        page,
                        size
                )
        );
    }





//--------------------------paymemet-Section------------
    @PostMapping("/vendor/payment")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VendorPaymentResponsed> addVendorPayment(
            @RequestBody VendorPaymentRequest request) {

        return ResponseEntity.ok(
                materialAccountService.addVendorPayment(request)
        );
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<VendorPaymentResponsed>> getAllPayments() {
        return ResponseEntity.ok(materialAccountService.getAllPayments());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VendorPaymentResponsed> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(materialAccountService.getPaymentById(id));
    }

    @GetMapping("/vendor/{vendorId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<VendorPaymentResponsed>> getPaymentsByVendor(
            @PathVariable Long vendorId) {
        return ResponseEntity.ok(materialAccountService.getPaymentsByVendor(vendorId));
    }

    @PutMapping("/edit/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<VendorPaymentResponsed> updatePayment(
            @PathVariable Long id,
            @RequestBody VendorPaymentRequest request) {

        return ResponseEntity.ok(
                materialAccountService.updatePayment(id, request)
        );
    }

    @DeleteMapping("/delete-payment/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        materialAccountService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/site-name/{siteName}/payments")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<VendorPaymentResponsed>> getPaymentsBySiteName(
            @PathVariable String siteName) {
        return ResponseEntity.ok(materialAccountService.getPaymentsBySite(siteName));
    }

    @GetMapping("/vendor/{vendorId}/site-name/{siteName}/payments")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','SuperEngineer','Engineer')")
    public ResponseEntity<List<VendorPaymentResponsed>> getPaymentsByVendorIdAndSiteName(
            @PathVariable Long  vendorId,
            @PathVariable String siteName) {
        return ResponseEntity.ok(materialAccountService.getPaymentsByVendorAndSite(vendorId,siteName));
    }


    //---------------used stock api----

    @PostMapping("/use-stock")
    public ResponseEntity<String> useStock(@RequestBody UseItemRequest request) {
        String result = dailyMaterialService.useStock(request);

        if (result.equals("No stock found for site and material.") || result.equals("Insufficient stock available.")) {
            return ResponseEntity.badRequest().body(result);
        }

        return ResponseEntity.ok(result);
    }


    @GetMapping("/used-summary")
    public ResponseEntity<List<SiteMaterialUsageSummaryDto>> getUsedSummary() {

        List<StockUsageHistory> allHistory = historyRepository.findAll();

        Map<List<Object>, Integer> groupedData = allHistory.stream()
                .collect(Collectors.groupingBy(
                        h -> Arrays.asList(
                                h.getSiteName(),
                                h.getMaterialName(),
                                h.getUsedFor(),
                                h.getUsedAt()
                        ),
                        Collectors.summingInt(StockUsageHistory::getUsedQty)
                ));

        List<SiteMaterialUsageSummaryDto> summaryList = new ArrayList<>();

        for (Map.Entry<List<Object>, Integer> entry : groupedData.entrySet()) {

            List<Object> keys = entry.getKey();

            SiteMaterialUsageSummaryDto dto =
                    new SiteMaterialUsageSummaryDto(
                            (String) keys.get(0),
                            (String) keys.get(1),
                            (String) keys.get(2),
                            entry.getValue(),
                            (LocalDateTime) keys.get(3)
                    );

            summaryList.add(dto);
        }

        return ResponseEntity.ok(summaryList);
    }

//    @GetMapping("/used-summary")
//    public ResponseEntity<List<SiteMaterialUsageSummaryDto>> getUsedSummary() {
//
//        List<StockUsageHistory> allHistory = historyRepository.findAll();
//
//        List<SiteMaterialUsageSummaryDto> summaryList = allHistory.stream()
//                .collect(Collectors.groupingBy(
//                        h -> h.getSiteName() + "|" +
//                                h.getMaterialName() + "|" +
//                                h.getUsedFor() + "|" +
//                                h.getUsedAt(),
//                        Collectors.summingInt(StockUsageHistory::getUsedQty)
//                ))
//                .entrySet()
//                .stream()
//                .map(entry -> {
//                    String[] keys = entry.getKey().split("\\|", -1);
//
//                    return new SiteMaterialUsageSummaryDto(
//                            keys[0],        // siteName
//                            keys[1],        // materialName
//                            keys[2],        // usedFor
//                                    // usedAt
//                            entry.getValue() // totalUsedQty
//                    );
//                })
//                .collect(Collectors.toList());
//
//        return ResponseEntity.ok(summaryList);
//    }

}
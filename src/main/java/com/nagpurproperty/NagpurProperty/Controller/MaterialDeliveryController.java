//package com.nagpurproperty.NagpurProperty.Controller;
//
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto.DeliveryRequestDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto.MaterialDeliveryLogResponseDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto.SiteMaterialSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.MaterialSummaryDtos;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.SiteMaterialUsageSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.StockUsageSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.UseItemRequest;
//import com.nagpurproperty.NagpurProperty.Entity.OrderItem;
//import com.nagpurproperty.NagpurProperty.Entity.SiteStockUsage;
//import com.nagpurproperty.NagpurProperty.Entity.StockUsageHistory;
//import com.nagpurproperty.NagpurProperty.Repository.OrderItemRepository;
//import com.nagpurproperty.NagpurProperty.Repository.StockUsageHistoryRepository;
//import com.nagpurproperty.NagpurProperty.Repository.UserRepository;
//import com.nagpurproperty.NagpurProperty.Service.MaterialDeliveryService;
//import jakarta.persistence.Access;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/api/deliveries")
//@PreAuthorize("hasAnyRole('Admin','SuperAdmin', 'Engineer','SuperEngineer','Head')")
//public class MaterialDeliveryController {
//
//
//    @Autowired
//    private MaterialDeliveryService deliveryService;
//
//    @Autowired
//    private OrderItemRepository orderItemRepo;
//
//
//    @Autowired
//    private StockUsageHistoryRepository historyRepository;
//
//    @PostMapping
//    public ResponseEntity<OrderItem> deliver(@RequestBody DeliveryRequestDto dto) {
//        return ResponseEntity.ok(deliveryService.deliverMaterial(dto));
//    }
//
//    @GetMapping("/order-item/{id}/logs")
//    public ResponseEntity<List<MaterialDeliveryLogResponseDto>> getLogs(@PathVariable Long id) {
//        return ResponseEntity.ok(deliveryService.getLogsByOrderItemId(id));
//    }
//
//    @DeleteMapping("/delivery-log/{logId}")
//    public ResponseEntity<String> deleteDeliveryLog(@PathVariable Long logId) {
//        deliveryService.deleteDeliveryLog(logId);
//        return ResponseEntity.ok("Delivery log deleted successfully.");
//    }
//
//    @PutMapping("/delivery-log/{logId}")
//    public ResponseEntity<String> updateDeliveryLog(@PathVariable Long logId, @RequestBody DeliveryRequestDto dto) {
//        deliveryService.updateDeliveryLog(logId, dto);
//        return ResponseEntity.ok("Delivery log updated successfully.");
//    }
//
//
//    @GetMapping("/delivery-log-dto/{logId}")
//    public ResponseEntity<MaterialDeliveryLogResponseDto> getDeliveryLogDto(@PathVariable Long logId) {
//        return ResponseEntity.ok(deliveryService.getDeliveryLogDtoById(logId));
//    }
//
////    @PostMapping("/use")
////    public ResponseEntity<String> useStock(@RequestBody UseItemRequest request) {
////        return deliveryService.useStock(request);
////    }
//
//    @PostMapping("/use-stock")
//    public ResponseEntity<String> useStock(@RequestBody UseItemRequest request) {
//        String result = deliveryService.useStock(request);
//
//        if (result.equals("No stock found for site and material.") || result.equals("Insufficient stock available.")) {
//            return ResponseEntity.badRequest().body(result);
//        }
//
//        return ResponseEntity.ok(result);
//    }
//
//
//    @GetMapping("/used-summary")
//    public ResponseEntity<List<SiteMaterialUsageSummaryDto>> getUsedSummary() {
//        List<StockUsageHistory> allHistory = historyRepository.findAll();
//
//        List<SiteMaterialUsageSummaryDto> summaryList = allHistory.stream()
//                .collect(Collectors.groupingBy(
//                        h -> h.getSiteName() + "|" + h.getMaterialName() + "|" + h.getUsedFor(),
//                        Collectors.summingInt(StockUsageHistory::getUsedQty)
//                ))
//                .entrySet()
//                .stream()
//                .map(entry -> {
//                    String[] keys = entry.getKey().split("\\|");
//                    return new SiteMaterialUsageSummaryDto(
//                            keys[0], // siteName
//                            keys[1], // materialName
//                            keys[2], // usedFor (remark)
//                            entry.getValue() // totalUsedQty
//                    );
//                })
//                .collect(Collectors.toList());
//
//        return ResponseEntity.ok(summaryList);
//    }
//
//
//
//    @GetMapping("/site-material-summary/{siteName}")
//    public ResponseEntity<List<SiteMaterialSummaryDto>> getSummary(@PathVariable String siteName) {
//        return ResponseEntity.ok(deliveryService.getSiteMaterialSummary(siteName));
//    }
//
//    @GetMapping("/site-material-summary-bymaterialName-orsiteName")
//    public ResponseEntity<List<SiteMaterialSummaryDto>> getSummary(
//            @RequestParam String siteName,
//            @RequestParam(required = false) String materialName) {
//        return ResponseEntity.ok(deliveryService.getSiteMaterialSummarySiteNameOrMaterialName(siteName, materialName));
//    }
//
////    @GetMapping("/material-summary")
////    public ResponseEntity<List<MaterialSummaryDtos>> getMaterialSummary() {
////        return ResponseEntity.ok(deliveryService.getSimpleMaterialSummary());
////    }
//
//}

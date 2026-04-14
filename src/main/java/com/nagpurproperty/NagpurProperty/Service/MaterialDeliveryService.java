//package com.nagpurproperty.NagpurProperty.Service;
//
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto.DeliveryRequestDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto.MaterialDeliveryLogResponseDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialDeliveryLogDto.SiteMaterialSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MaterialSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.MaterialSummaryDtos;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.SiteDistributionDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.StockUsageSummaryDto;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.UseItemRequest;
//import com.nagpurproperty.NagpurProperty.Entity.*;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
//import com.nagpurproperty.NagpurProperty.Repository.*;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Service
//public class MaterialDeliveryService {
//   @Autowired
//    private OrderItemRepository orderItemRepo;
//   @Autowired
//    private MaterialDeliveryLogRepository deliveryLogRepo;
//
//   @Autowired
//    private SiteStockUsageRepository siteStockUsageRepository;
//
//    @Autowired
//    private SiteMaterialStockRepository siteMaterialStockRepository;
//    @Autowired
//    private StockUsageHistoryRepository historyRepository;
//
//
//
//    public OrderItem deliverMaterial(DeliveryRequestDto dto) {
//        OrderItem item = orderItemRepo.findById(dto.getOrderItemId())
//                .orElseThrow(() -> new RuntimeException("Order item not found"));
//
//        int remainingQty = item.getOrderQty() - item.getRecivedQty();
//
//        if (dto.getDeliveredQty() > remainingQty) {
//            throw new RuntimeException("Delivered quantity exceeds remaining quantity. Remaining: " + remainingQty);
//        }
//
//        int totalDelivered = item.getRecivedQty() + dto.getDeliveredQty();
//        item.setRecivedQty(totalDelivered);
//        item.setReamingQty(item.getOrderQty() - totalDelivered);
//
//        if (totalDelivered == item.getOrderQty()) {
//            item.setOrderItemStatus(OrderItemStatus.DELIVERED);
//        } else if (totalDelivered > 0) {
//            item.setOrderItemStatus(OrderItemStatus.IN_PROGRESS);
//        } else {
//            item.setOrderItemStatus(OrderItemStatus.PENDING);
//        }
//
//        // Create delivery log
//        MaterialDeliveryLog log = new MaterialDeliveryLog();
//        log.setDeliveredQty(dto.getDeliveredQty());
//        log.setDeliveredDate(LocalDate.now());
//        log.setDeliveredTime(LocalTime.now());
//        log.setVehicleNo(dto.getVehicleNo());
//        log.setOrderItem(item);
//        item.getDeliveryLogs().add(log);
//
//        // ✅ Update SiteMaterialStock - Add to order_received_qty
//        String siteName = item.getPurchaseOrder().getSiteName();
//        String materialName = item.getMaterialName();
//
//        Optional<SiteMaterialStock> optionalStock = siteMaterialStockRepository
//                .findBySiteNameAndMaterialName(siteName, materialName);
//
//
//        if (optionalStock.isPresent()) {
//            SiteMaterialStock stock = optionalStock.get();
//
//            int currentReceivedQty = Optional.ofNullable(stock.getOrderReceivedQty()).orElse(0);
//            int newReceivedQty = currentReceivedQty + dto.getDeliveredQty();
//            stock.setOrderReceivedQty(newReceivedQty);
//
//            int totalOrderedQty = Optional.ofNullable(stock.getTotalOrderQuantity()).orElse(0);
//             remainingQty = totalOrderedQty - newReceivedQty;
//
//            stock.setRemainingQty(remainingQty); // Ensure this field exists in your entity
//            stock.setTotalReceivedQty(newReceivedQty);
//
//            siteMaterialStockRepository.save(stock);
//        } else {
//            throw new RuntimeException("Site material stock not found for material: " + materialName + " at site: " + siteName);
//        }
//
//
//        return orderItemRepo.save(item);
//    }
//
//
//    public List<MaterialDeliveryLogResponseDto> getLogsByOrderItemId(Long orderItemId) {
//        return deliveryLogRepo.findByOrderItemId(orderItemId).stream().map(log -> {
//            MaterialDeliveryLogResponseDto dto = new MaterialDeliveryLogResponseDto();
//            dto.setId(log.getId());
//            dto.setDeliveredQty(log.getDeliveredQty());
//            dto.setDeliveredDate(log.getDeliveredDate());
//            dto.setDeliveredTime(log.getDeliveredTime());
//            dto.setVehicleNo(log.getVehicleNo());
//            dto.setMaterialName(log.getOrderItem().getMaterialName());
//            return dto;
//        }).collect(Collectors.toList());
//    }
//
//    public String useStock(UseItemRequest request) {
//        Optional<SiteMaterialStock> optionalStock = siteMaterialStockRepository
//                .findBySiteNameAndMaterialName(request.getSiteName(), request.getMaterialName());
//
//        if (optionalStock.isEmpty()) {
//            return "No stock found for site and material.";
//        }
//
//        SiteMaterialStock stock = optionalStock.get();
//
//        int totalReceivedQty = Optional.ofNullable(stock.getTotalReceivedQty()).orElse(0);
//        int usedQty = request.getUsedQty();
//
//        if (usedQty > totalReceivedQty) {
//            return "Insufficient stock available.";
//        }
//
//        int currentUsed = Optional.ofNullable(stock.getUsedQty()).orElse(0);
//        stock.setUsedQty(currentUsed + usedQty);
//
//       // stock.setTotalReceivedQty(totalReceivedQty - usedQty);
//
//        int remaining = stock.getTotalReceivedQty()- stock.getUsedQty();
//        stock.setRemainingQty(Math.max(remaining, 0));
//
//        siteMaterialStockRepository.save(stock);
//
//        StockUsageHistory history = new StockUsageHistory();
//        history.setSiteName(request.getSiteName());
//        history.setMaterialName(request.getMaterialName());
//        history.setUsedQty(usedQty);
//        history.setUsedFor(request.getUsedFor());
//        history.setUsedAt(LocalDateTime.now());
//        historyRepository.save(history);
//
//        return "Stock usage recorded and remark saved.";
//    }
//
//
//    public List<SiteMaterialSummaryDto> getSiteMaterialSummary(String siteName) {
//        List<OrderItem> items = orderItemRepo.findDeliveredItemsBySiteName(siteName);
//        Map<String, SiteMaterialSummaryDto> materialSummaryMap = new HashMap<>();
//
//        for (OrderItem item : items) {
//            String materialName = item.getMaterialName();
//
//            SiteMaterialSummaryDto dto = materialSummaryMap.getOrDefault(materialName, new SiteMaterialSummaryDto());
//            dto.setSiteName(siteName);
//            dto.setMaterialName(materialName);
//            dto.setOrderQty(dto.getOrderQty() + item.getOrderQty());
//            dto.setRecivedQty(dto.getRecivedQty() + item.getRecivedQty());
//            dto.setReamingQty(dto.getReamingQty() + item.getReamingQty());
//            materialSummaryMap.put(materialName, dto);
//        }
//
//        // Fetch and set used quantity for each material
//        for (SiteMaterialSummaryDto dto : materialSummaryMap.values()) {
//            Integer usedQty = siteStockUsageRepository.getTotalUsedQtyBySiteAndMaterial(siteName, dto.getMaterialName());
//            dto.setUsedQty(usedQty != null ? usedQty : 0);
//        }
//
//        return new ArrayList<>(materialSummaryMap.values());
//    }
//
//
//
//    public List<SiteMaterialSummaryDto> getSiteMaterialSummarySiteNameOrMaterialName(String siteName, String materialNameFilter) {
//        List<OrderItem> items = orderItemRepo.findDeliveredItemsBySiteName(siteName);
//
//        Map<String, SiteMaterialSummaryDto> materialSummaryMap = new HashMap<>();
//
//        for (OrderItem item : items) {
//            String materialName = item.getMaterialName();
//
//            // Filter by materialName if passed
//            if (materialNameFilter != null && !materialNameFilter.equalsIgnoreCase(materialName)) {
//                continue;
//            }
//
//            SiteMaterialSummaryDto dto = materialSummaryMap.getOrDefault(materialName, new SiteMaterialSummaryDto());
//            dto.setSiteName(siteName);
//            dto.setMaterialName(materialName);
//            dto.setOrderQty(dto.getOrderQty() + item.getOrderQty());
//            dto.setRecivedQty(dto.getRecivedQty() + item.getRecivedQty());
//            dto.setReamingQty(dto.getReamingQty() + item.getReamingQty());
//            materialSummaryMap.put(materialName, dto);
//        }
//
//        // Fetch and set used quantity for each material
//        for (SiteMaterialSummaryDto dto : materialSummaryMap.values()) {
//            Integer usedQty = siteStockUsageRepository.getTotalUsedQtyBySiteAndMaterial(siteName, dto.getMaterialName());
//            dto.setUsedQty(usedQty != null ? usedQty : 0);
//        }
//
//        return new ArrayList<>(materialSummaryMap.values());
//    }
//
//
//    @Transactional
//    public void deleteDeliveryLog(Long logId) {
//        MaterialDeliveryLog log = deliveryLogRepo.findById(logId)
//                .orElseThrow(() -> new RuntimeException("Delivery log not found"));
//
//        OrderItem item = log.getOrderItem();
//
//        // Subtract delivered quantity
//        int newReceivedQty = item.getRecivedQty() - log.getDeliveredQty();
//        item.setRecivedQty(newReceivedQty);
//        item.setReamingQty(item.getOrderQty() - newReceivedQty);
//
//        // Update status
//        if (newReceivedQty == 0) {
//            item.setOrderItemStatus(OrderItemStatus.PENDING);
//        } else if (newReceivedQty == item.getOrderQty()) {
//            item.setOrderItemStatus(OrderItemStatus.DELIVERED);
//        } else {
//            item.setOrderItemStatus(OrderItemStatus.IN_PROGRESS);
//        }
//
//        // Remove the log from the item
//        item.getDeliveryLogs().remove(log);
//
//
//        // --- UPDATE SiteMaterialStock ---
//        SiteMaterialStock stock = siteMaterialStockRepository
//                .findBySiteNameAndMaterialName(
//                        item.getPurchaseOrder().getSiteName(), // siteName
//                        item.getMaterialName()                 // materialName
//                )
//                .orElseThrow(() -> new RuntimeException("Site material stock not found"));
//
//        // Adjust orderReceivedQty
//        int updatedOrderReceivedQty = stock.getOrderReceivedQty() - log.getDeliveredQty();
//        stock.setOrderReceivedQty(updatedOrderReceivedQty);
//
//        // Recalculate totalReceivedQty = orderReceivedQty + transferReceivedQty
//        stock.setTotalReceivedQty(updatedOrderReceivedQty + stock.getTransferReceivedQty());
//
//        // Recalculate remainingQty = totalReceivedQty - usedQty
//        stock.setRemainingQty(stock.getTotalReceivedQty() - stock.getUsedQty());
//
//        deliveryLogRepo.delete(log);
//        orderItemRepo.save(item);
//        siteMaterialStockRepository.save(stock);
//    }
//
//
//
//    @Transactional
//    public void updateDeliveryLog(Long logId, DeliveryRequestDto dto) {
//        MaterialDeliveryLog log = deliveryLogRepo.findById(logId)
//                .orElseThrow(() -> new RuntimeException("Delivery log not found"));
//
//        OrderItem item = log.getOrderItem();
//
//        // Revert the previous delivery qty
//        int previousDeliveredQty = log.getDeliveredQty();
//        int currentReceivedQty = item.getRecivedQty();
//
//        // Calculate new received qty
//        int updatedReceivedQty = currentReceivedQty - previousDeliveredQty + dto.getDeliveredQty();
//
//        if (updatedReceivedQty > item.getOrderQty()) {
//            throw new RuntimeException("Updated delivery exceeds total ordered quantity.");
//        }
//
//        // Update OrderItem quantities and status
//        item.setRecivedQty(updatedReceivedQty);
//        item.setReamingQty(item.getOrderQty() - updatedReceivedQty);
//
//        if (updatedReceivedQty == 0) {
//            item.setOrderItemStatus(OrderItemStatus.PENDING);
//        } else if (updatedReceivedQty == item.getOrderQty()) {
//            item.setOrderItemStatus(OrderItemStatus.DELIVERED);
//        } else {
//            item.setOrderItemStatus(OrderItemStatus.IN_PROGRESS);
//        }
//
//        // Update delivery log
//        log.setDeliveredQty(dto.getDeliveredQty());
//        log.setVehicleNo(dto.getVehicleNo());
//        log.setDeliveredDate(LocalDate.now());
//        log.setDeliveredTime(LocalTime.now());
//
//        // ---- UPDATE SiteMaterialStock ----
//        SiteMaterialStock siteStock = siteMaterialStockRepository
//                .findBySiteNameAndMaterialName(
//                        item.getPurchaseOrder().getSiteName(), // siteName
//                        item.getMaterialName()                 // materialName
//                )
//                .orElseThrow(() -> new RuntimeException("Site material stock not found"));
//
//        // Adjust orderReceivedQty (remove old, add new)
//        int updatedOrderReceivedQty = siteStock.getOrderReceivedQty() - previousDeliveredQty + dto.getDeliveredQty();
//        siteStock.setOrderReceivedQty(updatedOrderReceivedQty);
//
//        // Recalculate total received
//        siteStock.setTotalReceivedQty(updatedOrderReceivedQty + siteStock.getTransferReceivedQty());
//
//        // Update remaining quantity
//        siteStock.setRemainingQty(siteStock.getTotalReceivedQty() - siteStock.getUsedQty());
//
//        siteMaterialStockRepository.save(siteStock);
//
//        // Save changes
//        deliveryLogRepo.save(log);
//        orderItemRepo.save(item);
//    }
//
//
//    public MaterialDeliveryLogResponseDto getDeliveryLogDtoById(Long logId) {
//        MaterialDeliveryLog log = deliveryLogRepo.findById(logId)
//                .orElseThrow(() -> new RuntimeException("Delivery log not found"));
//
//        MaterialDeliveryLogResponseDto dto = new MaterialDeliveryLogResponseDto();
//        dto.setId(log.getId());
//        dto.setDeliveredQty(log.getDeliveredQty());
//        dto.setVehicleNo(log.getVehicleNo());
//        dto.setDeliveredDate(log.getDeliveredDate());
//        dto.setDeliveredTime(log.getDeliveredTime());
//
//        OrderItem item = log.getOrderItem();
//       // dto.setOrderItemId(item.getId());
//        dto.setMaterialName(item.getMaterialName());
//
//        return dto;
//    }
//
//}

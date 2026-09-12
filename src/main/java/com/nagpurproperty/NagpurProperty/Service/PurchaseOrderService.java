//package com.nagpurproperty.NagpurProperty.Service;
//
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.*;
//import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockTransferDto.StockTransferRequest;
//import com.nagpurproperty.NagpurProperty.DTO.VehicleEntryDto.PoNumberDto;
//import com.nagpurproperty.NagpurProperty.Entity.OrderItem;
//import com.nagpurproperty.NagpurProperty.Entity.PurchaseOrder;
//import com.nagpurproperty.NagpurProperty.Entity.SiteMaterialStock;
//import com.nagpurproperty.NagpurProperty.Entity.StockTransfer;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
//import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
//import com.nagpurproperty.NagpurProperty.Repository.OrderItemRepository;
//import com.nagpurproperty.NagpurProperty.Repository.PurchaseOrderRepository;
//import com.nagpurproperty.NagpurProperty.Repository.SiteMaterialStockRepository;
//import com.nagpurproperty.NagpurProperty.Repository.StockTransferRepository;
//import jakarta.transaction.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.*;
//import java.util.function.Function;
//import java.util.stream.Collectors;
//
//@Service
//public class PurchaseOrderService {
//
//    @Autowired
//    private PurchaseOrderRepository purchaseOrderRepository;
//
//    @Autowired
//    private OrderItemRepository orderItemRepository;
//
//
//    @Autowired
//    private StockTransferRepository stockTransferRepository;
//
//    @Autowired
//    private SiteMaterialStockRepository siteMaterialStockRepository;
//    public PurchaseOrder createPurchaseOrder(PurchaseOrderRequest request) {
//        LocalDate today = LocalDate.now();
//        int year = today.getYear();
//        int month = today.getMonthValue();
//
//        // Get max PO number for the month and calculate next sequence
//        String maxPoNumber = purchaseOrderRepository.findMaxPoNumberForMonth(year, month);
//        int nextSequence = 1;
//
//        if (maxPoNumber != null && !maxPoNumber.isEmpty()) {
//            String[] parts = maxPoNumber.split("-");
//            if (parts.length == 4) {
//                try {
//                    nextSequence = Integer.parseInt(parts[3]) + 1;
//                } catch (NumberFormatException e) {
//                    throw new RuntimeException("Invalid PO number format: " + maxPoNumber);
//                }
//            }
//        }
//
//        String poNumber = String.format("PO-%d-%02d-%04d", year, month, nextSequence);
//
//        PurchaseOrder po = new PurchaseOrder();
//        po.setPoNumber(poNumber);
//        po.setPoName(request.getPoName());
//        po.setSupplierName(request.getSupplierName());
//        po.setSiteName(request.getSiteName());
//        po.setTodayDate(today);
//        po.setExpectDate(request.getExpectDate());
//        po.setOrderItemStatus(OrderItemStatus.PENDING);
//        po.setNote(request.getNote());
//
//        List<OrderItem> items = new ArrayList<>();
//
//        for (OrderItemRequest itemReq : request.getOrderItems()) {
//            OrderItem item = new OrderItem();
//            item.setMaterialName(itemReq.getMaterialName());
//            item.setOrderQty(itemReq.getOrderQty());
//            item.setUnitCost(itemReq.getUnitCost());
//            item.setTotalCost(itemReq.getOrderQty() * item.getUnitCost());
//            item.setOrderItemStatus(OrderItemStatus.PENDING);
//            item.setPurchaseOrder(po);
//            items.add(item);
//
//            Optional<SiteMaterialStock> siteMaterialStock = siteMaterialStockRepository
//                    .findBySiteNameAndMaterialName(request.getSiteName(), itemReq.getMaterialName());
//
//            if (siteMaterialStock.isEmpty()) {
//                SiteMaterialStock newStock = new SiteMaterialStock();
//                newStock.setMaterialName(itemReq.getMaterialName());
//                newStock.setSiteName(request.getSiteName());
//                newStock.setTotalOrderQuantity(itemReq.getOrderQty());
//                siteMaterialStockRepository.save(newStock);
//            } else {
//                SiteMaterialStock existing = siteMaterialStock.get();
//                existing.setTotalOrderQuantity(existing.getTotalOrderQuantity() + itemReq.getOrderQty());
//                siteMaterialStockRepository.save(existing);
//            }
//        }
//
//        po.setOrderItems(items);
//        return purchaseOrderRepository.save(po);
//    }
//
//
////    public PurchaseOrder createPurchaseOrder(PurchaseOrderRequest request) {
////        LocalDate today = LocalDate.now();
////        int year = today.getYear();
////        int month = today.getMonthValue();
////
////        long count = purchaseOrderRepository.countByYearAndMonth(year, month) + 1;
////        String poNumber = String.format("PO-%d-%02d-%04d", year, month, count);
////
////        PurchaseOrder po = new PurchaseOrder();
////        po.setPoNumber(poNumber);
////        po.setSupplierName(request.getSupplierName());
////        po.setSiteName(request.getSiteName());
////        po.setTodayDate(today);
////        po.setExpectDate(request.getExpectDate());
////        po.setOrderItemStatus(OrderItemStatus.PENDING);
////        po.setNote(request.getNote());
////
////        List<OrderItem> items = new ArrayList<>();
////
////        for (OrderItemRequest itemReq : request.getOrderItems()) {
////            OrderItem item = new OrderItem();
////            item.setMaterialName(itemReq.getMaterialName());
////            item.setOrderQty(itemReq.getOrderQty());
////            item.setUnitCost(itemReq.getUnitCost());
////            item.setTotalCost(itemReq.getOrderQty() * item.getUnitCost());
////            item.setOrderItemStatus(OrderItemStatus.PENDING);
////            item.setPurchaseOrder(po);
////            items.add(item);
////
////         Optional<SiteMaterialStock> siteMaterialStock = siteMaterialStockRepository
////                 .findBySiteNameAndMaterialName(request.getSiteName(),itemReq.getMaterialName());
////
////         if (siteMaterialStock.isEmpty()){
////            SiteMaterialStock newSiteMaterialStock = new SiteMaterialStock();
////            newSiteMaterialStock.setMaterialName(itemReq.getMaterialName());
////            newSiteMaterialStock.setSiteName(request.getSiteName());
////            newSiteMaterialStock.setTotalOrderQuantity(itemReq.getOrderQty());
////
////            siteMaterialStockRepository.save(newSiteMaterialStock);
////         }
////         else{
////             SiteMaterialStock getSiteMaterialStock = siteMaterialStock.get();
////             getSiteMaterialStock.setTotalOrderQuantity(getSiteMaterialStock.getTotalOrderQuantity()+itemReq.getOrderQty());
////
////             siteMaterialStockRepository.save(getSiteMaterialStock);
////         }
////        }
////        po.setOrderItems(items);
////
////        return purchaseOrderRepository.save(po);
////    }
//
//
//
//
////public PurchaseOrder createPurchaseOrder(PurchaseOrderRequest request) {
////    LocalDate today = LocalDate.now();
////    int year = today.getYear();
////    int month = today.getMonthValue();
////
////    // Fetch max PO number for the given year and month
////    String maxPoNumber = purchaseOrderRepository.findMaxPoNumberForMonth(year, month);
////    int nextSequence = 1;
////
////    if (maxPoNumber != null && !maxPoNumber.isEmpty()) {
////        // Extract sequence from format PO-YYYY-MM-XXXX
////        String[] parts = maxPoNumber.split("-");
////        nextSequence = Integer.parseInt(parts[3]) + 1;
////    }
////
////    String poNumber = String.format("PO-%d-%02d-%04d", year, month, nextSequence);
////
////    PurchaseOrder po = new PurchaseOrder();
////    po.setPoNumber(poNumber);
////    po.setSupplierName(request.getSupplierName());
////    po.setSiteName(request.getSiteName());
////    po.setTodayDate(today);
////    po.setExpectDate(request.getExpectDate());
////    po.setOrderItemStatus(OrderItemStatus.PENDING);
////    po.setNote(request.getNote());
////
////    List<OrderItem> items = new ArrayList<>();
////
////    for (OrderItemRequest itemReq : request.getOrderItems()) {
////        OrderItem item = new OrderItem();
////        item.setMaterialName(itemReq.getMaterialName());
////        item.setOrderQty(itemReq.getOrderQty());
////        item.setUnitCost(itemReq.getUnitCost());
////        item.setTotalCost(itemReq.getOrderQty() * item.getUnitCost());
////        item.setOrderItemStatus(OrderItemStatus.PENDING);
////        item.setPurchaseOrder(po);
////        items.add(item);
////
////        Optional<SiteMaterialStock> siteMaterialStock = siteMaterialStockRepository
////                .findBySiteNameAndMaterialName(request.getSiteName(), itemReq.getMaterialName());
////
////        if (siteMaterialStock.isEmpty()) {
////            SiteMaterialStock newStock = new SiteMaterialStock();
////            newStock.setMaterialName(itemReq.getMaterialName());
////            newStock.setSiteName(request.getSiteName());
////            newStock.setTotalOrderQuantity(itemReq.getOrderQty());
////            siteMaterialStockRepository.save(newStock);
////        } else {
////            SiteMaterialStock existing = siteMaterialStock.get();
////            existing.setTotalOrderQuantity(existing.getTotalOrderQuantity() + itemReq.getOrderQty());
////            siteMaterialStockRepository.save(existing);
////        }
////    }
////
////    po.setOrderItems(items);
////    return purchaseOrderRepository.save(po);
////}
//
//    public List<PurchaseOrder> getAllPurchaseOrders() {
//        return purchaseOrderRepository.findAll();
//    }
//
////    @Transactional
////    public void deleteOrderItem(Long orderItemId) {
////        PurchaseOrder purchaseOrder = purchaseOrderRepository.findByOrderItems_Id(orderItemId)
////                .orElseThrow(() -> new RuntimeException("Purchase Order not found with orderItem Id: " + orderItemId));
////
////        // Reverse stock updates for all order items
////        for (OrderItem item : purchaseOrder.getOrderItems()) {
////            updateSiteMaterialStock(
////                    purchaseOrder.getSiteName(),
////                    item.getMaterialName(),
////                    -item.getOrderQty()  // Subtract the order quantity from stock
////            );
////        }
////        orderItemRepository.deleteById(orderItemId);
////    }
//
//
//    @Transactional
//    public void deleteOrderItem(Long orderItemId) {
//        // Fetch the purchase order by the child item ID
//        PurchaseOrder purchaseOrder = purchaseOrderRepository.findByOrderItems_Id(orderItemId)
//                .orElseThrow(() -> new RuntimeException("Purchase Order not found for order item ID: " + orderItemId));
//
//        // Find the specific item to delete
//        OrderItem itemToDelete = purchaseOrder.getOrderItems().stream()
//                .filter(item -> item.getId().equals(orderItemId))
//                .findFirst()
//                .orElseThrow(() -> new RuntimeException("OrderItem not found with ID: " + orderItemId));
//
//        // Step 1: Update the stock before deleting
//        updateSiteMaterialStock(
//                purchaseOrder.getSiteName(),
//                itemToDelete.getMaterialName(),
//                -itemToDelete.getOrderQty()
//        );
//
//        // Step 2: Remove item from purchase order (important!)
//        purchaseOrder.getOrderItems().remove(itemToDelete);
//
//        // Step 3: Let JPA orphanRemoval handle deletion or delete explicitly
//        orderItemRepository.delete(itemToDelete);
//    }
//
//    @Transactional
//    public OrderItem updateOrderItem(Long id, OrderItemUpdateRequest request) {
//        OrderItem item = orderItemRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("OrderItem not found with id: " + id));
//
//        if (request.getMaterialName() != null) {
//            item.setMaterialName(request.getMaterialName());
//        }
//        if (request.getOrderQty() != null) {
//            item.setOrderQty(request.getOrderQty());
//        }
//        if (request.getUnitCost() != null) {
//            item.setUnitCost(request.getUnitCost());
//        }
//
//        // Recalculate total cost
//        item.setTotalCost(item.getOrderQty() * item.getUnitCost());
//
//        return orderItemRepository.save(item);
//    }
//
////    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrderRequest purchaseOrderRequest) {
////        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("PurchaseOrder not found with id " + id));
////
////        // Update basic fields
////        purchaseOrder.setNote(purchaseOrderRequest.getNote());
////        purchaseOrder.setExpectDate(purchaseOrderRequest.getExpectDate());
////
////        // Create case-insensitive maps for efficient lookups
////        Map<String, OrderItem> existingItemMap = purchaseOrder.getOrderItems().stream()
////                .collect(Collectors.toMap(
////                        item -> item.getMaterialName().toLowerCase(),
////                        Function.identity()
////                ));
////
////        Map<String, OrderItemRequest> requestItemMap = purchaseOrderRequest.getOrderItems().stream()
////                .collect(Collectors.toMap(
////                        item -> item.getMaterialName().toLowerCase(),
////                        Function.identity(),
////                        (existing, duplicate) -> existing
////                ));
////
////        Set<String> requestMaterialNames = requestItemMap.keySet();
////
////        // 1. Handle deletions
////        List<OrderItem> itemsToRemove = new ArrayList<>();
////        for (OrderItem existingItem : purchaseOrder.getOrderItems()) {
////            String materialKey = existingItem.getMaterialName().toLowerCase();
////            if (!requestMaterialNames.contains(materialKey)) {
////                itemsToRemove.add(existingItem);
////                updateSiteMaterialStock(
////                        purchaseOrder.getSiteName(),
////                        existingItem.getMaterialName(),
////                        -existingItem.getOrderQty()  // Subtract deleted quantity
////                );
////            }
////        }
////        purchaseOrder.getOrderItems().removeAll(itemsToRemove);
////
////        // 2. Handle updates and additions
////        for (OrderItemRequest requestItem : purchaseOrderRequest.getOrderItems()) {
////            String materialName = requestItem.getMaterialName();
////            String materialKey = materialName.toLowerCase();
////
////            if (existingItemMap.containsKey(materialKey)) {
////                // Update existing item
////                OrderItem existingOrderItem = existingItemMap.get(materialKey);
////                int oldQty = existingOrderItem.getOrderQty();
////
////                int netChange = requestItem.getOrderQty() - oldQty;
////
////                existingOrderItem.setOrderQty(requestItem.getOrderQty());
////                existingOrderItem.setUnitCost(requestItem.getUnitCost());
////                existingOrderItem.setTotalCost(requestItem.getOrderQty() * requestItem.getUnitCost());
////
////                updateSiteMaterialStock(
////                        purchaseOrder.getSiteName(),
////                        materialName,
////                        netChange
////                );
////            } else {
////                // Add new item
////                OrderItem newOrderItem = new OrderItem();
////                newOrderItem.setMaterialName(materialName);
////                newOrderItem.setOrderQty(requestItem.getOrderQty());
////                newOrderItem.setUnitCost(requestItem.getUnitCost());
////                newOrderItem.setTotalCost(requestItem.getOrderQty() * requestItem.getUnitCost());
////                newOrderItem.setOrderItemStatus(OrderItemStatus.PENDING);
////                newOrderItem.setPurchaseOrder(purchaseOrder);
////
////                purchaseOrder.getOrderItems().add(newOrderItem);
////
////                updateSiteMaterialStock(
////                        purchaseOrder.getSiteName(),
////                        materialName,
////                        requestItem.getOrderQty()
////                );
////            }
////        }
////
////        return purchaseOrderRepository.save(purchaseOrder);
////    }
//@Transactional
//public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrderRequest purchaseOrderRequest) {
//
//    PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(id)
//            .orElseThrow(() -> new RuntimeException("PurchaseOrder not found with id " + id));
//
//    // Update main fields
//    purchaseOrder.setPoName(purchaseOrderRequest.getPoName());
//    purchaseOrder.setSupplierName(purchaseOrderRequest.getSupplierName());
//    purchaseOrder.setSiteName(purchaseOrderRequest.getSiteName());
//    purchaseOrder.setNote(purchaseOrderRequest.getNote());
//    purchaseOrder.setExpectDate(purchaseOrderRequest.getExpectDate());
//
//    // Convert existing items into a lookup map
//    Map<String, OrderItem> existingItemMap = purchaseOrder.getOrderItems().stream()
//            .collect(Collectors.toMap(
//                    item -> item.getMaterialName().toLowerCase(),
//                    Function.identity()
//            ));
//
//    // Convert incoming items into lookup map
//    Map<String, OrderItemRequest> requestItemMap = purchaseOrderRequest.getOrderItems().stream()
//            .collect(Collectors.toMap(
//                    item -> item.getMaterialName().toLowerCase(),
//                    Function.identity(),
//                    (a, b) -> a  // ignore duplicates
//            ));
//
//    Set<String> requestMaterialNames = requestItemMap.keySet();
//
//    // ⭐ 1. Handle deleted items
//    List<OrderItem> itemsToRemove = new ArrayList<>();
//    for (OrderItem existingItem : purchaseOrder.getOrderItems()) {
//
//        String key = existingItem.getMaterialName().toLowerCase();
//
//        if (!requestMaterialNames.contains(key)) {
//
//            itemsToRemove.add(existingItem);
//
//            // Adjust stock: subtract removed qty
//            updateSiteMaterialStock(
//                    purchaseOrder.getSiteName(),
//                    existingItem.getMaterialName(),
//                    -existingItem.getOrderQty()
//            );
//        }
//    }
//
//    purchaseOrder.getOrderItems().removeAll(itemsToRemove);
//
//    // ⭐ 2. Handle updates + additions
//    for (OrderItemRequest requestItem : purchaseOrderRequest.getOrderItems()) {
//
//        String material = requestItem.getMaterialName();
//        String key = material.toLowerCase();
//
//        if (existingItemMap.containsKey(key)) {
//            // UPDATE EXISTING
//
//            OrderItem existing = existingItemMap.get(key);
//            int oldQty = existing.getOrderQty();
//            int newQty = requestItem.getOrderQty();
//            int difference = newQty - oldQty;
//
//            existing.setOrderQty(newQty);
//            existing.setUnitCost(requestItem.getUnitCost());
//            existing.setTotalCost(newQty * requestItem.getUnitCost());
//
//            // Stock update
//            updateSiteMaterialStock(
//                    purchaseOrder.getSiteName(),
//                    material,
//                    difference
//            );
//
//        } else {
//            // ADD NEW ITEM
//
//            OrderItem newItem = new OrderItem();
//            newItem.setMaterialName(material);
//            newItem.setOrderQty(requestItem.getOrderQty());
//            newItem.setUnitCost(requestItem.getUnitCost());
//            newItem.setTotalCost(requestItem.getOrderQty() * requestItem.getUnitCost());
//            newItem.setOrderItemStatus(OrderItemStatus.PENDING);
//            newItem.setPurchaseOrder(purchaseOrder);
//
//            purchaseOrder.getOrderItems().add(newItem);
//
//            updateSiteMaterialStock(
//                    purchaseOrder.getSiteName(),
//                    material,
//                    requestItem.getOrderQty()
//            );
//        }
//    }
//
//    return purchaseOrderRepository.save(purchaseOrder);
//}
//
//
//    private void updateSiteMaterialStock(String siteName, String materialName, int quantityChange) {
//        // Case-insensitive search for matching stock
//        List<SiteMaterialStock> stocks = siteMaterialStockRepository.findBySiteName(siteName);
//
//        Optional<SiteMaterialStock> matchingStock = stocks.stream()
//                .filter(stock -> stock.getMaterialName().equalsIgnoreCase(materialName))
//                .findFirst();
//
//        if (matchingStock.isPresent()) {
//            SiteMaterialStock stock = matchingStock.get();
//            int newTotal = stock.getTotalOrderQuantity() + quantityChange;
//            stock.setTotalOrderQuantity(Math.max(newTotal, 0)); // Prevent negative stock
//            siteMaterialStockRepository.save(stock);
//        } else if (quantityChange > 0) {
//            // Create new record only for positive changes
//            SiteMaterialStock newStock = new SiteMaterialStock();
//            newStock.setSiteName(siteName);
//            newStock.setMaterialName(materialName);
//            newStock.setTotalOrderQuantity(quantityChange);
//            siteMaterialStockRepository.save(newStock);
//        } else {
//            System.out.printf("⚠️ Tried to subtract stock for non-existent material: %s at site: %s%n",
//                    materialName, siteName);
//        }
//    }
//
//
////    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrderRequest purchaseOrderRequest) {
////        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("PurchaseOrder not found with id" + id));
////        purchaseOrder.setNote(purchaseOrderRequest.getNote());
////        purchaseOrder.setExpectDate(purchaseOrderRequest.getExpectDate());
////
////        for(OrderItem orderItem : purchaseOrder.getOrderItems()){
////            for (OrderItemRequest orderItemRequest : purchaseOrderRequest.getOrderItems()){
////                if (orderItemRequest.getMaterialName().equalsIgnoreCase(orderItem.getMaterialName())){
////                    orderItem.setOrderQty(orderItemRequest.getOrderQty());
////                    orderItem.setUnitCost(orderItemRequest.getUnitCost());
////                    orderItem.setTotalCost(orderItemRequest.getTotalCost());
////
////                    Optional<SiteMaterialStock> siteMaterialStock = siteMaterialStockRepository
////                            .findBySiteNameAndMaterialName(purchaseOrder.getSiteName(),orderItem.getMaterialName());
////
////                    if (siteMaterialStock.isPresent()){
//////                        SiteMaterialStock newSiteMaterialStock = new SiteMaterialStock();
//////                        newSiteMaterialStock.setMaterialName(orderItem.getMaterialName());
//////                        newSiteMaterialStock.setSiteName(purchaseOrder.getSiteName());
//////                        newSiteMaterialStock.setTotalOrderQuantity(orderItem.getOrderQty());
//////
//////                        siteMaterialStockRepository.save(newSiteMaterialStock);
////
////
////                        SiteMaterialStock getSiteMaterialStock = siteMaterialStock.get();
////                        getSiteMaterialStock.setTotalOrderQuantity(getSiteMaterialStock.getTotalOrderQuantity()+orderItem.getOrderQty());
////
////                        siteMaterialStockRepository.save(getSiteMaterialStock);
////                    }
////                }
////            }
////        }
////
////     return  purchaseOrderRepository.save(purchaseOrder);
//
////      //  purchaseOrder.setSupplierName(purchaseOrderRequest.getSupplierName());
////       // purchaseOrder.setSiteName(purchaseOrderRequest.getSiteName());
////        purchaseOrder.setExpectDate(purchaseOrderRequest.getExpectDate());
////        purchaseOrder.setNote(purchaseOrderRequest.getNote());
////       // purchaseOrder.getOrderItems().clear();
////
////
////        List<OrderItem> updatedItems = new ArrayList<>();
////        for (OrderItemRequest itemReq : purchaseOrderRequest.getOrderItems()) {
////            OrderItem item = new OrderItem();
////            item.setMaterialName(itemReq.getMaterialName());
////            item.setOrderQty(itemReq.getOrderQty());
////            item.setUnitCost(itemReq.getUnitCost());
////            item.setTotalCost(itemReq.getOrderQty() * itemReq.getUnitCost());
////            item.setPurchaseOrder(purchaseOrder);
////            updatedItems.add(item);
////
//////            Optional<SiteMaterialStock> siteMaterialStock = siteMaterialStockRepository
//////                    .findBySiteNameAndMaterialName(purchaseOrder.getSiteName(),itemReq.getMaterialName());
//////
//////            if (siteMaterialStock.isEmpty()){
//////                SiteMaterialStock newSiteMaterialStock = new SiteMaterialStock();
//////                newSiteMaterialStock.setMaterialName(itemReq.getMaterialName());
//////                newSiteMaterialStock.setSiteName(request.getSiteName());
//////                newSiteMaterialStock.setTotalOrderQuantity(itemReq.getOrderQty());
//////
//////                siteMaterialStockRepository.save(newSiteMaterialStock);
//////            }
//////            else{
//////                SiteMaterialStock getSiteMaterialStock = siteMaterialStock.get();
//////                getSiteMaterialStock.setTotalOrderQuantity(getSiteMaterialStock.getTotalOrderQuantity()+itemReq.getOrderQty());
//////
//////                siteMaterialStockRepository.save(getSiteMaterialStock);
//////            }
////        }
////       // purchaseOrder.setOrderItems(updatedItems);
////
////        purchaseOrder.getOrderItems().clear();
////        purchaseOrder.getOrderItems().addAll(updatedItems);
////
////        PurchaseOrder savePurchaseOrder = purchaseOrderRepository.save(purchaseOrder);
////
////        return savePurchaseOrder;
//
//
//
//
// //  }
//
//
////    public StockTransfer stockTransfer(StockTransferRequest request) {
////        LocalDate today = LocalDate.now();
////
////        StockTransfer stockTransfer = new StockTransfer();
////        stockTransfer.setFromsite(request.getFromsite());
////        stockTransfer.setTosite(request.getTosite());
////        stockTransfer.setTodayDate(today);
////        stockTransfer.setNote(request.getNote());
////
////        List<OrderItem> transferItems = new ArrayList<>();
////
////        for (OrderItemRequest transferItemRequest : request.getOrderItems()) {
////            OrderItem item = new OrderItem();
////            item.setMaterialName(transferItemRequest.getMaterialName());
////            item.setOrderQty(transferItemRequest.getOrderQty());
////            item.setUnitCost(transferItemRequest.getUnitCost());
////            item.setTotalCost(transferItemRequest.getUnitCost()*transferItemRequest.getOrderQty());
////            item.setStockTransfer(stockTransfer); // fix here
////            transferItems.add(item);
////        }
////
////        stockTransfer.setOrderItems(transferItems);
////
////        return stockTransferRepository.save(stockTransfer);
////    }
//
//    public List<StockTransfer> getAllStockTransfers() {
//        return stockTransferRepository.findAll();
//    }
//
//
//
//    public PurchaseOrder getPurchaseOrderByPoNumber(String poNumber) {
//        return purchaseOrderRepository.findByPoNumber(poNumber)
//                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrder not found with poNumber: " + poNumber));
//    }
//
//    public PurchaseOrder getPurchaseOrderById(Long id) {
//        return purchaseOrderRepository.findById(id)
//                .orElseThrow(()-> new ResourceNotFoundException("PurchaseOrder not Found with id:" +id));
//    }
//
//    public List<PurchaseOrder> getBySupplierName(String supplierName) {
//        return purchaseOrderRepository.findBySupplierName(supplierName);
//
//    }
//
//    public List<PurchaseOrder> getBySiteName(String siteName) {
//        return purchaseOrderRepository.findBySiteName(siteName);
//    }
//
//    public List<PoNumberDto> getAllPurchaseOrderSummaries() {
//        return purchaseOrderRepository.findAll()
//                .stream()
//                .map(po -> new PoNumberDto(po.getPoNumber(), po.getSiteName()))
//                .collect(Collectors.toList());
//    }
//    public PurchaseOrder updatePurchaseOrderStatus(Long id, OrderItemStatus newStatus) {
//        PurchaseOrder po = purchaseOrderRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrder not found with id: " + id));
//        po.setOrderItemStatus(newStatus);
//        return purchaseOrderRepository.save(po);
//    }
//    public OrderItem updateOrderItemStatus(Long id, OrderItemStatus status) {
//        OrderItem orderItem=orderItemRepository.findById(id)
//                .orElseThrow(()-> new ResourceNotFoundException("Order iteam is not found with id: "+id));
//        orderItem.setOrderItemStatus(status);
//        return orderItemRepository.save(orderItem);
//    }
//
////    public StockTransfer updateStockTransfer(Long id, StockTransferRequest request) {
////        StockTransfer existing = stockTransferRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("StockTransfer not found"));
////
////        existing.setFromsite(request.getFromsite());
////        existing.setTosite(request.getTosite());
////        existing.setTodayDate(LocalDate.now());
////        existing.setNote(request.getNote());
////
////        // ✅ Modify the existing list instead of replacing it
////        existing.getOrderItems().clear();
////
////        for (OrderItemRequest itemRequest : request.getOrderItems()) {
////            OrderItem item = new OrderItem();
////            item.setMaterialName(itemRequest.getMaterialName());
////            item.setOrderQty(itemRequest.getOrderQty());
////            item.setUnitCost(itemRequest.getUnitCost());
////            item.setTotalCost(itemRequest.getUnitCost() * itemRequest.getOrderQty());
////            item.setStockTransfer(existing);
////            existing.getOrderItems().add(item); // ✅ Add to existing list
////        }
////
////        return stockTransferRepository.save(existing);
////    }
//
//
//
//
//    public void   deletePurchaseOrder(Long id) {
//        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + id));
//
//        // Reverse stock updates for all order items
//        for (OrderItem item : purchaseOrder.getOrderItems()) {
//            updateSiteMaterialStock(
//                    purchaseOrder.getSiteName(),
//                    item.getMaterialName(),
//                    -item.getOrderQty()  // Subtract the order quantity from stock
//            );
//        }
//
//        purchaseOrderRepository.delete(purchaseOrder);
//
//
//    }
//
//    public List<MaterialSummaryDto> getMaterialSummaryByName(String materialName) {
//        List<PurchaseOrder> allOrders = purchaseOrderRepository.findAll();
//
//        Map<String, MaterialSummaryDto> summaryMap = new HashMap<>();
//
//        for (PurchaseOrder order : allOrders) {
//            for (OrderItem item : order.getOrderItems()) {
//                if (item.getMaterialName().equalsIgnoreCase(materialName)) {
//                    String site = order.getSiteName();
//
//                    MaterialSummaryDto dto = summaryMap.getOrDefault(site, new MaterialSummaryDto());
//                    dto.setSiteName(site);
//                    dto.setMaterialName(materialName);
//                    dto.setOrderQty(dto.getOrderQty() + item.getOrderQty());
//                    dto.setRecivedQty(dto.getRecivedQty() + item.getRecivedQty());
//                    dto.setReamingQty(dto.getOrderQty() - dto.getRecivedQty());
//
//                    summaryMap.put(site, dto);
//                }
//            }
//        }
//
//        return new ArrayList<>(summaryMap.values());
//    }
//
//
//    public boolean transferMaterialBetweenSites(MaterialTransferRequest req) {
//        String material = req.getMaterialName();
//        String from = req.getFromSite();
//        String to = req.getToSite();
//        int qty = req.getTransferQty();
//
//        // Get all orders
//        List<PurchaseOrder> orders = purchaseOrderRepository.findAll();
//
//        // Calculate available quantity at source
//        int totalOrderFrom = 0;
//        int totalReceivedFrom = 0;
//
//        for (PurchaseOrder order : orders) {
//            if (order.getSiteName().equalsIgnoreCase(from)) {
//                for (OrderItem item : order.getOrderItems()) {
//                    if (item.getMaterialName().equalsIgnoreCase(material)) {
//                        totalOrderFrom += item.getOrderQty();
//                        totalReceivedFrom += item.getRecivedQty();
//                    }
//                }
//            }
//        }
//
//        int availableFrom = totalOrderFrom - totalReceivedFrom;
//        if (qty > availableFrom) return false; // Not enough to transfer
//
//        // Simulate transfer: Add dummy OrderItem to target site
//        PurchaseOrder toSiteOrder = new PurchaseOrder();
//        toSiteOrder.setPoNumber("TRANSFER-" + System.currentTimeMillis());
//        toSiteOrder.setSupplierName("Internal Transfer");
//        toSiteOrder.setSiteName(to);
//        toSiteOrder.setTodayDate(LocalDate.now());
//        toSiteOrder.setExpectDate(LocalDate.now().plusDays(0));
//        toSiteOrder.setOrderItemStatus(OrderItemStatus.DELIVERED);
//        toSiteOrder.setNote("Material transfer from " + from);
//
//        OrderItem item = new OrderItem();
//        item.setMaterialName(material);
//        item.setOrderQty(qty);
//        item.setRecivedQty(qty); // fully received
//        item.setReamingQty(0);
//        item.setUnitCost(0.0); // optional
//        item.setTotalCost(0.0);
//        item.setOrderItemStatus(OrderItemStatus.DELIVERED);
//
//        toSiteOrder.setOrderItems(List.of(item));
//
//        purchaseOrderRepository.save(toSiteOrder);
//        return true;
//    }
//
//    public List<MaterialSiteWiseDto> getRemainingByMaterial(String materialName) {
//        List<PurchaseOrder> orders = purchaseOrderRepository.findAll();
//
//        Map<String, MaterialSiteWiseDto> result = new HashMap<>();
//
//        for (PurchaseOrder order : orders) {
//            for (OrderItem item : order.getOrderItems()) {
//                if (item.getMaterialName().equalsIgnoreCase(materialName)) {
//                    String site = order.getSiteName();
//
//                    MaterialSiteWiseDto dto = result.getOrDefault(site, new MaterialSiteWiseDto());
//                    dto.setSiteName(site);
//                    dto.setMaterialName(materialName);
//                    dto.setOrderQty(dto.getOrderQty() + item.getOrderQty());
//                    dto.setRecivedQty(dto.getRecivedQty() + item.getRecivedQty());
//                    dto.setReamingQty(dto.getOrderQty() - dto.getRecivedQty());
//
//                    result.put(site, dto);
//                }
//            }
//        }
//
//        return new ArrayList<>(result.values());
//    }
//
//}
package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.*;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockTransferDto.StockTransferRequest;
import com.nagpurproperty.NagpurProperty.DTO.VehicleEntryDto.PoNumberDto;
import com.nagpurproperty.NagpurProperty.Entity.OrderItem;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.PurchaseOrder;
import com.nagpurproperty.NagpurProperty.Entity.StockTransfer;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
import com.nagpurproperty.NagpurProperty.Repository.OrderItemRepository;
import com.nagpurproperty.NagpurProperty.Service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;
    @Autowired
    private OrderItemRepository orderItemRepository;

    @PostMapping
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<PurchaseOrder> createPurchaseOrder(@RequestBody PurchaseOrderRequest request) {
        PurchaseOrder saved = purchaseOrderService.createPurchaseOrder(request);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<PurchaseOrder>> getAllPurchaseOrders() {
        return ResponseEntity.ok(purchaseOrderService.getAllPurchaseOrders());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<String> deletePurchaseOrder(@PathVariable Long id) {
        purchaseOrderService.deletePurchaseOrder(id);
        return ResponseEntity.ok("Delete PurchaseOrder Successful ....!!");
    }


    // get data by using PONumber
    @GetMapping("/poNumber/{poNumber}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<PurchaseOrder> sgetPurchaseOrderByPoNumber(@PathVariable String poNumber) {
        return ResponseEntity.ok(purchaseOrderService.getPurchaseOrderByPoNumber(poNumber));
    }
   // get api by id
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<PurchaseOrder> getPurchaseOrderById(@PathVariable Long id){
        return ResponseEntity.ok(purchaseOrderService.getPurchaseOrderById(id));

    }
    @GetMapping("/all-PoNumber")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<PoNumberDto>> getAllPurchaseOrderSummaries() {
        List<PoNumberDto> summaries = purchaseOrderService.getAllPurchaseOrderSummaries();
        return ResponseEntity.ok(summaries);
    }


    // updatePurchaseOrders Status
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<PurchaseOrder> updatePurchaseOrders(
            @PathVariable("id") Long id,
            @RequestBody PurchaseOrderRequest purchaseOrderRequest){
        PurchaseOrder purchaseOrder=purchaseOrderService.updatePurchaseOrder(id,purchaseOrderRequest);
        return ResponseEntity.ok(purchaseOrder);
    }
    @PostMapping("/updatePurchaseOrderStatus/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<PurchaseOrder> updatePurchaseOrderStatus(
            @PathVariable("id") Long id,
            @RequestBody PurchaseOrderStatusRequest request
    ) {
        PurchaseOrder updated = purchaseOrderService.updatePurchaseOrderStatus(id, request.getStatus());
        return ResponseEntity.ok(updated);
    }
    @PostMapping("/updateOrderItemStatus/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<OrderItem> updateOrderitem(
            @PathVariable("id") Long id,
            @RequestBody OrderIteamStatusUpdate orderIteamStatusUpdate
            ){
        OrderItem orderItem=purchaseOrderService.updateOrderItemStatus(id,orderIteamStatusUpdate.getStatus());
        return ResponseEntity.ok(orderItem);
    }


    // DELETE /api/order-items/{id}
    @DeleteMapping("/orderItemDelete/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<String> deleteOrderItem(@PathVariable Long id) {
        purchaseOrderService.deleteOrderItem(id);
        return ResponseEntity.ok("Order Item  ID "+id+"Delete  Successful ....!!");
    }

    @PutMapping("/update-orderItem/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<OrderItem> updateOrderItem(
            @PathVariable Long id,
            @RequestBody OrderItemUpdateRequest request
    ) {
        OrderItem updated = purchaseOrderService.updateOrderItem(id, request);
        return ResponseEntity.ok(updated);
    }
// supplier name vise get All data
    @GetMapping("/supplier/{supplierName}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<PurchaseOrder>> getBySupplierName(@PathVariable String supplierName) {
        return ResponseEntity.ok(purchaseOrderService.getBySupplierName(supplierName));
    }
// site name vise get all data
    @GetMapping("/site/{siteName}")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<PurchaseOrder>> getBySiteName(@PathVariable String siteName) {
        return ResponseEntity.ok(purchaseOrderService.getBySiteName(siteName));
    }

//    @PostMapping("/stockTransfer")
//    public ResponseEntity<StockTransfer> stockTransfer(@RequestBody StockTransferRequest request) {
//        StockTransfer saved = purchaseOrderService.stockTransfer(request);
//        return ResponseEntity.ok(saved);
//    }

    @GetMapping("/stockTransfers")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<StockTransfer>> getAllStockTransfers() {
        return ResponseEntity.ok(purchaseOrderService.getAllStockTransfers());
    }







    @PutMapping("/order-items/{id}/receive")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<OrderItem> updateRecivedIteam(@PathVariable Long id, @RequestBody RecivedItemUpdated recivedItemUpdated) {
        Optional<OrderItem> optionalItem = orderItemRepository.findById(id);

        if (!optionalItem.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        OrderItem item = optionalItem.get();

        int newReceivedQty = item.getRecivedQty() + recivedItemUpdated.getRecivedQty();
        int remainingQty = item.getOrderQty() - newReceivedQty;

        item.setRecivedQty(newReceivedQty);
        item.setReamingQty(remainingQty);
        item.setTotalCost(newReceivedQty * item.getUnitCost());

        if (item.getOrderQty() == item.getRecivedQty()) {
            item.setOrderItemStatus(OrderItemStatus.DELIVERED);
        } else if (item.getRecivedQty() > 0) {
            item.setOrderItemStatus(OrderItemStatus.IN_PROGRESS);
        } else {
            item.setOrderItemStatus(OrderItemStatus.PENDING); // Optional: if 0 received
        }

        OrderItem updated = orderItemRepository.save(item);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/material-summary")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<MaterialSummaryDto>> getMaterialSummary(@RequestParam String materialName) {
        List<MaterialSummaryDto> summary = purchaseOrderService.getMaterialSummaryByName(materialName);
        return ResponseEntity.ok(summary);
    }
    @PostMapping("/material/transfer")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<String> transferMaterial(@RequestBody MaterialTransferRequest request) {
        boolean success = purchaseOrderService.transferMaterialBetweenSites(request);
        return success ? ResponseEntity.ok("Transfer successful")
                : ResponseEntity.badRequest().body("Insufficient material at source site");
    }

    @GetMapping("/material/remaining")
    @PreAuthorize("hasAnyRole('Admin', 'Engineer','Head')")
    public ResponseEntity<List<MaterialSiteWiseDto>> getRemainingByMaterial(@RequestParam String materialName) {
        List<MaterialSiteWiseDto> result = purchaseOrderService.getRemainingByMaterial(materialName);
        return ResponseEntity.ok(result);
    }



}

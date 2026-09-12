package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.MaterialQtySummaryDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.MaterialSummaryDtos;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockTransferDto.StockTransferRequest;
import com.nagpurproperty.NagpurProperty.DTO.VehicleEntryDto.PoNumberDto;
import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import com.nagpurproperty.NagpurProperty.Entity.SiteMaterialStock;
import com.nagpurproperty.NagpurProperty.Entity.StockTransfer;
import com.nagpurproperty.NagpurProperty.Repository.DailyMaterialRepository;
import com.nagpurproperty.NagpurProperty.Service.StockTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin','Engineer','Head','SuperEngineer')")
public class StockTransferController {

    @Autowired
    private StockTransferService stockTransferService;


    @Autowired
    private DailyMaterialRepository dailyMaterialRepository;

    @PostMapping("/StockTransfer")
    public ResponseEntity<StockTransfer> createdStockTransfer(@RequestBody StockTransferRequest stockTransferRequest) {
        StockTransfer savedTransfer = stockTransferService.createdStockTransfer(stockTransferRequest);
        return ResponseEntity.ok(savedTransfer);
    }

    @GetMapping("/StockTransfer")
    public ResponseEntity<List<StockTransfer>> getAllStockTransfers() {
        List<StockTransfer> transfers = stockTransferService.getAllTransfers();
        return ResponseEntity.ok(transfers);
    }

    @GetMapping("/StockOverview")
    public ResponseEntity<List<SiteMaterialStock>> getAllStocks() {
        return ResponseEntity.ok(stockTransferService.getAllStocks());
    }

    @GetMapping("/StockOverview/{id}")
    public ResponseEntity<SiteMaterialStock> getStockById(@PathVariable Long id) {
        return ResponseEntity.ok(stockTransferService.getStockById(id));
    }


//    @GetMapping("/Site-Vise-Over-View")
//    public ResponseEntity<List<MaterialSummaryDtos>> getGroupedStockData() {
//        return ResponseEntity.ok(stockTransferService.getGroupedMaterialStocks());
//    }


    @GetMapping("/Site-Vise-Over-View")
    public List<MaterialSummaryDtos> getSummary() {
        List<DailyMaterial> list = dailyMaterialRepository.findAll();
        return stockTransferService.getMaterialSummary(list);
    }

    @GetMapping("/Transfer-material-summary/{siteName}")
    public ResponseEntity<List<MaterialQtySummaryDto>> getMaterialSummary(@PathVariable String siteName) {
        return ResponseEntity.ok(stockTransferService.getMaterialSummaryBySite(siteName));
    }



    @GetMapping("/all-PoNumber")
    public ResponseEntity<List<PoNumberDto>> getAllPurchaseOrderSummaries() {
        List<PoNumberDto> summaries = stockTransferService.getAllPurchaseOrderSummaries();
        return ResponseEntity.ok(summaries);
    }

    @GetMapping("/all-PoNumbers")
    public ResponseEntity<List<PoNumberDto>> getAllPurchaseOrderSummariess() {
        List<PoNumberDto> summaries = stockTransferService.getAllPurchaseOrderSummaries();
        return ResponseEntity.ok(summaries);
    }
}

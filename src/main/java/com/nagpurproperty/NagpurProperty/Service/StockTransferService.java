package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.MaterialQtySummaryDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.MaterialSummaryDtos;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.MeterialSummary.SiteDistributionDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockTransferDto.StockTransferRequest;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
import com.nagpurproperty.NagpurProperty.Repository.OrderItemRepository;
import com.nagpurproperty.NagpurProperty.Repository.SiteMaterialStockRepository;
import com.nagpurproperty.NagpurProperty.Repository.StockTransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StockTransferService {
    @Autowired
    private StockTransferRepository stockTransferRepository;

    @Autowired
    private OrderItemRepository orderItemRepo;

    @Autowired
    private SiteMaterialStockRepository siteMaterialStockRepository;

//
//    public StockTransfer createdStockTransfer(StockTransferRequest request) {
//        // ✅ Fetch FROM site stock
//        SiteMaterialStock fromStock = siteMaterialStockRepository
//                .findBySiteNameAndMaterialName(request.getFromsite(), request.getMaterialName())
//                .orElseThrow(() -> new IllegalArgumentException("From site stock not found for: " + request.getFromsite()));
//
//        int currentTotal = Optional.ofNullable(fromStock.getTotalReceivedQty()).orElse(0);
//
//        // 🚨 Check if transfer quantity is valid
//        if (request.getTransferQty() > currentTotal) {
//            throw new IllegalArgumentException("Transfer quantity cannot be greater than available stock (" + currentTotal + ")");
//        }
//
//
//
//        // ✅ Create transfer log
//        StockTransfer transfer = new StockTransfer();
//        transfer.setMaterialName(request.getMaterialName());
//        transfer.setFromsite(request.getFromsite());
//        transfer.setTosite(request.getTosite());
//        transfer.setTransferQty(request.getTransferQty());
//        transfer.setNote(request.getNote());
//        transfer.setTodayDate(LocalDate.now());
//        StockTransfer savedTransfer = stockTransferRepository.save(transfer);
//
//        // 🔽 Update FROM site stock
//        fromStock.setTotalReceivedQty(currentTotal - request.getTransferQty());
//        siteMaterialStockRepository.save(fromStock);
//
//        // 🔼 Update TO site stock
//        SiteMaterialStock toStock = siteMaterialStockRepository
//                .findBySiteNameAndMaterialName(request.getTosite(), request.getMaterialName())
//                .orElseGet(() -> {
//                    SiteMaterialStock newStock = new SiteMaterialStock();
//                    newStock.setSiteName(request.getTosite());
//                    newStock.setMaterialName(request.getMaterialName());
//                    newStock.setTotalOrderQuantity(0);
//                    newStock.setOrderReceivedQty(0);
//                    newStock.setTransferReceivedQty(0);
//                    newStock.setTotalReceivedQty(0);
//                    newStock.setUsedQty(0);
//                    newStock.setRemainingQty(0);
//                    return newStock;
//                });
//
//        int toTransfer = Optional.ofNullable(toStock.getTransferReceivedQty()).orElse(0);
//        toStock.setTransferReceivedQty(toTransfer + request.getTransferQty());
//
//        int toOrderReceived = Optional.ofNullable(toStock.getOrderReceivedQty()).orElse(0);
//        toStock.setTotalReceivedQty(toOrderReceived + toStock.getTransferReceivedQty());
//
//        int used = Optional.ofNullable(toStock.getUsedQty()).orElse(0);
//        int remaining = toStock.getTotalReceivedQty() - used;
//        toStock.setRemainingQty(remaining);
//
//
//        siteMaterialStockRepository.save(toStock);
//
//        return savedTransfer;
//    }

    public StockTransfer createdStockTransfer(StockTransferRequest request) {

        // ✅ Fetch FROM site stock
        SiteMaterialStock fromStock = siteMaterialStockRepository
                .findBySiteNameAndMaterialName(request.getFromsite(), request.getMaterialName())
                .orElseThrow(() -> new IllegalArgumentException("From site stock not found for: " + request.getFromsite()));

        int currentTotal = Optional.ofNullable(fromStock.getTotalReceivedQty()).orElse(0);

        // 🚨 Validate transfer quantity
        if (request.getTransferQty() > currentTotal) {
            throw new IllegalArgumentException("Transfer quantity cannot be greater than available stock (" + currentTotal + ")");
        }

        // ✅ Create transfer log
        StockTransfer transfer = new StockTransfer();
        transfer.setMaterialName(request.getMaterialName());
        transfer.setFromsite(request.getFromsite());
        transfer.setTosite(request.getTosite());
        transfer.setTransferQty(request.getTransferQty());
        transfer.setNote(request.getNote());
        transfer.setTodayDate(LocalDate.now());
        StockTransfer savedTransfer = stockTransferRepository.save(transfer);

        // 🔽 UPDATE FROM SITE STOCK (A)
        int newTotalFrom = currentTotal - request.getTransferQty();
        fromStock.setTotalReceivedQty(newTotalFrom);

        int fromUsed = Optional.ofNullable(fromStock.getUsedQty()).orElse(0);
        int fromRemaining = newTotalFrom - fromUsed;
        fromStock.setRemainingQty(fromRemaining);

        siteMaterialStockRepository.save(fromStock);

        // 🔼 UPDATE TO SITE STOCK (B)
        SiteMaterialStock toStock = siteMaterialStockRepository
                .findBySiteNameAndMaterialName(request.getTosite(), request.getMaterialName())
                .orElseGet(() -> {
                    SiteMaterialStock newStock = new SiteMaterialStock();
                    newStock.setSiteName(request.getTosite());
                    newStock.setMaterialName(request.getMaterialName());
                    newStock.setTotalOrderQuantity(0);
                    newStock.setOrderReceivedQty(0);
                    newStock.setTransferReceivedQty(0);
                    newStock.setTotalReceivedQty(0);
                    newStock.setUsedQty(0);
                    newStock.setRemainingQty(0);
                    return newStock;
                });

        // Add transferred qty to TO site
        int toTransfer = Optional.ofNullable(toStock.getTransferReceivedQty()).orElse(0)
                + request.getTransferQty();
        toStock.setTransferReceivedQty(toTransfer);

        // Recalculate total received qty
        int toOrderReceived = Optional.ofNullable(toStock.getOrderReceivedQty()).orElse(0);
        int newTotalTo = toOrderReceived + toTransfer;
        toStock.setTotalReceivedQty(newTotalTo);

        // Recalculate remaining qty for TO site
        int toUsed = Optional.ofNullable(toStock.getUsedQty()).orElse(0);
        int toRemaining = newTotalTo - toUsed;
        toStock.setRemainingQty(toRemaining);

        siteMaterialStockRepository.save(toStock);

        return savedTransfer;
    }


    public List<SiteMaterialStock> getAllStocks() {
        return  siteMaterialStockRepository.findAll();
    }

    public SiteMaterialStock getStockById(Long id) {
        return siteMaterialStockRepository.findById(id).orElseThrow(() -> new RuntimeException("Stock not found"));
    }

    public List<MaterialSummaryDtos> getGroupedMaterialStocks() {
        List<OrderItem> items = orderItemRepo.findByOrderItemStatusIn(
                List.of(OrderItemStatus.DELIVERED, OrderItemStatus.IN_PROGRESS));

        Map<String, MaterialSummaryDtos> materialMap = new HashMap<>();

        for (OrderItem item : items) {
            String materialName = item.getMaterialName();
            int receivedQty = item.getRecivedQty();

            MaterialSummaryDtos dto = materialMap.getOrDefault(materialName, new MaterialSummaryDtos());
            dto.setMaterialName(materialName);

            // Sum total order quantity (accumulated)
            int totalReceivedQty = dto.getTotalOrderQty() != null
                    ? Integer.parseInt(dto.getTotalOrderQty()) + receivedQty
                    : receivedQty;
            dto.setTotalOrderQty(String.valueOf(totalReceivedQty));

            // Add current site's quantity
            List<SiteDistributionDto> siteList = dto.getSiteDistribution() != null
                    ? dto.getSiteDistribution()
                    : new ArrayList<>();

            siteList.add(new SiteDistributionDto(
                    item.getPurchaseOrder().getSiteName(),
                    String.valueOf(receivedQty)
            ));

            dto.setSiteDistribution(siteList);
            materialMap.put(materialName, dto);
        }

        return new ArrayList<>(materialMap.values());
    }

    public List<MaterialQtySummaryDto> getMaterialSummaryBySite(String siteName) {
        List<SiteMaterialStock> stocks = siteMaterialStockRepository.findBySiteNameIgnoreCase(siteName);

        // Group by materialName and sum totalReceivedQty
        Map<String, Integer> grouped = new HashMap<>();
        for (SiteMaterialStock stock : stocks) {
            grouped.merge(stock.getMaterialName(), stock.getRemainingQty(), Integer::sum);
        }

        // Convert to DTO list
        return grouped.entrySet().stream()
                .map(entry -> new MaterialQtySummaryDto(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }

    public List<StockTransfer> getAllTransfers() {
        return stockTransferRepository.findAll();

    }

    public List<MaterialSummaryDtos> getMaterialSummary(List<DailyMaterial> dailyMaterials) {

        Map<String, MaterialSummaryDtos> materialMap = new HashMap<>();

        for (DailyMaterial dm : dailyMaterials) {

            String siteName = dm.getSiteName();

            for (DailyMaterialitem item : dm.getMaterialItems()) {

                String materialName = item.getDailyMaterialName();
                int qty = item.getMaterialQty();

                MaterialSummaryDtos summary = materialMap.get(materialName);

                if (summary == null) {
                    summary = new MaterialSummaryDtos();
                    summary.setMaterialName(materialName);
                    summary.setTotalOrderQty("0");
                    summary.setSiteDistribution(new ArrayList<>());
                    materialMap.put(materialName, summary);
                }

                int currentTotal = Integer.parseInt(summary.getTotalOrderQty());
                summary.setTotalOrderQty(String.valueOf(currentTotal + qty));

                List<SiteDistributionDto> siteList = summary.getSiteDistribution();

                Optional<SiteDistributionDto> existingSite =
                        siteList.stream()
                                .filter(s -> s.getSiteName().equals(siteName))
                                .findFirst();

                if (existingSite.isPresent()) {
                    SiteDistributionDto siteDto = existingSite.get();
                    int existingQty = Integer.parseInt(siteDto.getQuantity());
                    siteDto.setQuantity(String.valueOf(existingQty + qty));
                } else {
                    siteList.add(new SiteDistributionDto(siteName, String.valueOf(qty)));
                }
            }
        }

        return new ArrayList<>(materialMap.values());
    }
}

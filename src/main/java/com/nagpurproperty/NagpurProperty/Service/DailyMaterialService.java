package com.nagpurproperty.NagpurProperty.Service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.*;
import com.nagpurproperty.NagpurProperty.DTO.PurchaseOrderDto.StockUsedDto.UseItemRequest;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Mapper.DailyMaterialMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DailyMaterialService {

    @Autowired
    private EngineerRepository engineerRepository;
    @Autowired
    private DailyMaterialMapper dailyMaterialMapper;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private MaterialAccountRepository materialAccountRepository;

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private DailyMaterialItemRepository dailyMaterialItemRepository;

//    @Autowired
//    private  SuperEnginnerRepository superEnginnerRepository;

    @Autowired
    private SiteMaterialStockRepository siteMaterialStockRepository;


    @Autowired
    private StockUsageHistoryRepository historyRepository;

    private final static Logger log = LoggerFactory.getLogger(DailyMaterialService.class);


    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;
    
    @Autowired
    private  DailyMaterialRepository dailyMaterialRepository;

    @Autowired
    private  TaskNotificationService taskNotificationService;
    
    @Autowired
    private FirebaseStorageService firebaseStorageService;

     @Autowired
     private VendorPaymentRepository vendorPaymentRepository;




    @Transactional
    public MaterialAccountResponseDTO getMaterialAccountWithMaterials(int page, int size) {

        // Fetch paginated daily materials for response
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
        Page<DailyMaterial> materialPage = dailyMaterialRepository.findAll(pageable);

        // Fetch all materials to calculate totals
        List<DailyMaterial> allMaterials = dailyMaterialRepository.findAll();

        double totalAmount = allMaterials.stream()
                .flatMap(dm -> dm.getMaterialItems().stream())
                .mapToDouble(DailyMaterialitem::getTotal)
                .sum();

        // Fetch material account
        MaterialAccount account = materialAccountRepository
                .findFirstByOrderByMaterialAccountIdAsc()
                .orElse(new MaterialAccount());

        account.setTotalAmount(totalAmount);
        account.setBalanceAmount(totalAmount - account.getPaidAmount());
        materialAccountRepository.save(account);

        // Prepare response
        MaterialAccountResponseDTO response = new MaterialAccountResponseDTO();
      //  response.setMaterialAccountId(account.getMaterialAccountId());
        response.setTotalAmount(account.getTotalAmount());
        response.setPaidAmount(account.getPaidAmount());
        response.setBalanceAmount(account.getBalanceAmount());

        List<DailyMaterialResponseDTO> dailyMaterials = materialPage.stream().map(dm -> {
            DailyMaterialResponseDTO dto = new DailyMaterialResponseDTO();
            dto.setDailyMaterialId(dm.getDailyMaterialId());
            dto.setSiteName(dm.getSiteName());
            dto.setEngineerName(dm.getEngineerName());
            dto.setSupplierName(dm.getSupplierName());
            dto.setVehicleNo(dm.getVehicleNo());
            dto.setDate(dm.getDate());
            dto.setTime(dm.getTime());
           // dto.setVehicalImg(dm.getVehicalImg());
            dto.setVehicalImg(firebaseStorageService.attachSignedUrls(dm.getVehicalImg()));
            dto.setRemark(dm.getRemark());
            dto.setDmNo(dm.getDmNo());

            List<DailyMaterialItemDTO> items = dm.getMaterialItems().stream().map(item -> {
                DailyMaterialItemDTO itemDto = new DailyMaterialItemDTO();
                itemDto.setItemId(item.getDailyMaterialItemId());
                itemDto.setDailyMaterialName(item.getDailyMaterialName());
                itemDto.setUnit(item.getUnit());
                itemDto.setSize(item.getSize());
                itemDto.setMaterialQty(item.getMaterialQty());
                itemDto.setPrice(item.getPrice());
                itemDto.setTotal(item.getTotal());
                return itemDto;
            }).toList();

            dto.setMaterialItems(items);
            return dto;
        }).toList();

        response.setDailyMaterials(dailyMaterials);

        return response;
    }



//    public Page<DailyMaterial> getAllMaterials(int page, int size) {
//        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());
//        return dailyMaterialRepository.findAll(pageable);
//    }



    public Page<DailyMaterialResponseDTO> getEngineerMaterials(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());

        Page<DailyMaterial> materials =
                dailyMaterialRepository.findByEngineerName(username, pageable);

        return materials.map(dailyMaterialMapper::toDto);
    }


    public void deleteDailyMaterial(Long id, String currentUsername) {
        DailyMaterial material = dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Material not found"));

        boolean isAdmin = adminRepository.findByEmail(currentUsername).isPresent();
        boolean isSuperEngineer = superEnginnerRepository.findByEmail(currentUsername).isPresent();

        if (!isAdmin && !isSuperEngineer) {
            throw new AccessDeniedException("You are not authorized to delete materials");
        }

        dailyMaterialRepository.delete(material);
    }
    
    
    //old update code
    
//    @Transactional
//    public DailyMaterial updateDailyMaterial(
//            Long id,
//            DailyMaterialRequestDTO dto,
//            String currentUsername,
//            boolean isAdmin,
//            MultipartFile vehicalImg
//    ) throws IOException {
//
//        log.info("dto : "+dto);
//        log.info("id : "+id);
//        log.info("currentUsername : "+currentUsername);
//
//
//        DailyMaterial dm = dailyMaterialRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("DailyMaterial not found"));
//
//        if (dto == null && (vehicalImg == null || vehicalImg.isEmpty())) {
//            throw new IllegalArgumentException("Nothing to update");
//        }
//
//        String engineerEmail = dm.getEngineerName();
//
//        if (isAdmin && dto != null && dto.getEngineerName() != null) {
//            engineerEmail = dto.getEngineerName();
//        } else if (!isAdmin) {
//            Engineer engineer = engineerRepository.findByEmail(currentUsername)
//                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
//            engineerEmail = engineer.getEmail();
//        }
//
//        double oldMaterialTotal = dm.getMaterialItems().stream()
//                .mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0.0)
//                .sum();
//
//        if (dto != null) {
//
//            Vendor vendor = vendorRepository.findById(dto.getVendorId())
//                    .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));
//
//            dm.setSiteName(dto.getSiteName());
//            dm.setSupplierName(dto.getSupplierName());
//            dm.setVehicleNo(dto.getVehicleNo());
//            dm.setEngineerName(engineerEmail);
//            dm.setDmNo(dto.getDmNo());
//            dm.setVendor(vendor);
//
//            dm.getMaterialItems().clear();
//
//            List<DailyMaterialitem> items = dto.getMaterialItems().stream().map(i -> {
//                DailyMaterialitem item = new DailyMaterialitem();
//
//                int qty = i.getMaterialQty();
//                double price = i.getPrice() != null ? i.getPrice() : 0.0;
//
//                item.setDailyMaterialName(i.getDailyMaterialName());
//                item.setUnit(i.getUnit());
//                item.setMaterialQty(qty);
//                item.setPrice(price);
//                item.setTotal(qty * price);
//                item.setSize(i.getSize());
//                item.setDailyMaterial(dm);
//
//                return item;
//            }).toList();
//
//            dm.getMaterialItems().addAll(items);
//
//            double newMaterialTotal = items.stream()
//                    .mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0.0)
//                    .sum();
//
//            double existingTotal = vendor.getTotalAmount() != null ? vendor.getTotalAmount() : 0.0;
//            double paidAmount = vendor.getPaidAmount() != null ? vendor.getPaidAmount() : 0.0;
//
//            double adjustedTotal = existingTotal - oldMaterialTotal + newMaterialTotal;
//
//            vendor.setTotalAmount(adjustedTotal);
//            vendor.setBalanceAmount(adjustedTotal - paidAmount);
//        }
//
//        if (vehicalImg != null && !vehicalImg.isEmpty()) {
//            dm.setVehicalImg(firebaseStorageService.uploadFile(vehicalImg));
//        }
//
//        return dailyMaterialRepository.save(dm);
//    }







    public DailyMaterial getDailyMaterialById(Long id) {
        return dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Daily Material not found with ID: " + id));
    }

//-----------------------------------new api--------------

//    @Transactional
//    public DailyMaterial addDailyMaterial(
//            DailyMaterialRequestDTO dto,
//            String currentUsername,
//            boolean isAdmin,
//            MultipartFile vehicalImg) throws IOException, FirebaseMessagingException {
//
//        String engineerEmail;
//
//        if (isAdmin) {
//            engineerEmail = dto.getEngineerName() != null
//                    ? dto.getEngineerName()
//                    : "unassigned@admin";
//        } else {
//            Engineer engineer = engineerRepository.findByEmail(currentUsername)
//                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
//            engineerEmail = engineer.getEmail();
//        }
//
//        Vendor vendor = vendorRepository.findById(dto.getVendorId())
//                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));
//
//        DailyMaterial dm = new DailyMaterial();
//        dm.setSiteName(dto.getSiteName());
//        dm.setSupplierName(dto.getSupplierName());
//        dm.setVehicleNo(dto.getVehicleNo());
//        dm.setEngineerName(engineerEmail);
//        dm.setDmNo(dto.getDmNo());
//        dm.setDate(LocalDate.now());
//        dm.setTime(LocalTime.now());
//        dm.setVendor(vendor);
//
//        if (vehicalImg != null && !vehicalImg.isEmpty()) {
//            dm.setVehicalImg(firebaseStorageService.uploadFile(vehicalImg));
//        }
//
//        // ---------------------- NULL-SAFE MATERIAL ITEMS ----------------------
//        List<DailyMaterialitem> items = dto.getMaterialItems().stream().map(i -> {
//            DailyMaterialitem item = new DailyMaterialitem();
//
//            item.setDailyMaterialName(i.getDailyMaterialName());
//            item.setUnit(i.getUnit());
//
//            int qty = i.getMaterialQty() != 0 ? i.getMaterialQty() : 0;
//            double price = i.getPrice() != null ? i.getPrice() : 0.0;
//
//            item.setMaterialQty(qty);
//            item.setPrice(price);
//            item.setTotal(qty * price);
//            item.setSize(i.getSize());
//            item.setDailyMaterial(dm);
//
//            return item;
//        }).toList();
//
//        dm.setMaterialItems(items);
//
//        // ---------------------- CALCULATE TOTAL ----------------------
//        double materialTotal = items.stream()
//                .mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0.0)
//                .sum();
//
//        double existingTotal = vendor.getTotalAmount() != null ? vendor.getTotalAmount() : 0.0;
//        double paidAmount    = vendor.getPaidAmount() != null ? vendor.getPaidAmount() : 0.0;
//
//        double newTotal = existingTotal + materialTotal;
//
//        vendor.setTotalAmount(newTotal);
//        vendor.setBalanceAmount(newTotal - paidAmount);
//
//        vendor.getDailyMaterials().add(dm);
//
//        DailyMaterial savedMaterial = dailyMaterialRepository.save(dm);
//
//        // ---------------------- NOTIFICATIONS ----------------------
//        List<SuperEnginner> superEngineers = superEnginnerRepository.findAll();
//
//        for (SuperEnginner s : superEngineers) {
//            String message =
//                    "Daily Material Recorded\n" +
//                            "Vendor: " + vendor.getVendorName() + "\n" +
//                            "Site: " + dto.getSiteName() + "\n" +
//                            "Engineer: " + engineerEmail + "\n" +
//                            "Amount: ₹" + materialTotal;
//
//            taskNotificationService.sendNotificationToUser(
//                    s.getId(),
//                    "SuperEngineer",
//                    "Material Delivery",
//                    message,
//                    LocalDateTime.now(),
//                    null
//            );
//        }
//
//        return savedMaterial;
//    }
//
//

    @Transactional
    public DailyMaterial addDailyMaterial(
            DailyMaterialRequestDTO dto,
            String currentUsername,
            boolean isAdmin,
            MultipartFile vehicalImg) throws IOException, FirebaseMessagingException {

        String engineerEmail;

        if (isAdmin) {
            engineerEmail = dto.getEngineerName() != null
                    ? dto.getEngineerName()
                    : "unassigned@admin";
        } else {
            Engineer engineer = engineerRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
            engineerEmail = engineer.getEmail();
        }

        Vendor vendor = vendorRepository.findById(dto.getVendorId())
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));

        DailyMaterial dm = new DailyMaterial();
        dm.setSiteName(dto.getSiteName());
        dm.setSupplierName(dto.getSupplierName());
        dm.setVehicleNo(dto.getVehicleNo());
        dm.setEngineerName(engineerEmail);
        dm.setDmNo(dto.getDmNo());
        dm.setDate(LocalDate.now());
        dm.setTime(LocalTime.now());
        dm.setVendor(vendor);

        if (vehicalImg != null && !vehicalImg.isEmpty()) {
            dm.setVehicalImg(firebaseStorageService.uploadFile(vehicalImg));
        }

        // ---------------------- MATERIAL ITEMS ----------------------
        List<DailyMaterialitem> items = dto.getMaterialItems().stream().map(i -> {
            DailyMaterialitem item = new DailyMaterialitem();

            item.setDailyMaterialName(i.getDailyMaterialName());
            item.setUnit(i.getUnit());

            int qty = i.getMaterialQty() != 0 ? i.getMaterialQty() : 0;
            double price = i.getPrice() != null ? i.getPrice() : 0.0;

            item.setMaterialQty(qty);
            item.setPrice(price);
            item.setTotal(qty * price);
            item.setSize(i.getSize());
            item.setDailyMaterial(dm);
            item.setType(i.getType());
            item.setWrongitem(i.isWrongitem());

            return item;
        }).toList();

        dm.setMaterialItems(items);

        // ====================== 🔥 STOCK UPDATE LOGIC ======================
        for (DailyMaterialitem item : items) {

            String siteName = dm.getSiteName();
            String materialName = item.getDailyMaterialName();
            int qty = item.getMaterialQty();

            SiteMaterialStock stock = siteMaterialStockRepository
                    .findBySiteNameAndMaterialName(siteName, materialName)
                    .orElse(null);

            if (stock == null) {
                // CREATE NEW STOCK
                stock = new SiteMaterialStock();
                stock.setSiteName(siteName);
                stock.setMaterialName(materialName);

                stock.setTotalQty(qty);
                stock.setRemainingQty(qty);

                stock.setTransferQty(0);
                stock.setTransferReceivedQty(0);
                stock.setUsedQty(0);

            } else {
                // UPDATE EXISTING STOCK
                stock.setTotalQty(
                        stock.getTotalQty() + qty
                );

                stock.setRemainingQty(
                        stock.getRemainingQty() + qty
                );
            }

            siteMaterialStockRepository.save(stock);
        }
        // ====================== END STOCK LOGIC ======================

        // ---------------------- CALCULATE TOTAL ----------------------
        double materialTotal = items.stream()
                .mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0.0)
                .sum();

        double existingTotal = vendor.getTotalAmount() != null ? vendor.getTotalAmount() : 0.0;
        double paidAmount    = vendor.getPaidAmount() != null ? vendor.getPaidAmount() : 0.0;

        double newTotal = existingTotal + materialTotal;

        vendor.setTotalAmount(newTotal);
        vendor.setBalanceAmount(newTotal - paidAmount);

        vendor.getDailyMaterials().add(dm);

        DailyMaterial savedMaterial = dailyMaterialRepository.save(dm);

        // ---------------------- NOTIFICATIONS ----------------------
        List<SuperEnginner> superEngineers = superEnginnerRepository.findAll();

        for (SuperEnginner s : superEngineers) {
            String message =
                    "Daily Material Recorded\n" +
                            "Vendor: " + vendor.getVendorName() + "\n" +
                            "Site: " + dto.getSiteName() + "\n" +
                            "Engineer: " + engineerEmail + "\n" +
                            "Amount: ₹" + materialTotal;

            taskNotificationService.sendNotificationToUser(
                    s.getId(),
                    "SuperEngineer",
                    "Material Delivery",
                    message,
                    LocalDateTime.now(),
                    null
            );
        }

        return savedMaterial;
    }

    public VendorMaterialResponseDTO getVendorWithMaterials(Long vendorId,String siteName) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));

        VendorMaterialResponseDTO response = new VendorMaterialResponseDTO();
        response.setVendorId(vendor.getId());
        response.setVendorName(vendor.getVendorName());
        response.setTotalAmount(vendor.getTotalAmount());
        response.setPaidAmount(vendor.getPaidAmount());
        response.setBalanceAmount(vendor.getBalanceAmount());

        List<DailyMaterialResponseDTO> dailyMaterials = vendor.getDailyMaterials().stream()
                .filter(dm-> siteName== null || siteName.equals(dm.getSiteName()))
                .map(this::mapToDailyMaterialResponseDTO)
                .toList();

        response.setDailyMaterials(dailyMaterials);


        return response;
    }

    @Transactional
    public List<DailyMaterialitem> updateMultipleItemPrices(
            BulkMaterialItemPriceUpdateDTO dto) {

        if (dto.getItems() == null || dto.getItems().isEmpty()) {
            throw new IllegalArgumentException("Item list cannot be empty");
        }

        Map<Long, Double> priceMap = dto.getItems().stream()
                .collect(Collectors.toMap(
                        UpdateDailyMaterialPriceDTO::getItemId,
                        UpdateDailyMaterialPriceDTO::getPrice
                ));

        List<DailyMaterialitem> items =
                dailyMaterialItemRepository.findAllById(priceMap.keySet());

        if (items.size() != priceMap.size()) {
            throw new EntityNotFoundException("Some material items not found");
        }

        Vendor vendor = items.get(0)
                .getDailyMaterial()
                .getVendor();

        double vendorTotal = vendor.getTotalAmount() == null ? 0.0 : vendor.getTotalAmount();
        double vendorPaid  = vendor.getPaidAmount() == null ? 0.0 : vendor.getPaidAmount();

        double totalDifference = 0.0;

        for (DailyMaterialitem item : items) {

            Double newPrice = priceMap.get(item.getDailyMaterialItemId());
            if (newPrice == null) continue;

            double oldTotal = item.getTotal() == null ? 0.0 : item.getTotal();
            double newTotal = item.getMaterialQty() * newPrice;

            item.setPrice(newPrice);
            item.setTotal(newTotal);

            totalDifference += (newTotal - oldTotal);
        }

        vendor.setTotalAmount(vendorTotal + totalDifference);
        vendor.setBalanceAmount((vendorTotal + totalDifference) - vendorPaid);

        dailyMaterialItemRepository.saveAll(items);

        return items;
    }

    @Transactional
    public DailyMaterial updateDailyMaterial(
            Long id,
            DailyMaterialRequestDTO dto,
            String currentUsername,
            String role,
            MultipartFile vehicalImg
    ) throws IOException {

        log.info("dto : " + dto);
        log.info("id : " + id);
        log.info("currentUsername : " + currentUsername);
        log.info("role : " + role);

        DailyMaterial dm = dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DailyMaterial not found"));

        if (dto == null && (vehicalImg == null || vehicalImg.isEmpty())) {
            throw new IllegalArgumentException("Nothing to update");
        }

        boolean canOverrideEngineer = role.equals("ROLE_Admin")
                || role.equals("ROLE_SuperAdmin")
                || role.equals("ROLE_SuperEngineer");

        String engineerEmail = dm.getEngineerName();

        if (canOverrideEngineer && dto != null && dto.getEngineerName() != null) {
            engineerEmail = dto.getEngineerName();
        } else if (!canOverrideEngineer) {
            Engineer engineer = engineerRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
            engineerEmail = engineer.getEmail();
        }

        double oldMaterialTotal = dm.getMaterialItems().stream()
                .mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0.0)
                .sum();

        if (dto != null) {

            Vendor vendor = vendorRepository.findById(dto.getVendorId())
                    .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));

            dm.setSiteName(dto.getSiteName());
            dm.setSupplierName(dto.getSupplierName());
            dm.setVehicleNo(dto.getVehicleNo());
            dm.setEngineerName(engineerEmail);
            dm.setDmNo(dto.getDmNo());
            dm.setVendor(vendor);

            dm.getMaterialItems().clear();

            List<DailyMaterialitem> items = dto.getMaterialItems().stream().map(i -> {
                DailyMaterialitem item = new DailyMaterialitem();

                int qty = i.getMaterialQty();
                double price = i.getPrice() != null ? i.getPrice() : 0.0;

                item.setDailyMaterialName(i.getDailyMaterialName());
                item.setUnit(i.getUnit());
                item.setMaterialQty(qty);
                item.setPrice(price);
                item.setTotal(qty * price);
                item.setSize(i.getSize());
                item.setDailyMaterial(dm);
                item.setType(i.getType());
                item.setWrongitem(i.isWrongitem());

                return item;
            }).toList();

            dm.getMaterialItems().addAll(items);

            double newMaterialTotal = items.stream()
                    .mapToDouble(i -> i.getTotal() != null ? i.getTotal() : 0.0)
                    .sum();

            double existingTotal = vendor.getTotalAmount() != null ? vendor.getTotalAmount() : 0.0;
            double paidAmount = vendor.getPaidAmount() != null ? vendor.getPaidAmount() : 0.0;

            double adjustedTotal = existingTotal - oldMaterialTotal + newMaterialTotal;

            vendor.setTotalAmount(adjustedTotal);
            vendor.setBalanceAmount(adjustedTotal - paidAmount);
        }

        if (vehicalImg != null && !vehicalImg.isEmpty()) {
            dm.setVehicalImg(firebaseStorageService.uploadFile(vehicalImg));
        }

        return dailyMaterialRepository.save(dm);
    }



    public String useStock(UseItemRequest request) {

        Optional<SiteMaterialStock> optionalStock =
                siteMaterialStockRepository
                        .findBySiteNameAndMaterialName(request.getSiteName(), request.getMaterialName());

        if (optionalStock.isEmpty()) {
            return "No stock found for site and material.";
        }

        SiteMaterialStock stock = optionalStock.get();

        int totalQty = Optional.ofNullable(stock.getTotalQty()).orElse(0);
        int transferQty = Optional.ofNullable(stock.getTransferReceivedQty()).orElse(0);

        int totalAvailable = totalQty + transferQty;

        int usedQty = request.getUsedQty();

        if (usedQty > (totalAvailable - stock.getUsedQty())) {
            return "Insufficient stock available.";
        }

        int currentUsed = Optional.ofNullable(stock.getUsedQty()).orElse(0);
        stock.setUsedQty(currentUsed + usedQty);

        int remaining = totalAvailable - stock.getUsedQty();
        stock.setRemainingQty(Math.max(remaining, 0));

        siteMaterialStockRepository.save(stock);

        StockUsageHistory history = new StockUsageHistory();
        history.setSiteName(request.getSiteName());
        history.setMaterialName(request.getMaterialName());
        history.setUsedQty(usedQty);
        history.setUsedFor(request.getUsedFor());
        history.setUsedAt(LocalDateTime.now());

        historyRepository.save(history);

        return "Stock usage recorded successfully.";
    }

    private DailyMaterialResponseDTO mapToDailyMaterialResponseDTO(DailyMaterial dm) {
        DailyMaterialResponseDTO dmDto = new DailyMaterialResponseDTO();
        dmDto.setDailyMaterialId(dm.getDailyMaterialId());
        dmDto.setSiteName(dm.getSiteName());
        dmDto.setEngineerName(dm.getEngineerName());
        dmDto.setSupplierName(dm.getSupplierName());
        dmDto.setVehicleNo(dm.getVehicleNo());
        dmDto.setDate(dm.getDate());
        dmDto.setTime(dm.getTime());
       // dmDto.setVehicalImg(dm.getVehicalImg());
        dmDto.setVehicalImg(firebaseStorageService.attachSignedUrls(dm.getVehicalImg()));
        dmDto.setRemark(dm.getRemark());
        dmDto.setDmNo(dm.getDmNo());
        dmDto.setMaterialItems(
                dm.getMaterialItems().stream()
                        .map(this::mapToMaterialItemDTO)
                        .toList()
        );
        return dmDto;
    }

    private DailyMaterialItemDTO mapToMaterialItemDTO(DailyMaterialitem item) {
        DailyMaterialItemDTO itemDto = new DailyMaterialItemDTO();
        itemDto.setItemId(item.getDailyMaterialItemId());
        itemDto.setDailyMaterialName(item.getDailyMaterialName());
        itemDto.setUnit(item.getUnit());
        itemDto.setSize(item.getSize());
        itemDto.setMaterialQty(item.getMaterialQty());
        itemDto.setPrice(item.getPrice());
        itemDto.setTotal(item.getMaterialQty() * item.getPrice());
        itemDto.setType(item.getType());
        itemDto.setWrongitem(item.getWrongitem());
        return itemDto;
    }

//    public SiteWiseVendorSummaryDTO getVendorSiteWiseSummary(
//            Long vendorId,
//            String siteName) {
//
//        Vendor vendor = vendorRepository.findById(vendorId)
//                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));
//
//        List<DailyMaterial> filteredMaterials = vendor.getDailyMaterials()
//                .stream()
//                .filter(dm ->
//                        siteName == null ||
//                                siteName.equalsIgnoreCase(dm.getSiteName()))
//                .toList();
//
//        double totalAmount = filteredMaterials.stream()
//                .flatMap(dm -> dm.getMaterialItems().stream())
//                .mapToDouble(item ->
//                        item.getTotal() != null ? item.getTotal() : 0)
//                .sum();
//
//        double paidAmount = vendor.getVendorPayments()
//                .stream()
//                .filter(vp ->
//                        siteName == null ||
//                                siteName.equalsIgnoreCase(vp.getSiteName()))
//                .mapToDouble(vp ->
//                        vp.getAmount() != null ? vp.getAmount() : 0)
//                .sum();
//
//        double balanceAmount = totalAmount - paidAmount;
//
//        SiteWiseVendorSummaryDTO response =
//                new SiteWiseVendorSummaryDTO();
//
//        response.setSiteName(siteName);
//        response.setTotalAmount(totalAmount);
//        response.setPaidAmount(paidAmount);
//        response.setBalanceAmount(balanceAmount);
//
//        List<DailyMaterialResponseDTO> materialResponses =
//                filteredMaterials.stream()
//                        .map(this::mapToDailyMaterialResponseDTO)
//                        .toList();
//
//        response.setDailyMaterials(materialResponses);
//
//        return response;
//    }


    public SiteWiseVendorSummaryDTO getVendorSiteWiseSummary(
            Long vendorId,
            String siteName,
            int page,
            int size) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Vendor not found"));

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").descending()
        );

        Page<DailyMaterial> materialPage =
                dailyMaterialRepository.findVendorSiteWiseMaterials(
                        vendorId,
                        siteName,
                        pageable
                );

        List<DailyMaterial> filteredMaterials =
                materialPage.getContent();

        double totalAmount = filteredMaterials.stream()
                .flatMap(dm -> dm.getMaterialItems().stream())
                .mapToDouble(item ->
                        item.getTotal() != null
                                ? item.getTotal()
                                : 0)
                .sum();

        double paidAmount = 0.0;

        if (vendor.getVendorPayments() != null) {

            paidAmount = vendor.getVendorPayments()
                    .stream()
                    .filter(vp ->
                            siteName == null ||
                                    siteName.equalsIgnoreCase(vp.getSiteName()))
                    .mapToDouble(vp ->
                            vp.getAmount() != null
                                    ? vp.getAmount()
                                    : 0)
                    .sum();
        }

        double balanceAmount = totalAmount - paidAmount;

        List<DailyMaterialResponseDTO> materialResponses =
                filteredMaterials.stream()
                        .map(this::mapToDailyMaterialResponseDTO)
                        .toList();

        SiteWiseVendorSummaryDTO response =
                new SiteWiseVendorSummaryDTO();
//
//        response.setVendorId(vendor.getId());
//        response.setVendorName(vendor.getVendorName());

        response.setSiteName(siteName);

        response.setTotalAmount(totalAmount);
        response.setPaidAmount(paidAmount);
        response.setBalanceAmount(balanceAmount);

        response.setDailyMaterials(materialResponses);

        return response;
    }
}
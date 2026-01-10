package com.nagpurproperty.NagpurProperty.Service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DailyMaterialDto.*;
import com.nagpurproperty.NagpurProperty.DTO.VendorDto.VendorMaterialResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Mapper.DailyMaterialMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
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


    @Autowired
    private SuperEnginnerRepository superEnginnerRepository;
    private final DailyMaterialRepository dailyMaterialRepository;
    private final FileService fileService;
    private final TaskNotificationService taskNotificationService;

    public DailyMaterialService(DailyMaterialRepository dailyMaterialRepository, FileService fileService,TaskNotificationService taskNotificationService) {
        this.dailyMaterialRepository = dailyMaterialRepository;
        this.fileService = fileService;
        this.taskNotificationService=taskNotificationService;
    }




//    public DailyMaterial addDailyMaterial(
//            DailyMaterialRequestDTO dto,
//            String currentUsername,
//            boolean isAdmin,
//            MultipartFile vehicalImg) throws IOException, FirebaseMessagingException {
//
//        String engineerEmail;
//
//        if (isAdmin) {
//            engineerEmail = dto.getEngineerName() != null ? dto.getEngineerName() : "unassigned@admin";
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
//            dm.setVehicalImg(fileService.uploadFile(vehicalImg));
//        }
//
//        List<DailyMaterialitem> items = dto.getMaterialItems().stream().map(i -> {
//            DailyMaterialitem item = new DailyMaterialitem();
//            item.setDailyMaterialName(i.getDailyMaterialName());
//            item.setUnit(i.getUnit());
//            item.setMaterialQty(i.getMaterialQty());
//            item.setPrice(i.getPrice());
//            item.setTotal(i.getMaterialQty() * i.getPrice());
//            item.setDailyMaterial(dm);
//            return item;
//        }).toList();
//
//        dm.setMaterialItems(items);
//
//        double materialTotal = items.stream()
//                .mapToDouble(DailyMaterialitem::getTotal)
//                .sum();
//
//        double existingTotal = vendor.getTotalAmount() == null ? 0.0 : vendor.getTotalAmount();
//        double paidAmount    = vendor.getPaidAmount() == null ? 0.0 : vendor.getPaidAmount();
//
//        double newTotal = existingTotal + materialTotal;
//
//        vendor.setTotalAmount(newTotal);
//        vendor.setBalanceAmount(newTotal - paidAmount);
//
//        vendor.getDailyMaterials().add(dm);
//
//        return dailyMaterialRepository.save(dm);
//
//    }






//    public DailyMaterial addDailyMaterial(
//            DailyMaterialRequestDTO dto,
//            String currentUsername,
//            boolean isAdmin,
//            MultipartFile vehicalImg) throws FirebaseMessagingException, IOException {
//
//        String engineerEmailToSave;
//
//        if (isAdmin) {
//            if (dto.getEngineerName() != null && !dto.getEngineerName().isBlank()) {
//                engineerEmailToSave = dto.getEngineerName();
//            } else {
//                engineerEmailToSave = "unassigned@admin";
//            }
//        } else {
//            Engineer engineer = engineerRepository.findByEmail(currentUsername)
//                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
//
//            engineerEmailToSave = engineer.getEmail();   // FIX: store email
//        }
//
//        DailyMaterial dl = new DailyMaterial();
//        dl.setVehicleNo(dto.getVehicleNo());
//        dl.setSiteName(dto.getSiteName());
//        dl.setSupplierName(dto.getSupplierName());
//        dl.setEngineerName(engineerEmailToSave);      // FIXED
//        dl.setRemark(dto.getRemark());
//        dl.setDate(LocalDate.now());
//        dl.setTime(LocalTime.now());
//        dl.setDmNo(dto.getDmNo());
//
//        if (vehicalImg != null && !vehicalImg.isEmpty()) {
//            String uploadedUrl = fileService.uploadFile(vehicalImg);
//            dl.setVehicalImg(uploadedUrl);
//        }
//
//        dl.setMaterialItems(
//                dto.getMaterialItems().stream().map(i -> {
//                    DailyMaterialitem item = new DailyMaterialitem();
//                    item.setDailyMaterialName(i.getDailyMaterialName());
//                    item.setUnit(i.getUnit());
//                    item.setMaterialQty(i.getMaterialQty());
//                    item.setSize(i.getSize());
//                    item.setPrice(i.getPrice());
//                    item.setTotal(item.getMaterialQty()*item.getPrice());
//                    item.setDailyMaterial(dl);
//                    return item;
//                }).collect(Collectors.toList())
//        );
//
//        // notify super engineers
//        List<SuperEnginner> superEngineers = superEnginnerRepository.findAll();
//        for (SuperEnginner s : superEngineers) {
//            String message =
//                    "Daily Material recorded.\n" +
//                            "Site: " + dto.getSiteName() + "\n" +
//                            "Engineer Email: " + engineerEmailToSave;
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
//        return dailyMaterialRepository.save(dl);
//    }

//
//    @Transactional
//    public MaterialAccountResponseDTO addDailyMaterial(
//            DailyMaterialRequestDTO dto,
//            String currentUsername,
//            boolean isAdmin,
//            MultipartFile vehicalImg
//    ) throws FirebaseMessagingException, IOException {
//
//        String engineerEmailToSave;
//
//        if (isAdmin) {
//            engineerEmailToSave =
//                    (dto.getEngineerName() != null && !dto.getEngineerName().isBlank())
//                            ? dto.getEngineerName()
//                            : "unassigned@admin";
//        } else {
//            Engineer engineer = engineerRepository.findByEmail(currentUsername)
//                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
//            engineerEmailToSave = engineer.getEmail();
//        }
//
//        /* -------- DailyMaterial -------- */
//
//        DailyMaterial dm = new DailyMaterial();
//        dm.setVehicleNo(dto.getVehicleNo());
//        dm.setSiteName(dto.getSiteName());
//        dm.setSupplierName(dto.getSupplierName());
//        dm.setEngineerName(engineerEmailToSave);
//        dm.setRemark(dto.getRemark());
//        dm.setDate(LocalDate.now());
//        dm.setTime(LocalTime.now());
//        dm.setDmNo(dto.getDmNo());
//
//        if (vehicalImg != null && !vehicalImg.isEmpty()) {
//            dm.setVehicalImg(fileService.uploadFile(vehicalImg));
//        }
//
//        List<DailyMaterialitem> items = dto.getMaterialItems().stream().map(i -> {
//            DailyMaterialitem item = new DailyMaterialitem();
//            item.setDailyMaterialName(i.getDailyMaterialName());
//            item.setUnit(i.getUnit());
//            item.setSize(i.getSize());
//            item.setMaterialQty(i.getMaterialQty());
//            item.setPrice(i.getPrice());
//            item.setTotal(i.getMaterialQty() * i.getPrice());
//            item.setDailyMaterial(dm);
//            return item;
//        }).toList();
//
//        dm.setMaterialItems(items);
//
//        double entryTotal = items.stream()
//                .mapToDouble(DailyMaterialitem::getTotal)
//                .sum();
//
////        dm.setTotalAmount(entryTotal);
////        dm.setPaidAmount(0.0);
////        dm.setBalanceAmount(entryTotal);
//
//        /* -------- MaterialAccount -------- */
//
////        MaterialAccount account = materialAccountRepository
////                .findFirstByOrderByMaterialAccountIdAsc()
////                .orElseGet(() -> materialAccountRepository.save(new MaterialAccount()));
////
////        dm.setMaterialAccount(account);
////        dailyMaterialRepository.save(dm);
////
////        // ✅ FIXED TOTAL CALCULATION
////        account.setTotalAmount(account.getTotalAmount() + dm.getMaterialAccount().getTotalAmount());
////        account.setPaidAmount(account.getPaidAmount() + dm.getMaterialAccount().getPaidAmount());
////        account.setBalanceAmount(account.getTotalAmount() - account.getPaidAmount());
////
////        materialAccountRepository.save(account);
//
//        MaterialAccount account = materialAccountRepository
//                .findByVendorName(dto.getSupplierName())
//                .orElseGet(() -> {
//                    MaterialAccount acc = new MaterialAccount();
//                    acc.setVendorName(dto.getSupplierName());
//                    acc.setTotalAmount(0.0);
//                    acc.setPaidAmount(0.0);
//                    acc.setBalanceAmount(0.0);
//                    return materialAccountRepository.save(acc);
//                });
//
//        dm.setMaterialAccount(account);
//        dailyMaterialRepository.save(dm);
//
//        /* ✅ Correct Total Calculation */
//        account.setTotalAmount(account.getTotalAmount() + entryTotal);
//        account.setBalanceAmount(account.getTotalAmount() - account.getPaidAmount());
//
//        materialAccountRepository.save(account);
//
//        /* -------- Notification -------- */
//
//        for (SuperEnginner s : superEnginnerRepository.findAll()) {
//            taskNotificationService.sendNotificationToUser(
//                    s.getId(),
//                    "SuperEngineer",
//                    "Material Delivery",
//                    "Daily Material recorded\nSite: " + dto.getSiteName(),
//                    LocalDateTime.now(),
//                    null
//            );
//        }
//
//        return mapToMaterialAccountResponse(account);
//    }
//    private MaterialAccountResponseDTO mapToMaterialAccountResponse(MaterialAccount account) {
//
//        MaterialAccountResponseDTO response = new MaterialAccountResponseDTO();
//        response.setMaterialAccountId(account.getMaterialAccountId());
//        response.setTotalAmount(account.getTotalAmount());
//        response.setPaidAmount(account.getPaidAmount());
//        response.setBalanceAmount(account.getBalanceAmount());
//
//        List<DailyMaterialResponseDTO> dailyMaterials =
//                account.getDailyMaterials().stream().map(dm -> {
//
//                    DailyMaterialResponseDTO dmDto = new DailyMaterialResponseDTO();
//                    dmDto.setDailyMaterialId(dm.getDailyMaterialId());
//                    dmDto.setSiteName(dm.getSiteName());
//                    dmDto.setEngineerName(dm.getEngineerName());
//                    dmDto.setSupplierName(dm.getSupplierName());
//                    dmDto.setVehicleNo(dm.getVehicleNo());
//                    dmDto.setDate(dm.getDate());
//                    dmDto.setTime(dm.getTime());
//                    dmDto.setVehicalImg(dm.getVehicalImg());
//                    dmDto.setRemark(dm.getRemark());
//
//                    List<DailyMaterialItemDTO> items =
//                            dm.getMaterialItems().stream().map(item -> {
//                                DailyMaterialItemDTO itemDto = new DailyMaterialItemDTO();
//                                itemDto.setDailyMaterialName(item.getDailyMaterialName());
//                                itemDto.setUnit(item.getUnit());
//                                itemDto.setSize(item.getSize());
//                                itemDto.setMaterialQty(item.getMaterialQty());
//                                itemDto.setPrice(item.getPrice());
//                                itemDto.setTotal(item.getTotal());
//                                return itemDto;
//                            }).toList();
//
//                    dmDto.setMaterialItems(items);
//                    return dmDto;
//
//                }).toList();
//
//        response.setDailyMaterials(dailyMaterials);
//        return response;
//    }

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
            dto.setVehicalImg(dm.getVehicalImg());
            dto.setRemark(dm.getRemark());
            dto.setDmNo(dm.getDmNo());

            List<DailyMaterialItemDTO> items = dm.getMaterialItems().stream().map(item -> {
                DailyMaterialItemDTO itemDto = new DailyMaterialItemDTO();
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
    @Transactional
    public DailyMaterial updateDailyMaterial(
            Long id,
            DailyMaterialRequestDTO dto,
            String currentUsername,
            boolean isAdmin,
            MultipartFile vehicalImg
    ) throws IOException {

        DailyMaterial dm = dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("DailyMaterial not found"));

        if (dto == null && (vehicalImg == null || vehicalImg.isEmpty())) {
            throw new IllegalArgumentException("Nothing to update");
        }

        String engineerEmail = dm.getEngineerName();

        if (isAdmin && dto != null && dto.getEngineerName() != null) {
            engineerEmail = dto.getEngineerName();
        } else if (!isAdmin) {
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
            dm.setVehicalImg(fileService.uploadFile(vehicalImg));
        }

        return dailyMaterialRepository.save(dm);
    }




//    public DailyMaterial updateDailyMaterial(Long id, DailyMaterialRequestDTO dto, String currentUsername, boolean isAdmin, MultipartFile vehicalImg) {
//
//        DailyMaterial existing = dailyMaterialRepository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Daily Material not found with ID: " + id));
//
//        String engineerNameToSave;
//
//        if (isAdmin) {
//            if (dto.getEngineerName() != null && !dto.getEngineerName().isBlank()) {
//                engineerNameToSave = dto.getEngineerName();
//            } else {
//                engineerNameToSave = existing.getEngineerName(); // keep existing if not provided
//            }
//        } else {
//            Engineer engineer = (Engineer) engineerRepository.findByEmail(currentUsername)
//                    .orElseThrow(() -> new EntityNotFoundException("Engineer not found"));
//            engineerNameToSave = engineer.getName();
//        }
//
//        existing.setVehicleNo(dto.getVehicleNo());
//        existing.setSiteName(dto.getSiteName());
//        existing.setSupplierName(dto.getSupplierName());
//        existing.setEngineerName(engineerNameToSave);
//        existing.setRemark(dto.getRemark());
//        existing.setDate(LocalDate.now());
//        existing.setTime(LocalTime.now());
//
//        try {
//            if (vehicalImg != null && !vehicalImg.isEmpty()) {
//                String uploadedUrl = fileService.uploadFile(vehicalImg);
//                existing.setVehicalImg(uploadedUrl);
//            }
//        } catch (Exception e) {
//            throw new RuntimeException("Vehicle image upload failed: " + e.getMessage());
//        }
//
//        // Remove old items and add updated ones
//        existing.getMaterialItems().clear();
//        List<DailyMaterialitem> updatedItems = dto.getMaterialItems().stream().map(i -> {
//            DailyMaterialitem item = new DailyMaterialitem();
//            item.setDailyMaterialName(i.getDailyMaterialName());
//            item.setMaterialQty(i.getMaterialQty());
//            item.setUnit(i.getUnit());
//            item.setDailyMaterial(existing);
//            return item;
//        }).collect(Collectors.toList());
//        existing.getMaterialItems().addAll(updatedItems);
//
//        return dailyMaterialRepository.save(existing);
//    }


    public DailyMaterial getDailyMaterialById(Long id) {
        return dailyMaterialRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Daily Material not found with ID: " + id));
    }

//-----------------------------------new api--------------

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
            dm.setVehicalImg(fileService.uploadFile(vehicalImg));
        }

        // ---------------------- NULL-SAFE MATERIAL ITEMS ----------------------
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

            return item;
        }).toList();

        dm.setMaterialItems(items);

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





    public VendorMaterialResponseDTO getVendorWithMaterials(Long vendorId) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new EntityNotFoundException("Vendor not found"));

        VendorMaterialResponseDTO response = new VendorMaterialResponseDTO();
        response.setVendorId(vendor.getId());
        response.setVendorName(vendor.getVendorName());
        response.setTotalAmount(vendor.getTotalAmount());
        response.setPaidAmount(vendor.getPaidAmount());
        response.setBalanceAmount(vendor.getBalanceAmount());

        response.setDailyMaterials(
                vendor.getDailyMaterials().stream().map(dm -> {

                    DailyMaterialResponseDTO dmDto = new DailyMaterialResponseDTO();
                    dmDto.setDailyMaterialId(dm.getDailyMaterialId());
                    dmDto.setSiteName(dm.getSiteName());
                    dmDto.setEngineerName(dm.getEngineerName());
                    dmDto.setSupplierName(dm.getSupplierName());
                    dmDto.setVehicleNo(dm.getVehicleNo());
                    dmDto.setDate(dm.getDate());
                    dmDto.setTime(dm.getTime());
                    dmDto.setVehicalImg(dm.getVehicalImg());
                    dmDto.setRemark(dm.getRemark());
                    dmDto.setDmNo(dm.getDmNo());

                    dmDto.setMaterialItems(
                            dm.getMaterialItems().stream().map(item -> {
                                DailyMaterialItemDTO itemDto = new DailyMaterialItemDTO();
                                itemDto.setItemId(item.getDailyMaterialItemId());
                                itemDto.setDailyMaterialName(item.getDailyMaterialName());
                                itemDto.setUnit(item.getUnit());
                                itemDto.setSize(item.getSize());
                                itemDto.setMaterialQty(item.getMaterialQty());
                                itemDto.setPrice(item.getPrice());
                                itemDto.setTotal(item.getMaterialQty()*item.getPrice());
                                return itemDto;
                            }).toList()
                    );

                    return dmDto;
                }).toList()
        );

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

}
package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.LandDto.LandTransactions.LandTransactionDto;
import com.nagpurproperty.NagpurProperty.DTO.OwnerDto.OwnerWithTransactionsDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.PartnerDto.PartnerWithTransactionsDto;
import com.nagpurproperty.NagpurProperty.DTO.PurchaserDto.PurchaserWithTransactionsDto;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionChange;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMadeBy;
import com.nagpurproperty.NagpurProperty.Mapper.LandMapper;
import com.nagpurproperty.NagpurProperty.Mapper.LandTransactionMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.helper.LandHepler;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class LandService {
    private final Logger logger = LoggerFactory.getLogger(LandService.class);
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private PartnerRepository partnerRepository;
    @Autowired
    private LandRepository landRepository;
    @Autowired
    private LandMapper landMapper;
    @Autowired
    private LandHepler landHepler;

    @Autowired
    private LandTransactionMapper landTransactionMapper;
    @Autowired
    private LandTransactionRepository landTransactionRepository;

    public Land createLand(LandRequestDto landRequestDto) {
        logger.info("Received request to create land: {}", landRequestDto);

        if (landRequestDto.getAddress() == null) {
            throw new IllegalArgumentException("Address information is required.");
        }
        if (landRequestDto.getPurchaser() == null) {
            throw new IllegalArgumentException("Purchaser information is required.");
        }

        Address address = landMapper.toAddress(landRequestDto.getAddress());
        Person purchaser = landMapper.toPerson(landRequestDto.getPurchaser());
        Person owner = landMapper.toPerson(landRequestDto.getOwner());

        double totalAmount = Optional.ofNullable(landRequestDto.getTotalAmount()).orElse(0.0);
        double agreementAmount = Optional.ofNullable(landRequestDto.getAgreementAmount()).orElse(0.0);
        double tokenAmount = Optional.ofNullable(landRequestDto.getTokenAmount()).orElse(0.0);
        double registryAmount= Optional.ofNullable(landRequestDto.getRegistryAmount()).orElse(0.0);
        double reamingAmount = totalAmount - (agreementAmount + tokenAmount+registryAmount);

        Land land = landMapper.toLand(landRequestDto);
        land.setAddress(address);
        land.setPurchaser(purchaser);
        land.setOwner(owner);
        land.setTotalAmount(totalAmount);
        land.setAgreementAmount(agreementAmount);
        land.setTokenAmount(tokenAmount);
        land.setReamingAmount(reamingAmount);

        Set<Partner> partners = Optional.ofNullable(landRequestDto.getPartners())
                .orElse(Collections.emptySet())
                .stream()
                .map(landMapper::toPartner)
                .peek(partner -> partner.setLands((Set<Land>) land))  // important: set back-reference
                .collect(Collectors.toSet());

        land.setPartners(partners); // now set the partners



        Land savedLand = landRepository.save(land); // cascade saves address and partners
        logger.info("Land saved successfully: {}", savedLand);

        return savedLand;
    }


    public Land updateLand(Long landId, LandRequestDto landRequestDto) {
        logger.info("Received request to update land with ID {}: {}", landId, landRequestDto);

        Land existingLand = landRepository.findById(landId)
                .orElseThrow(() -> new RuntimeException("Land with ID " + landId + " not found"));

        if (landRequestDto.getAddress() == null) {
            throw new IllegalArgumentException("Address information is required.");
        }
        if (landRequestDto.getPurchaser() == null) {
            throw new IllegalArgumentException("Purchaser information is required.");
        }

        Address updatedAddress = landMapper.toAddress(landRequestDto.getAddress());
        Person updatedPurchaser = landMapper.toPerson(landRequestDto.getPurchaser());
        Person updatedOwner = landMapper.toPerson(landRequestDto.getOwner());

        double totalAmount = Optional.ofNullable(landRequestDto.getTotalAmount()).orElse(0.0);
        double agreementAmount = Optional.ofNullable(landRequestDto.getAgreementAmount()).orElse(0.0);
        double tokenAmount = Optional.ofNullable(landRequestDto.getTokenAmount()).orElse(0.0);
        double registryAmount = Optional.ofNullable(landRequestDto.getRegistryAmount()).orElse(0.0);
        double reamingAmount = totalAmount - (agreementAmount + tokenAmount + registryAmount);

        // Update fields
        existingLand.setAddress(updatedAddress);
        existingLand.setPurchaser(updatedPurchaser);
        existingLand.setOwner(updatedOwner);
        existingLand.setTotalAmount(totalAmount);
        existingLand.setAgreementAmount(agreementAmount);
        existingLand.setTokenAmount(tokenAmount);
        existingLand.setRegistryAmount(registryAmount);
        existingLand.setReamingAmount(reamingAmount);
        existingLand.setLandType(landRequestDto.getLandType());
        existingLand.setLandFor(landRequestDto.getLandFor());
        existingLand.setArea(landRequestDto.getArea());


        Set<Partner> updatedPartners = Optional.ofNullable(landRequestDto.getPartners())
                .orElse(Collections.emptySet())
                .stream()
                .map(landMapper::toPartner)
                .peek(partner -> partner.setLands(Set.of(existingLand))) // set back-reference
                .collect(Collectors.toSet());

        existingLand.setPartners(updatedPartners);

        Land updatedLand = landRepository.save(existingLand);
        logger.info("Land updated successfully: {}", updatedLand);

        return updatedLand;
    }



    public List<LandResponseDto> getAllLand() {
        List<Land> lands = landRepository.findAll();
        return lands.stream()
                .map(landHepler::convertToDto)
                .collect(Collectors.toList());
    }


    public LandResponseDto getLandById(Long id) {
        Land land = landRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Land with ID " + id + " not found"));
        return landHepler.convertToDto(land);
    }


    public void deleteLandById(Long id) {
        Land land=landRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Land Id is not Found" +id));
        land.setAddress(null);
        land.setPurchaser(null);
        land.setOwner(null);
        land.setPartners(null);


        // Save the updated Land entity to detach relationships
        landRepository.save(land);

        // Now delete the Land entity
        landRepository.delete(land);
    }

    public void deleteLand(Long id) {
        Land land = landRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Land with ID " + id + " not found."));

        // Unlink land from all partners
        for (Partner partner : land.getPartners()) {
            partner.getLands().remove(land); // remove land from each partner
        }
        land.getPartners().clear(); // remove all partners from the land

        landRepository.saveAndFlush(land); // optional but ensures updates are persisted
        landRepository.delete(land); // now safe to delete
    }


//    public List<PartnerWithTransactionsDto> getPartnerTransactions(Long landId) {
//        List<LandTransaction> landTransactions = landTransactionRepository.findAllByPartnerLandId(landId);
//
//        Map<Long, PartnerWithTransactionsDto> partnerTransactions = new HashMap<>();
//
//        for (LandTransaction transaction : landTransactions) {
//            Partner partner = transaction.getPartner();
//
//            PartnerWithTransactionsDto partnerDto = partnerTransactions.computeIfAbsent(partner.getId(), id -> {
//                PartnerWithTransactionsDto dto = new PartnerWithTransactionsDto();
//                dto.setId(partner.getId());
//                dto.setName(partner.getName());
//                dto.setCity(partner.getCity());
//                dto.setPhoneNumber(partner.getPhoneNumber());
//                dto.setLandTransactions(new ArrayList<>());
//                dto.setTotal(0.0); // ✅ Always initialize this to avoid null errors
//                return dto;
//            });
//
//            // Calculate transaction value
//            double amountToChange = transaction.getChange() == TransactionChange.DEBIT
//                    ? -transaction.getTransactionAmount()
//                    : transaction.getTransactionAmount();
//
//            // Add transaction details
//            LandTransactionDto txDto = new LandTransactionDto();
//            txDto.setId(transaction.getId());
//            txDto.setTransactionDate(transaction.getTransactionDate());
//            txDto.setTransactionAmount(transaction.getTransactionAmount());
//            txDto.setNote(transaction.getNote());
//            txDto.setChange(transaction.getChange());
//            txDto.setMadeBy(transaction.getMadeBy());
//            txDto.setStatus(transaction.getStatus());
//
//            partnerDto.getLandTransactions().add(txDto);
//
//            // Update total
//            partnerDto.setTotal(partnerDto.getTotal() + amountToChange);
//        }
//
//        return new ArrayList<>(partnerTransactions.values());
//    }


    public List<PartnerWithTransactionsDto> getPartnerTransactions(Long landId) {
        List<LandTransaction> landTransactions = landTransactionRepository.findAllPartnerTransactionsByLandId(landId);

        Map<Long, PartnerWithTransactionsDto> partnerTransactions = new HashMap<>();

        for (LandTransaction transaction : landTransactions) {
            Partner partner = transaction.getPartner();
            if (partner == null) continue;

            PartnerWithTransactionsDto partnerDto = partnerTransactions.computeIfAbsent(partner.getId(), id -> {
                PartnerWithTransactionsDto dto = new PartnerWithTransactionsDto();
                dto.setId(partner.getId());
                dto.setName(partner.getName());
                dto.setCity(partner.getCity());
                dto.setPhoneNumber(partner.getPhoneNumber());
                dto.setLandTransactions(new ArrayList<>());
                dto.setTotal(0.0);
                return dto;
            });

            // Map transaction to DTO
            LandTransactionDto txDto = new LandTransactionDto();
            txDto.setId(transaction.getId());
            txDto.setTransactionDate(transaction.getTransactionDate());
            txDto.setTransactionAmount(transaction.getTransactionAmount());
            txDto.setNote(transaction.getNote());
            txDto.setChange(transaction.getChange());
            txDto.setMadeBy(transaction.getMadeBy());
            txDto.setStatus(transaction.getStatus());

            partnerDto.getLandTransactions().add(txDto);

            double amount = transaction.getChange() == TransactionChange.DEBIT
                    ? -transaction.getTransactionAmount()
                    : transaction.getTransactionAmount();

            partnerDto.setTotal(partnerDto.getTotal() + amount);
        }

        return new ArrayList<>(partnerTransactions.values());
    }


    public List<PurchaserWithTransactionsDto> getPurchaserTransactions(Long id) {
        Land land = landRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Land not found"));
        Person purchaser = land.getPurchaser();

        if (purchaser == null) {
            return null; // No purchaser found for the land
        }

        // Fetch all transactions for the purchaser
        List<LandTransaction> transactions = landTransactionRepository.findAllByPerson_Id(purchaser.getId());

        // Initialize DTO and populate fields
        PurchaserWithTransactionsDto dto = new PurchaserWithTransactionsDto();
        dto.setId(purchaser.getId());
        dto.setName(purchaser.getName());
        dto.setPhoneNumber(purchaser.getPhoneNumber());
        dto.setAddress(purchaser.getAddress());
        dto.setAadharNumber(purchaser.getAadharNumber());

        double totalAmount = transactions.stream()
                .map(tx -> tx.getChange() == TransactionChange.DEBIT ? -tx.getTransactionAmount() : tx.getTransactionAmount())
                .reduce(0.0, Double::sum);

        dto.setTotal(totalAmount);

        // Map transactions to DTO
        dto.setLandTransactions(transactions.stream().map(tx -> {
            LandTransactionDto txDto = new LandTransactionDto();
            txDto.setId(tx.getId());
            txDto.setTransactionDate(tx.getTransactionDate());
            txDto.setTransactionAmount(tx.getTransactionAmount());
            txDto.setNote(tx.getNote());
            txDto.setChange(tx.getChange());
            txDto.setMadeBy(tx.getMadeBy());
            txDto.setStatus(tx.getStatus());
            return txDto;
        }).toList());

        return List.of(dto);

    }

//    public LandTransaction addPaymentToPurchaser(LandTransactionDto landTransactionDto, Long purchaserId) {
//        Person purchaser = personRepository.findById(purchaserId)
//                .orElseThrow(() -> new RuntimeException("Purchaser not found"));
//
//        // Create LandTransaction
//        LandTransaction landTransaction = new LandTransaction();
//        landTransaction.setTransactionDate(landTransactionDto.getTransactionDate());
//        landTransaction.setTransactionAmount(landTransactionDto.getTransactionAmount());
//        landTransaction.setNote(landTransactionDto.getNote());
//        landTransaction.setChange(landTransactionDto.getChange());
//        landTransaction.setMadeBy(landTransactionDto.getMadeBy());
//        landTransaction.setStatus(landTransactionDto.getStatus());
//        landTransaction.setPerson(purchaser); // Set the Purchaser
//
//        // Save and return
//        return landTransactionRepository.save(landTransaction);
//    }

    public LandTransaction updatePayment(LandTransactionDto landTransactionDto, Long transactionId) {
        LandTransaction landTransaction = landTransactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        landTransaction.setTransactionDate(landTransactionDto.getTransactionDate());
        landTransaction.setTransactionAmount(landTransactionDto.getTransactionAmount());
        landTransaction.setNote(landTransactionDto.getNote());
        landTransaction.setChange(landTransactionDto.getChange());
        landTransaction.setMadeBy(landTransactionDto.getMadeBy());
        landTransaction.setStatus(landTransactionDto.getStatus());

        return landTransactionRepository.save(landTransaction);
    }


    public LandTransaction addPaymentToOwner(LandTransactionDto dto, Long ownerId, Long landId) {
        Person owner = personRepository.findById(ownerId)
                .orElseThrow(() -> new EntityNotFoundException("Owner not found"));

        Land land = landRepository.findById(landId)
                .orElseThrow(() -> new EntityNotFoundException("Land not found"));

        // Validate that the owner is associated with this land
        if (land.getOwner() == null || !land.getOwner().getId().equals(ownerId)) {
            throw new IllegalArgumentException("Owner is not associated with this land");
        }

        LandTransaction tx = new LandTransaction();
        tx.setTransactionDate(dto.getTransactionDate());
        tx.setTransactionAmount(dto.getTransactionAmount());
        tx.setNote(dto.getNote());
        tx.setChange(dto.getChange());
        tx.setMadeBy(dto.getMadeBy());
        tx.setStatus(dto.getStatus());
        tx.setPerson(owner);
        tx.setLand(land); // ✅ Link transaction to land

        return landTransactionRepository.save(tx);
    }


    public List<OwnerWithTransactionsDto> getOwnerTransactions(Long id) {
        Land land = landRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Land not found"));
        Person owner = land.getOwner();

        if (owner == null) {
            return null; // No owner found for the land
        }

        List<LandTransaction> transactions = landTransactionRepository.findAllByPerson_Id(owner.getId());

        OwnerWithTransactionsDto dto = new OwnerWithTransactionsDto();
        dto.setId(owner.getId());
        dto.setName(owner.getName());
        dto.setPhoneNumber(owner.getPhoneNumber());
        dto.setAddress(owner.getAddress());
        dto.setAadharNumber(owner.getAadharNumber());

        double totalAmount = transactions.stream()
                .map(tx -> tx.getChange() == TransactionChange.DEBIT ? -tx.getTransactionAmount() : tx.getTransactionAmount())
                .reduce(0.0, Double::sum);

        dto.setTotal(totalAmount);

        dto.setLandTransactions(transactions.stream().map(tx -> {
            LandTransactionDto txDto = new LandTransactionDto();
            txDto.setId(tx.getId());
            txDto.setTransactionDate(tx.getTransactionDate());
            txDto.setTransactionAmount(tx.getTransactionAmount());
            txDto.setNote(tx.getNote());
            txDto.setChange(tx.getChange());
            txDto.setMadeBy(tx.getMadeBy());
            txDto.setStatus(tx.getStatus());
            return txDto;
        }).toList());

        return List.of(dto);
    }


    public Land addExistingPartnersToLand(Long landId, Set<Long> partnerIds) {
        Land land = landRepository.findById(landId)
                .orElseThrow(() -> new RuntimeException("Land not found with ID: " + landId));

        Set<Partner> newPartners = partnerRepository.findAllById(partnerIds)
                .stream()
                .peek(partner -> partner.getLands().add(land))  // bidirectional mapping
                .collect(Collectors.toSet());

        land.getPartners().addAll(newPartners);

        return landRepository.save(land);
    }

    public void removePartnerFromLand(Long landId, Long partnerId) {
        Land land = landRepository.findById(landId)
                .orElseThrow(() -> new EntityNotFoundException("Land not found with ID: " + landId));

        Partner partner = partnerRepository.findById(partnerId)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with ID: " + partnerId));

        // Remove association from both sides
        land.getPartners().remove(partner);
        partner.getLands().remove(land);

        landRepository.save(land); // Save land (no need to save partner explicitly unless detached)
    }


//    public LandTransaction addPaymentPartner(LandTransactionDto dto, Long partnerId, Long landId) {
//        Partner partner = partnerRepository.findById(partnerId)
//                .orElseThrow(() -> new EntityNotFoundException("Partner not found"));
//
//        Land land = landRepository.findById(landId)
//                .orElseThrow(() -> new EntityNotFoundException("Land not found"));
//
//        // Validate that partner actually belongs to the land
//        if (!partner.getLands().contains(land)) {
//            throw new IllegalArgumentException("Partner is not associated with this land");
//        }
//
//        LandTransaction tx = new LandTransaction();
//        tx.setTransactionDate(dto.getTransactionDate());
//        tx.setTransactionAmount(dto.getTransactionAmount());
//        tx.setNote(dto.getNote());
//        tx.setChange(dto.getChange());
//        tx.setMadeBy(dto.getMadeBy());
//        tx.setStatus(dto.getStatus());
//        tx.setPartner(partner);
//        tx.setLand(land); // ✅ Set the land here
//
//        return landTransactionRepository.save(tx);
//    }


    @Transactional
    public LandTransaction addPaymentPartner(LandTransactionDto dto, Long partnerId, Long landId, String nextPaymentDate, BigDecimal nextPaymentAmount, String remark) {
        Partner partner = partnerRepository.findById(partnerId)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found"));

        Land land = landRepository.findById(landId)
                .orElseThrow(() -> new EntityNotFoundException("Land not found"));

        // Validate that partner actually belongs to the land
        if (!partner.getLands().contains(land)) {
            throw new IllegalArgumentException("Partner is not associated with this land");
        }


        LandTransaction tx = new LandTransaction();
        tx.setTransactionDate(dto.getTransactionDate());
        tx.setTransactionAmount(dto.getTransactionAmount());
        tx.setNote(dto.getNote());
        tx.setChange(dto.getChange());
        tx.setMadeBy(dto.getMadeBy());
        tx.setStatus(dto.getStatus());
        tx.setPartner(partner);
        tx.setLand(land);// ✅ Set the land here
        tx.setNextPaymentDateForPartner(LocalDate.parse(nextPaymentDate));
        tx.setNextPaymentAmountForPartner(nextPaymentAmount);
        tx.setRemarkForPartner(remark);

        return landTransactionRepository.save(tx);
    }


    public LandTransaction addPaymentToPurchaser(LandTransactionDto dto, Long purchaserId, Long landId) {
        Person purchaser = personRepository.findById(purchaserId)
                .orElseThrow(() -> new EntityNotFoundException("Purchaser not found"));

        Land land = landRepository.findById(landId)
                .orElseThrow(() -> new EntityNotFoundException("Land not found"));

        // Validate that the purchaser is associated with this land
        if (land.getPurchaser() == null || !land.getPurchaser().getId().equals(purchaserId)) {
            throw new IllegalArgumentException("Purchaser is not associated with this land");
        }

        LandTransaction tx = new LandTransaction();
        tx.setTransactionDate(dto.getTransactionDate());
        tx.setTransactionAmount(dto.getTransactionAmount());
        tx.setNote(dto.getNote());
        tx.setChange(dto.getChange());
        tx.setMadeBy(dto.getMadeBy());
        tx.setStatus(dto.getStatus());
        tx.setPerson(purchaser);
        tx.setLand(land); // ✅ Set the land here

        return landTransactionRepository.save(tx);
    }

    public LandTransaction updatePartnerPayment(Long transactionId, LandTransactionDto dto) {
        LandTransaction existingTx = landTransactionRepository.findById(transactionId)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found"));

        existingTx.setTransactionDate(dto.getTransactionDate());
        existingTx.setTransactionAmount(dto.getTransactionAmount());
        existingTx.setNote(dto.getNote());
        existingTx.setChange(dto.getChange());
        existingTx.setMadeBy(dto.getMadeBy());
        existingTx.setStatus(dto.getStatus());
        existingTx.setNextPaymentDateForPartner(dto.getNextPaymentDateForPartner());
        existingTx.setNextPaymentAmountForPartner(dto.getNextPaymentAmountForPartner());
        existingTx.setRemarkForPartner(dto.getRemarkForPartner());

        return landTransactionRepository.save(existingTx);
    }

    public void deleteLandTransaction(Long transactionId) {
        LandTransaction transaction = landTransactionRepository.findById(transactionId)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found with ID: " + transactionId));

        landTransactionRepository.delete(transaction);
    }


    public LandTransaction getLandTransactionById(Long id) {
        return landTransactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("LandTransaction not found with ID: " + id));
    }

}


package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto.PaginatedResponse;
import com.nagpurproperty.NagpurProperty.DTO.welfareDto.*;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Exception.InsufficientBalanceException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;

@Service
@Slf4j
@RequiredArgsConstructor
public class WelfareService {

    private final EngineerRepository engineerRepository;
    private final WelfareTransactionRepository welfareTransactionRepository;
    private final WelfareWithdrawalRequestRepository welfareWithdrawalRequestRepository;
    private final AdminRepository adminRepository;
    private final SuperEnginnerRepository superEnginnerRepository;

    @Transactional
    public void createOpeningBalanceTransaction(
            Engineer engineer,
            BigDecimal openingBalance) {

        WelfareTransaction transaction = new WelfareTransaction();

        transaction.setEngineer(engineer);
        transaction.setTransactionType(
                WelfareTransaction.TransactionType.OPENING_BALANCE);

        transaction.setAmount(openingBalance);
        transaction.setBalanceBefore(BigDecimal.ZERO);
        transaction.setBalanceAfter(openingBalance);

        transaction.setRemark("Opening welfare balance");

        transaction.setTransactionDate(LocalDate.now());

        welfareTransactionRepository.save(transaction);
    }

    @Transactional
    public void updateWelfareBalance(Engineer engineer, BigDecimal newWelfareAmountBalance) {

        BigDecimal currentBalance = engineer.getWelfareBalance(); // old amount

        if (newWelfareAmountBalance.compareTo(currentBalance) == 0) {
            // No change, skip
            return;
        }

        long count = welfareTransactionRepository
                .countNonOpeningTransactions(engineer.getId());

        if (count > 0 ) {
            throw new IllegalArgumentException(
                    "Opening balance cannot be changed after welfare activity exists");
        }


        WelfareTransaction openingTransaction = welfareTransactionRepository
                .findByEngineer_IdAndTransactionType(engineer.getId(), WelfareTransaction.TransactionType.OPENING_BALANCE)
                .orElseThrow(()-> new ResourceNotFoundException("Opening Transaction not found for engineer"));

        openingTransaction.setAmount(newWelfareAmountBalance);
        openingTransaction.setBalanceAfter(newWelfareAmountBalance);

        // Update engineer's welfare balance
        engineer.setWelfareBalance(newWelfareAmountBalance);
        engineerRepository.save(engineer);

        welfareTransactionRepository.save(openingTransaction);
    }

//
//    // ✅ Get Welfare Balance
//    public WelfareBalanceResponse getWelfareBalance(Long engineerId) {
//        Engineer engineer = engineerRepository.findById(engineerId)
//                .orElseThrow(() -> new RuntimeException("Engineer not found with id: " + engineerId));
//
//        return WelfareBalanceResponse.builder()
//                .engineerId(engineer.getId())
//                .engineerName(engineer.getName())
//                .currentBalance(engineer.getWelfareBalance())
//                .asOfDate(LocalDate.now())
//                .build();
//    }

    @Transactional
    public WelfareWithdrawalResponse createWithdrawalRequest(
            WelfareWithdrawalRequestDto dto, Long engineerId) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(()-> new ResourceNotFoundException("Engineer not fount with id : "+engineerId));

        if (dto.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InsufficientBalanceException("Amount must be greater than zero");
        }

        if (engineer.getWelfareBalance().compareTo(dto.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    "Requested amount exceeds available welfare balance");
        }

        WelfareWithdrawalRequest request = new WelfareWithdrawalRequest();

        request.setEngineer(engineer);
        request.setRequestedAmount(dto.getAmount());
        request.setReason(dto.getWithdrawalReason());
        request.setRemark(dto.getRemarks());
        request.setRequestDate(LocalDate.now());
        request.setStatus(WelfareWithdrawalRequest.RequestStatus.PENDING);

        request = welfareWithdrawalRequestRepository.save(request);

        return mapToResponse(request);
    }

    public WelfareWithdrawalResponse mapToResponse(WelfareWithdrawalRequest entity){
        WelfareWithdrawalResponse welfareWithdrawalResponse = new WelfareWithdrawalResponse();

        Engineer engineer = entity.getEngineer();

        welfareWithdrawalResponse.setId(entity.getId());
        welfareWithdrawalResponse.setEngineerName(engineer.getName());
        welfareWithdrawalResponse.setRequestedAmount(entity.getRequestedAmount());
        welfareWithdrawalResponse.setWithdrawalReason(entity.getReason());
        welfareWithdrawalResponse.setRemarks(entity.getRemark());
        welfareWithdrawalResponse.setStatus(entity.getStatus());
        welfareWithdrawalResponse.setRequestDate(entity.getRequestDate());
        welfareWithdrawalResponse.setReviewedDate(entity.getReviewedDate());

        if (entity.getReviewedByAdmin() !=null){
            welfareWithdrawalResponse.setReviewerRole("Admin");
            welfareWithdrawalResponse.setReviewerName(entity.getReviewedByAdmin().getName());
        } else if (entity.getReviewedBySuperEngineer() !=null) {
            welfareWithdrawalResponse.setReviewerRole("Super Engineer");
            welfareWithdrawalResponse.setReviewerName(entity.getReviewedBySuperEngineer().getName());
        }

        return welfareWithdrawalResponse;
    }


    @Transactional
    public WelfareWithdrawalResponse reviewWelfareWithdrawalRequest(
            Long welfareRequestId,
            Long reviewerId,
            String reviewerRole,
            String remark,
            WelfareWithdrawalRequest.RequestStatus status) {

        WelfareWithdrawalRequest request =
                welfareWithdrawalRequestRepository.findById(welfareRequestId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Welfare request not found"));

        if (request.getStatus() != WelfareWithdrawalRequest.RequestStatus.PENDING) {
            throw new IllegalStateException(
                    "Request has already been reviewed");
        }

        Admin admin = null;
        SuperEnginner superEnginner = null;

        if (reviewerRole.equalsIgnoreCase("admin")){
            admin = adminRepository.findById(reviewerId)
                    .orElseThrow(()-> new ResourceNotFoundException("Admin not found"));
        } else if (reviewerRole.equalsIgnoreCase("superenginner")) {
            superEnginner = superEnginnerRepository.findById(reviewerId)
                    .orElseThrow(()-> new ResourceNotFoundException("SuperEngineer not found"));

        }

        request.setReviewedByAdmin(admin);
        request.setReviewedBySuperEngineer(superEnginner);
        request.setReviewedDate(LocalDate.now());
        request.setRemark(remark);

        if (status == WelfareWithdrawalRequest.RequestStatus.APPROVED) {

            Engineer engineer = request.getEngineer();

            BigDecimal beforeBalance =
                    engineer.getWelfareBalance();

            BigDecimal afterBalance =
                    beforeBalance.subtract(
                            request.getRequestedAmount());

            engineer.setWelfareBalance(afterBalance);

            WelfareTransaction transaction =
                    new WelfareTransaction();

            transaction.setEngineer(engineer);
            transaction.setTransactionType(
                    WelfareTransaction.TransactionType.WITHDRAWAL);

            transaction.setAmount(
                    request.getRequestedAmount());

            transaction.setBalanceBefore(beforeBalance);
            transaction.setBalanceAfter(afterBalance);

            transaction.setRemark(
                    "Welfare withdrawal approved");

            transaction.setTransactionDate(LocalDate.now());

            welfareTransactionRepository.save(transaction);

            request.setStatus(WelfareWithdrawalRequest.RequestStatus.APPROVED);

        } else {

            request.setStatus(WelfareWithdrawalRequest.RequestStatus.REJECTED);
        }

        welfareWithdrawalRequestRepository.save(request);

        return mapToResponse(request);
    }

    public List<WelfareWithdrawalResponse> myAllWithdrawalRequest(Long engineerId){
        List<WelfareWithdrawalRequest> withdrawalRequests = welfareWithdrawalRequestRepository
                .findAllByEngineer_Id(engineerId);

        List<WelfareWithdrawalResponse> withdrawalResponses = withdrawalRequests
                .stream()
                .map(this::mapToResponse)
                .toList();

        return withdrawalResponses;
    }

    @Transactional(readOnly = true)
    public PaginatedResponse<WelfareWithdrawalResponse> getAllWithdrawalRequestByFilter(
            Long engineerId,
            LocalDate fromDate,
            LocalDate toDate,
            WelfareWithdrawalRequest.RequestStatus status,
            int page,int size) {

        Pageable pageable = PageRequest.of(page,size);

        Page<WelfareWithdrawalRequest> withdrawalRequests = welfareWithdrawalRequestRepository
                .findAllByFilters(engineerId,fromDate,toDate,status,pageable);

        return buildPaginationResponse(withdrawalRequests,this::mapToResponse);

    }



    public <T, R> PaginatedResponse<R> buildPaginationResponse(
            Page<T> page,
            Function<T, R> mapper) {

        List<R> content = page.stream()
                .map(mapper)
                .toList();

        return PaginatedResponse.<R>builder()
                .content(content)
                .currentPage(page.getNumber())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .pageSize(page.getSize())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }

    public WelfareTransactionResponse mapToResponse(WelfareTransaction transaction){
        Engineer engineer = transaction.getEngineer();

        WelfareTransactionResponse response = new WelfareTransactionResponse();
        response.setTransactionId(transaction.getId());
        response.setEngineerId(engineer.getId());
        response.setEngineerName(engineer.getName());
        response.setTransactionType(transaction.getTransactionType());
        response.setAmount(transaction.getAmount());
        response.setBalanceBefore(transaction.getBalanceBefore());
        response.setBalanceAfter(transaction.getBalanceAfter());
        response.setRemark(transaction.getRemark());
        response.setTransactionDate(transaction.getTransactionDate());

        return response;
    }

    @Transactional(readOnly = true)
    public PaginatedResponse<WelfareTransactionResponse> getMyWelfareTransactions(
            Long engineerId,int page, int size) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(()-> new ResourceNotFoundException("Engineer not found"));

        Pageable pageable = PageRequest.of(page,size);

        Page<WelfareTransaction> welfareTransactions = welfareTransactionRepository
                .findByEngineerOrderByTransactionDateDescIdDesc(engineer,pageable);

        return buildPaginationResponse(welfareTransactions,this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public WelfareSummaryResponse myWelfareSummary(Long engineerId){
        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Engineer not found"));

        BigDecimal totalCredits =
                welfareTransactionRepository.getTotalCredits(engineerId);

        BigDecimal totalWithdrawals =
                welfareTransactionRepository.getTotalWithdrawals(engineerId);

        WelfareSummaryResponse response =
                new WelfareSummaryResponse();

        response.setEngineerId(engineer.getId());
        response.setEngineerName(engineer.getName());

        response.setCurrentBalance(
                engineer.getWelfareBalance());

        response.setTotalCredits(totalCredits);

        response.setTotalWithdrawals(totalWithdrawals);

        return response;
    }


    @Transactional(readOnly = true)
    public List<WelfareSummaryResponse> getAllEngineerWelfareSummary(){
        return welfareTransactionRepository.getEngineerWelfareSummary();
    }



}

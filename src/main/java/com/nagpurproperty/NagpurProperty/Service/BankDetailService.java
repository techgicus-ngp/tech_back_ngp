package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailInterface;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailRequest;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponse;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponseWithTodayTrasactionSummary;
import com.nagpurproperty.NagpurProperty.Entity.BankDetails;
import com.nagpurproperty.NagpurProperty.Entity.Transaction;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.BankDetailMapper;
import com.nagpurproperty.NagpurProperty.Repository.BankDetailsRepository;
import com.nagpurproperty.NagpurProperty.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BankDetailService {

      private BankDetailsRepository bankDetailsRepository;
      private BankDetailMapper bankDetailMapper;
      private TransactionRepository transactionRepository;

    @Autowired
    public BankDetailService(BankDetailsRepository bankDetailsRepository, BankDetailMapper bankDetailMapper, TransactionRepository transactionRepository) {
        this.bankDetailsRepository = bankDetailsRepository;
        this.bankDetailMapper = bankDetailMapper;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public BankDetailResponseWithTodayTrasactionSummary addBankDetails(BankDetailRequest bankDetailRequest){
        BankDetails bankDetails = bankDetailMapper.convertBankDetailRequestIntoBankDetails(bankDetailRequest);

        BankDetails saveBankDetail = bankDetailsRepository.save(bankDetails);

        Transaction transaction = new Transaction();
        transaction.setBankDetails(saveBankDetail);
        transaction.setRemark("Opening balance");
        transaction.setTransactionType(TransactionType.CREDIT);
        transaction.setTransactionMode(TransactionMode.BANK);
        transaction.setAmount(bankDetails.getCurrentBalance());
        transaction.setTransactionDate(LocalDate.now());

        transactionRepository.save(transaction);

        BankDetailResponseWithTodayTrasactionSummary bankDetailResponseWithTodayTrasactionSummary = bankDetailMapper.convertBankDetailIntoBankDetailResponse(saveBankDetail);

        return bankDetailResponseWithTodayTrasactionSummary;
    }


    public BankDetailResponseWithTodayTrasactionSummary getBankDetailsById(Long bankDetailId){
        BankDetails bankDetails = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        BankDetailResponseWithTodayTrasactionSummary bankDetailResponseWithTodayTrasactionSummary = bankDetailMapper.convertBankDetailIntoBankDetailResponse(bankDetails);

        return bankDetailResponseWithTodayTrasactionSummary;
    }


    public BankDetailResponseWithTodayTrasactionSummary updateBankDetailById(Long bankDetailId, BankDetailRequest bankDetailRequest){
        BankDetails bankDetails = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        List<Transaction> transactions = transactionRepository.findAllByBankDetails(bankDetails);

        if (transactions.isEmpty()){

            bankDetailMapper.updateBankDetail(bankDetailRequest,bankDetails);

            BankDetails saveBankDetail =  bankDetailsRepository.save(bankDetails);

            BankDetailResponseWithTodayTrasactionSummary bankDetailResponseWithTodayTrasactionSummary = bankDetailMapper.convertBankDetailIntoBankDetailResponse(saveBankDetail);

            return bankDetailResponseWithTodayTrasactionSummary;
        }

        bankDetails.setBankName(bankDetailRequest.getBankName());
        bankDetails.setAccountNumber(bankDetailRequest.getAccountNumber());
        bankDetails.setIfscCode(bankDetailRequest.getIfscCode());
        bankDetails.setBranchName(bankDetailRequest.getBranchName());

       BankDetails saveBankDetails =  bankDetailsRepository.save(bankDetails);

       BankDetailResponseWithTodayTrasactionSummary bankDetailResponseWithTodayTrasactionSummary = bankDetailMapper.convertBankDetailIntoBankDetailResponse(saveBankDetails);

       return bankDetailResponseWithTodayTrasactionSummary;
    }


    public String deleteBankDetailById(Long bankDetailId){
        BankDetails bankDetails = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        bankDetailsRepository.delete(bankDetails);

        return "Bank detail delete succefully";
    }


    public List<BankDetailResponse> getAllBankDetails(){
        List<BankDetails> bankDetailsList = bankDetailsRepository.findAll();

        List<BankDetailResponse> bankDetailResponses = bankDetailMapper.convertEntityListToResponseList(bankDetailsList);

        return bankDetailResponses;
    }


    public List<BankDetailResponseWithTodayTrasactionSummary> getAllBankDetailWithTodayTransactionSummary(){
        List< BankDetailInterface> bankDetailInterfaces = bankDetailsRepository
                .findAllBankDetailWithTodayTransactionSummary(LocalDate.now());


        List<BankDetailResponseWithTodayTrasactionSummary> bankDetailResponsWithTodayTrasactionSummaries = bankDetailInterfaces.stream()
                .map(bankDetailInterface -> {
                    BankDetailResponseWithTodayTrasactionSummary bankDetailResponseWithTodayTrasactionSummary = new BankDetailResponseWithTodayTrasactionSummary();
                    bankDetailResponseWithTodayTrasactionSummary.setBankDetailsId(bankDetailInterface.getBankDetailsId());
                    bankDetailResponseWithTodayTrasactionSummary.setBankName(bankDetailInterface.getBankName());
                    bankDetailResponseWithTodayTrasactionSummary.setAccountNumber(bankDetailInterface.getAccountNumber());
                    bankDetailResponseWithTodayTrasactionSummary.setIfscCode(bankDetailInterface.getIfscCode());
                    bankDetailResponseWithTodayTrasactionSummary.setBranchName(bankDetailInterface.getBranchName());
                    bankDetailResponseWithTodayTrasactionSummary.setCurrentBalance(bankDetailInterface.getCurrentBalance());
                    bankDetailResponseWithTodayTrasactionSummary.setTodayOpeningAmount(bankDetailInterface.getTodayOpeningAmount());
                    bankDetailResponseWithTodayTrasactionSummary.setTodayClosingAmount(bankDetailInterface.getTodayClosingAmount());
                    bankDetailResponseWithTodayTrasactionSummary.setTodaySendAmount(bankDetailInterface.getTodaySendAmount());
                    bankDetailResponseWithTodayTrasactionSummary.setTodayReceiveAmount(bankDetailInterface.getTodayReceiveAmount());
                    return bankDetailResponseWithTodayTrasactionSummary;
                }).toList();

        return bankDetailResponsWithTodayTrasactionSummaries;

    }
}

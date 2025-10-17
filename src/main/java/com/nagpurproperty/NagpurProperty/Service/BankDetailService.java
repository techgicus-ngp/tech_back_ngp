package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailInterface;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailRequest;
import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailResponse;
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
    public BankDetailResponse addBankDetails(BankDetailRequest bankDetailRequest){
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

        BankDetailResponse bankDetailResponse = bankDetailMapper.convertBankDetailIntoBankDetailResponse(saveBankDetail);

        return bankDetailResponse;
    }


    public BankDetailResponse getBankDetailsById(Long bankDetailId){
        BankDetails bankDetails = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        BankDetailResponse bankDetailResponse = bankDetailMapper.convertBankDetailIntoBankDetailResponse(bankDetails);

        return bankDetailResponse;
    }


    public BankDetailResponse updateBankDetailById(Long bankDetailId,BankDetailRequest bankDetailRequest){
        BankDetails bankDetails = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        List<Transaction> transactions = transactionRepository.findAllByBankDetails(bankDetails);

        if (transactions.isEmpty()){

            bankDetailMapper.updateBankDetail(bankDetailRequest,bankDetails);

            BankDetails saveBankDetail =  bankDetailsRepository.save(bankDetails);

            BankDetailResponse bankDetailResponse = bankDetailMapper.convertBankDetailIntoBankDetailResponse(saveBankDetail);

            return bankDetailResponse;
        }

        bankDetails.setBankName(bankDetailRequest.getBankName());
        bankDetails.setAccountNumber(bankDetailRequest.getAccountNumber());
        bankDetails.setIfscCode(bankDetailRequest.getIfscCode());
        bankDetails.setBranchName(bankDetailRequest.getBranchName());

       BankDetails saveBankDetails =  bankDetailsRepository.save(bankDetails);

       BankDetailResponse bankDetailResponse = bankDetailMapper.convertBankDetailIntoBankDetailResponse(saveBankDetails);

       return bankDetailResponse;
    }


    public String deleteBankDetailById(Long bankDetailId){
        BankDetails bankDetails = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        bankDetailsRepository.delete(bankDetails);

        return "Bank detail delete succefully";
    }


    public List<BankDetailResponse> getAllBankDetailWithTodayTransactionSummary(){
        List< BankDetailInterface> bankDetailInterfaces = bankDetailsRepository
                .findAllBankDetailWithTodayTransactionSummary(LocalDate.now());


        List<BankDetailResponse> bankDetailResponses = bankDetailInterfaces.stream()
                .map(bankDetailInterface -> {
                    BankDetailResponse bankDetailResponse = new BankDetailResponse();
                    bankDetailResponse.setBankDetailsId(bankDetailInterface.getBankDetailsId());
                    bankDetailResponse.setBankName(bankDetailInterface.getBankName());
                    bankDetailResponse.setAccountNumber(bankDetailInterface.getAccountNumber());
                    bankDetailResponse.setIfscCode(bankDetailInterface.getIfscCode());
                    bankDetailResponse.setBranchName(bankDetailInterface.getBranchName());
                    bankDetailResponse.setCurrentBalance(bankDetailInterface.getCurrentBalance());
                    bankDetailResponse.setTodayOpeningAmount(bankDetailInterface.getTodayOpeningAmount());
                    bankDetailResponse.setTodayClosingAmount(bankDetailInterface.getTodayClosingAmount());
                    bankDetailResponse.setTodaySendAmount(bankDetailInterface.getTodaySendAmount());
                    bankDetailResponse.setTodayReceiveAmount(bankDetailInterface.getTodayReceiveAmount());
                    return bankDetailResponse;
                }).toList();

        return bankDetailResponses;

    }
}

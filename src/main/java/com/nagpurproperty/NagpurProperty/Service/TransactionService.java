package com.nagpurproperty.NagpurProperty.Service;
//
//import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponse;
//import com.nagpurproperty.NagpurProperty.Entity.Company;
//import com.nagpurproperty.NagpurProperty.Entity.Party;
//import com.nagpurproperty.NagpurProperty.Entity.Transaction;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
//import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
//import com.nagpurproperty.NagpurProperty.Mapper.TransactionMapper;
//import com.nagpurproperty.NagpurProperty.Repository.CompanyRepository;
//import com.nagpurproperty.NagpurProperty.Repository.PartyRepository;
//import com.nagpurproperty.NagpurProperty.Repository.TransactionRepository;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//import software.amazon.awssdk.services.s3.endpoints.internal.Value;
//
//import java.io.IOException;
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//
//@Service
//public class TransactionService {
//
//      private TransactionRepository transactionRepository;
//      private CompanyRepository companyRepository;
//      private PartyRepository partyRepository;
//      private firebaseStorageService firebaseStorageService;
//      private TransactionMapper transactionMapper;
//
//    public TransactionService(TransactionRepository transactionRepository, CompanyRepository companyRepository, PartyRepository partyRepository,
//                              firebaseStorageService firebaseStorageService,TransactionMapper transactionMapper) {
//        this.transactionRepository = transactionRepository;
//        this.companyRepository = companyRepository;
//        this.partyRepository = partyRepository;
//        this.firebaseStorageService = firebaseStorageService;
//        this.transactionMapper = transactionMapper;
//    }
//
//
//     public TransactionResponse createdTransaction(BigDecimal amount, TransactionType transactionType,
//                                    TransactionMode transactionMode, String checkNo,
//                                    String onlineTransactionId, String reamrk,String bankName,
//                                    MultipartFile document,Long partyId){
//
//
//         Party party = partyRepository.findById(partyId)
//                 .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//        String documentUrl = null;
//
//        try{
//           if ( document != null && !document.isEmpty()){
//               documentUrl = firebaseStorageService.uploadFile(document);
//           }
//
//            Transaction transaction = new Transaction();
//            transaction.setParty(party);
//            transaction.setTransactionDate(LocalDate.now());
//            transaction.setAmount(amount);
//            transaction.setTransactionMode(transactionMode);
//            transaction.setTransactionType(transactionType);
//            transaction.setRemark(reamrk);
//            transaction.setDocumentUrl(documentUrl);
//
//           if (transactionMode.equals(TransactionMode.CHECK)){
//               transaction.setCheckNo(checkNo);
//           }
//           if (transactionMode.equals(TransactionMode.ONLINE)){
//               transaction.setOnlineTransactionId(onlineTransactionId);
//           }
//           if (transactionMode.equals(TransactionMode.BANK)){
//               transaction.setBankName(bankName);
//           }
//
//           Transaction saveTransaction = transactionRepository.save(transaction);
//
//            TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(saveTransaction);
//
//            return transactionResponse;
//
//        } catch (IOException exception) {
//            // Handle the exception — you can log and return an error response
//            exception.printStackTrace(); // or use a logger
//            throw new RuntimeException("Failed to upload file(s): " + exception.getMessage());
//        }
//
//
//     }
//
//
//     public List<TransactionResponse> getTransactionAccordingPartyAndDate(Long partyId, String startingDate, String endingDate){
//
//         Party party = partyRepository.findById(partyId)
//                 .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//         List<Transaction> transactions = transactionRepository.findAllByPartyAndTransactionDateBetween(party,
//                 LocalDate.parse(startingDate),LocalDate.parse(endingDate));
//
//         List<TransactionResponse> transactionResponses = transactions.stream()
//                 .map(transaction -> {
//                     TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
//                     return transactionResponse;
//                 }).toList();
//
//         return transactionResponses;
//
//     }
//
//     public List<TransactionResponse> getAllTransactionByCompanyIdAndAccordingDate(Long companyId, String startingDate,String endingDate){
//
//         Company company = companyRepository.findById(companyId)
//                 .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));
//
//         List<Transaction> transactions = transactionRepository.findAllByCompanyIdAndTransactionDateBetween(companyId,
//                 LocalDate.parse(startingDate),LocalDate.parse(endingDate));
//
//         List<TransactionResponse> transactionResponses = transactions.stream()
//                 .map(transaction -> {
//                     TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
//                     return  transactionResponse;
//                 }).toList();
//
//         return transactionResponses;
//     }
//
//}



import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.*;
import com.nagpurproperty.NagpurProperty.Entity.BankDetails;
import com.nagpurproperty.NagpurProperty.Entity.Party;
import com.nagpurproperty.NagpurProperty.Entity.Transaction;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
import com.nagpurproperty.NagpurProperty.Exception.InsufficientBalanceException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.TransactionMapper;
import com.nagpurproperty.NagpurProperty.Repository.BankDetailsRepository;
import com.nagpurproperty.NagpurProperty.Repository.PartyRepository;
import com.nagpurproperty.NagpurProperty.Repository.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private TransactionRepository transactionRepository;
    private PartyRepository partyRepository;
    //private firebaseStorageService firebaseStorageService;
    private TransactionMapper transactionMapper;
    private BankDetailsRepository bankDetailsRepository;
    private FirebaseStorageService firebaseStorageService;
    //private FileService fileService;

    private final static Logger logger = LoggerFactory.getLogger(TransactionService.class);


    @Autowired
    public TransactionService(TransactionRepository transactionRepository, PartyRepository partyRepository,FirebaseStorageService firebaseStorageService, TransactionMapper transactionMapper, BankDetailsRepository bankDetailsRepository) {
        this.transactionRepository = transactionRepository;
        this.partyRepository = partyRepository;
        this.firebaseStorageService = firebaseStorageService;
        this.transactionMapper = transactionMapper;
        this.bankDetailsRepository = bankDetailsRepository;
    }

    @Transactional
    public TransactionResponse createTransaction(Double amount, TransactionType transactionType,
                                                 TransactionMode transactionMode, String checkNo,
                                                 String onlineTransactionId, String remark, MultipartFile document,
                                                 Long partyId, Long bankDetailId, LocalDate transactionDate){

        Party party = partyRepository.findById(partyId)
                .orElseThrow(()-> new ResourceNotFoundException("Party not found with id : "+partyId));

        BankDetails bankDetail = bankDetailsRepository.findById(bankDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Bank detail not found with id : "+bankDetailId));

        logger.info("The bank name is : "+bankDetail.getBankName());


        if(transactionType.equals(TransactionType.DEBIT)){
            if(bankDetail.getCurrentBalance() < amount){
              throw new InsufficientBalanceException(bankDetail.getBankName()+" bank doesn't have sufficient balance to do this transaction." +
                      "The account : "+bankDetail.getAccountNumber()+" current balnce is : "+bankDetail.getCurrentBalance());
            }
        }

        String documentUrl = null;
        if (document != null &&  !document.isEmpty()) {
            try {
                documentUrl = firebaseStorageService.uploadFile(document);

            } catch (IOException e) {
                logger.info("The error is : ");
                e.printStackTrace();
            }
        }

        logger.info("The document url is empty");

            Transaction transaction = new Transaction();
            transaction.setAmount(amount);
            transaction.setParty(party);
            transaction.setBankDetails(bankDetail);
            transaction.setCheckNo(checkNo);
            transaction.setOnlineTransactionId(onlineTransactionId);
            transaction.setTransactionMode(transactionMode);
            transaction.setTransactionType(transactionType);
            transaction.setTransactionDate(transactionDate);
            transaction.setRemark(remark);
            transaction.setDocumentUrl(documentUrl);

            Transaction saveTransaction = transactionRepository.save(transaction);

            if (saveTransaction.getTransactionType().equals(TransactionType.CREDIT)){
                Double balanceAmount = bankDetail.getCurrentBalance();
                balanceAmount = balanceAmount + saveTransaction.getAmount();
                bankDetail.setCurrentBalance(balanceAmount);
            }
            if (saveTransaction.getTransactionType().equals(TransactionType.DEBIT)){
                Double balanceAmount = bankDetail.getCurrentBalance();
                balanceAmount = balanceAmount - saveTransaction.getAmount();
                bankDetail.setCurrentBalance(balanceAmount);
           }

            bankDetailsRepository.save(bankDetail);

            TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoResponse(saveTransaction);

            return transactionResponse;

    }



     public List<TransactionResponseWithPartyDetails> getStartDateAndEndDateTransactionByBankId(Long bankId, LocalDate startingDate, LocalDate endingDate){
       BankDetails bankDetails = bankDetailsRepository.findById(bankId)
               .orElseThrow(()-> new ResourceNotFoundException("Bank Detail not found with id : "+bankId));

         List<TransactionResponseWithPartyDetails> transactionResponseWithPartyDetails = transactionRepository
                 .findAllTransactionByBankIdAndDate(bankId,startingDate,endingDate);

         return transactionResponseWithPartyDetails;
     }


    public List<TransactionResponseWithBankDetails> getStartDateAndEndDateTransactionByPartyId(Long partyId, LocalDate startingDate, LocalDate endingDate){
     Party party = partyRepository.findById(partyId)
             .orElseThrow(()-> new ResourceNotFoundException("Party not found with id : "+partyId));

        List<TransactionResponseWithBankDetails> transactionResponseByBankIds = transactionRepository
                .findStartingAndEndingTransactionsByPartyId(partyId,startingDate,endingDate);

        return transactionResponseByBankIds;
    }

    public List<TransactionResponseWithBankDetailAndPartDetail> getStartDateAndEndDateAllTransaction(LocalDate startingDate, LocalDate endingDate){
        List<TransactionResponseWithBankDetailAndPartDetail> transactionResponseWithBankDetailAndPartDetailList = transactionRepository
                .findStartingAndEndingTransactions(startingDate,endingDate);

        return transactionResponseWithBankDetailAndPartDetailList;
    }



    public List<BankTransactionSummary> getBankTransactionSummaryAccordingStaringAndEndingDate(Long bankId, LocalDate startingDate,
                                                                                               LocalDate endingDate){
        List<BankTransactionSummaryInterface> bankTransactionSummaryInterfaces = transactionRepository
                .getBankTransactionSummaryAccordingDates(startingDate,endingDate,bankId);

        List<BankTransactionSummary> bankTransactionSummaries = bankTransactionSummaryInterfaces.stream()
                .map(bankTransactionSummaryInterface -> {
                    BankTransactionSummary bankTransactionSummary = new BankTransactionSummary();
                    bankTransactionSummary.setTransactionDate(bankTransactionSummaryInterface.getTransactionDate());
                    bankTransactionSummary.setTotalCreditAmount(bankTransactionSummaryInterface.getTotalCreditAmount());
                    bankTransactionSummary.setTotalDebitAmount(bankTransactionSummaryInterface.getTotalDebitAmount());
                    bankTransactionSummary.setOpeningBalance(bankTransactionSummaryInterface.getOpeningBalance());
                    bankTransactionSummary.setClosingBalance(bankTransactionSummaryInterface.getClosingBalance());
                    bankTransactionSummary.setCreditCashAmount(bankTransactionSummaryInterface.getCreditCashAmount());
                    bankTransactionSummary.setCreditCheckAmount(bankTransactionSummaryInterface.getCreditCheckAmount());
                    bankTransactionSummary.setCreditBankAmount(bankTransactionSummaryInterface.getCreditBankAmount());
                    bankTransactionSummary.setCreditDdAmount(bankTransactionSummaryInterface.getCreditDdAmount());
                    bankTransactionSummary.setCreditOnlineAmount(bankTransactionSummaryInterface.getCreditOnlineAmount());
                    bankTransactionSummary.setCreditOtherAmount(bankTransactionSummaryInterface.getCreditOtherAmount());
                    bankTransactionSummary.setDebitCashAmount(bankTransactionSummaryInterface.getDebitCashAmount());
                    bankTransactionSummary.setDebitCheckAmount(bankTransactionSummaryInterface.getDebitCheckAmount());
                    bankTransactionSummary.setDebitBankAmount(bankTransactionSummaryInterface.getDebitBankAmount());
                    bankTransactionSummary.setDebitDdAmount(bankTransactionSummaryInterface.getDebitDdAmount());
                    bankTransactionSummary.setDebitOnlineAmount(bankTransactionSummaryInterface.getDebitOnlineAmount());
                    bankTransactionSummary.setDebitOtherAmount(bankTransactionSummaryInterface.getDebitOtherAmount());
                    bankTransactionSummary.setCreditCashCount(bankTransactionSummaryInterface.getCreditCashCount());
                    bankTransactionSummary.setCreditCheckCount(bankTransactionSummaryInterface.getCreditCheckCount());
                    bankTransactionSummary.setCreditBankCount(bankTransactionSummaryInterface.getCreditBankCount());
                    bankTransactionSummary.setCreditDdCount(bankTransactionSummaryInterface.getCreditDdCount());
                    bankTransactionSummary.setCreditOnlineCount(bankTransactionSummaryInterface.getCreditOnlineCount());
                    bankTransactionSummary.setCreditOtherCount(bankTransactionSummaryInterface.getCreditOtherCount());
                    bankTransactionSummary.setDebitCashCount(bankTransactionSummaryInterface.getDebitCashCount());
                    bankTransactionSummary.setDebitCheckCount(bankTransactionSummaryInterface.getDebitCheckCount());
                    bankTransactionSummary.setDebitBankCount(bankTransactionSummaryInterface.getDebitBankCount());
                    bankTransactionSummary.setDebitDdCount(bankTransactionSummaryInterface.getDebitDdCount());
                    bankTransactionSummary.setDebitOnlineCount(bankTransactionSummaryInterface.getDebitOnlineCount());
                    bankTransactionSummary.setDebitOtherCount(bankTransactionSummaryInterface.getDebitOtherCount());

                    return bankTransactionSummary;
                }).toList();

        return bankTransactionSummaries;
    }


    public TransactionResponse getTransactionById(Long transactionId){
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(()-> new ResourceNotFoundException("Transaction not found with id : "+transactionId));

        TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoResponse(transaction);

        return transactionResponse;
    }


    @Transactional
    public TransactionResponse updateTransactionById(Long transactionId,Double amount, TransactionType transactionType,
                                                     TransactionMode transactionMode, String checkNo,
                                                     String onlineTransactionId, String remark, MultipartFile document,
                                                      LocalDate transactionDate){
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(()-> new ResourceNotFoundException("Transaction not found with id : "+transactionId));

        BankDetails bankDetail = transaction.getBankDetails();

       // Double transactionAdjustmentAmount = 0.0;

        Double bankCurrentBalance = 0.0;

        // Step 1: Reverse old transaction
        if(transaction.getTransactionType().equals(TransactionType.CREDIT)){

            if (bankDetail.getCurrentBalance() < transaction.getAmount()){
                throw new InsufficientBalanceException(bankDetail.getBankName()+" bank doesn't have sufficient balance to do this transaction." +
                        "The account : "+bankDetail.getAccountNumber()+" current balnce is : "+bankDetail.getCurrentBalance());
            }

            bankCurrentBalance = bankDetail.getCurrentBalance()-transaction.getAmount();

            logger.info("The previous transaction type of 'CREDIT' : ,variable bankCurrentBalance  is : "+bankCurrentBalance);

            bankDetail.setCurrentBalance(bankCurrentBalance);

            logger.info("The current balance of bank in object is : "+bankDetail.getCurrentBalance());
        }
        else if (transaction.getTransactionType().equals(TransactionType.DEBIT)){
            logger.info("The previous transaction type of 'DEBIT' : ,variable bankCurrentBalance  is : "+bankCurrentBalance);

            bankCurrentBalance = bankDetail.getCurrentBalance()+transaction.getAmount();
            bankDetail.setCurrentBalance(bankCurrentBalance);
            logger.info("The current balance of bank in object is : "+bankDetail.getCurrentBalance());
        }

        // Step 2: Apply new transaction
        if(transactionType.equals(TransactionType.CREDIT)){
            bankCurrentBalance = bankDetail.getCurrentBalance()+amount;
            logger.info("The new transaction type of 'CREDIT' : ,variable bankCurrentBalance  is : "+bankCurrentBalance);

            bankDetail.setCurrentBalance(bankCurrentBalance);
            logger.info("The current balance of bank in object is : "+bankDetail.getCurrentBalance());

        } else if (transactionType.equals(TransactionType.DEBIT)) {
            if (bankDetail.getCurrentBalance()< amount){
                throw new InsufficientBalanceException(bankDetail.getBankName()+" bank doesn't have sufficient balance to do this transaction." +
                        "The account : "+bankDetail.getAccountNumber()+" current balnce is : "+bankDetail.getCurrentBalance());
            }
            bankCurrentBalance = bankDetail.getCurrentBalance()-amount;
            logger.info("The new transaction type of 'DEBIT' : ,variable bankCurrentBalance  is : "+bankCurrentBalance);

            bankDetail.setCurrentBalance(bankCurrentBalance);
            logger.info("The current balance of bank in object is : "+bankDetail.getCurrentBalance());

        }

//        if(transaction.getTransactionType().equals(transactionType)) {
//            if (transactionType.equals(TransactionType.DEBIT)) {
//                if (transaction.getAmount() > amount) {
//                    transactionAdjustmentAmount = transaction.getAmount() - amount;
//                    bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() + transactionAdjustmentAmount);
//
//                } else {
//                    transactionAdjustmentAmount = amount - transaction.getAmount();
//                    if (bankDetail.getCurrentBalance() < transactionAdjustmentAmount) {
//                        throw new InsufficientBalanceException(bankDetail.getBankName() + " bank doesn't have sufficient balance to do this transaction." +
//                                "The account : " + bankDetail.getAccountNumber() + " current balnce is : " + bankDetail.getCurrentBalance());
//                    }
//                    bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() - transactionAdjustmentAmount);
//
//                }
//            }
//
//            if (transactionType.equals(TransactionType.CREDIT)) {
//                if (transaction.getAmount() < amount) {
//                    transactionAdjustmentAmount = amount - transaction.getAmount();
//                    bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() + transactionAdjustmentAmount);
//
//                } else {
//                    transactionAdjustmentAmount = transaction.getAmount() - amount;
//                    if (bankDetail.getCurrentBalance() < transactionAdjustmentAmount) {
//                        throw new InsufficientBalanceException(bankDetail.getBankName() + " bank doesn't have sufficient balance to do this transaction." +
//                                "The account : " + bankDetail.getAccountNumber() + " current balnce is : " + bankDetail.getCurrentBalance());
//                    }
//
//                    bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() - transactionAdjustmentAmount);
//
//                }
//            }
//        }
//        else{
//            // Step 1: Reverse old transaction effect
//            if (transaction.getTransactionType().equals(TransactionType.CREDIT)) {
//                bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() - transaction.getAmount());
//            } else if (transaction.getTransactionType().equals(TransactionType.DEBIT)) {
//                bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() + transaction.getAmount());
//            }
//
//            // Step 2: Apply new transaction
//            if (transactionType.equals(TransactionType.CREDIT)) {
//                bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() + amount);
//            } else if (transactionType.equals(TransactionType.DEBIT)) {
//                if (bankDetail.getCurrentBalance() < amount) {
//                    throw new InsufficientBalanceException(bankDetail.getBankName() + " bank doesn't have sufficient balance to do this transaction." +
//                            " The account: " + bankDetail.getAccountNumber() + " current balance is: " + bankDetail.getCurrentBalance());
//                }
//                bankDetail.setCurrentBalance(bankDetail.getCurrentBalance() - amount);
//            }
//        }

        bankDetailsRepository.save(bankDetail);

        String documentUrl = null;
        if (document != null &&  !document.isEmpty()) {
            try {
                documentUrl = firebaseStorageService.uploadFile(document);

            } catch (IOException e) {
                logger.info("The error is : "+e.getMessage());
                e.printStackTrace();
            }
        }

        transaction.setAmount(amount);
        transaction.setTransactionMode(transactionMode);
        transaction.setTransactionType(transactionType);
        transaction.setRemark(remark);
        transaction.setCheckNo(checkNo);
        transaction.setOnlineTransactionId(onlineTransactionId);
        transaction.setDocumentUrl(documentUrl);
        transaction.setTransactionDate(transactionDate);

        Transaction saveTransaction = transactionRepository.save(transaction);

        TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoResponse(saveTransaction);

        return transactionResponse;
    }


    @Transactional
    public String deleteTransactionById(Long transactionId){
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(()-> new ResourceNotFoundException("Transaction not found with id : "+transactionId));

        BankDetails bankDetails = transaction.getBankDetails();

        if (transaction.getTransactionType().equals(TransactionType.DEBIT)){
            bankDetails.setCurrentBalance(bankDetails.getCurrentBalance()+transaction.getAmount());
        } else if (transaction.getTransactionType().equals(TransactionType.CREDIT)) {
            if (bankDetails.getCurrentBalance()< transaction.getAmount()){
                throw new InsufficientBalanceException(bankDetails.getBankName()+" bank doesn't have sufficient balance to do this transaction." +
                        "The account : "+bankDetails.getAccountNumber()+" current balnce is : "+bankDetails.getCurrentBalance());
            }
           bankDetails.setCurrentBalance(bankDetails.getCurrentBalance()-transaction.getAmount());
        }

        bankDetailsRepository.save(bankDetails);

        transactionRepository.delete(transaction);

        return "Transaction delete succefully.";
    }


    //    public TransactionResponse createdTransaction(BigDecimal amount, TransactionType transactionType,
//                                                  TransactionMode transactionMode, String checkNo,
//                                                  String onlineTransactionId, String reamrk,String bankName,
//                                                  MultipartFile document,Long partyId){
//
//
//        Party party = partyRepository.findById(partyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//        String documentUrl = null;
//
//        try{
//            if ( document != null && !document.isEmpty()){
//                documentUrl = firebaseStorageService.uploadFile(document);
//            }
//
//            Transaction transaction = new Transaction();
//            transaction.setParty(party);
//            transaction.setTransactionDate(LocalDate.now());
//            transaction.setAmount(amount);
//            transaction.setTransactionMode(transactionMode);
//            transaction.setTransactionType(transactionType);
//            transaction.setRemark(reamrk);
//            transaction.setDocumentUrl(documentUrl);
//
//            if (transactionMode.equals(TransactionMode.CHECK)){
//                transaction.setCheckNo(checkNo);
//            }
//            if (transactionMode.equals(TransactionMode.ONLINE)){
//                transaction.setOnlineTransactionId(onlineTransactionId);
//            }
//            if (transactionMode.equals(TransactionMode.BANK)){
//                transaction.setBankName(bankName);
//            }
//
//            Transaction saveTransaction = transactionRepository.save(transaction);
//
//            TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(saveTransaction);
//
//            return transactionResponse;
//
//        } catch (IOException exception) {
//            // Handle the exception — you can log and return an error response
//            exception.printStackTrace(); // or use a logger
//            throw new RuntimeException("Failed to upload file(s): " + exception.getMessage());
//        }
//
//
//    }
//
//
//    public GetTransactionResponseAccordingParty getTransactionAccordingPartyAndDate(Long partyId, String startingDate, String endingDate){
//
//        Party party = partyRepository.findById(partyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));
//
//        List<Transaction> transactions = transactionRepository.findAllByPartyAndTransactionDateBetween(party,
//                LocalDate.parse(startingDate),LocalDate.parse(endingDate));
//
//        List<TransactionResponse> payments = new ArrayList<>();
//        List<TransactionResponse> receipts = new ArrayList<>();
//
////         List<TransactionResponse> transactionResponses = transactions.stream()
////                 .map(transaction -> {
////                     TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
////                     return transactionResponse;
////                 }).toList();
////
////         return transactionResponses;
//
//        for (Transaction transaction : transactions) {
//            TransactionResponse response = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
//            if (transaction.getTransactionType() == TransactionType.PAYMENT) {
//                payments.add(response);
//            } else if (transaction.getTransactionType() == TransactionType.RECEIPT) {
//                receipts.add(response);
//            }
//        }
//
//        return new GetTransactionResponseAccordingParty(payments,receipts);
//    }
//
//
//    public List<GetTransactionResponseAccordingCompanyId> getAllTransactionByCompanyIdAndAccordingDate(Long companyId, String startingDate, String endingDate){
//
//        Company company = companyRepository.findById(companyId)
//                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));
//
//        List<Transaction> transactions = transactionRepository.findAllByCompanyIdAndTransactionDateBetween(companyId,
//                LocalDate.parse(startingDate),LocalDate.parse(endingDate));
//
//        List<TransactionResponse> transactionResponses = transactions.stream()
//                .map(transaction -> {
//                    TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
//                    return  transactionResponse;
//                }).toList();
//
//        // Group by Party
//        Map<Long, List<Transaction>> transactionsByParty = transactions.stream()
//                .collect(Collectors.groupingBy(t -> t.getParty().getPartyId()));
//
//        List<GetTransactionResponseAccordingCompanyId> result = new ArrayList<>();
//
//        for (Map.Entry<Long, List<Transaction>> entry : transactionsByParty.entrySet()) {
//            Long partyId = entry.getKey();
//            List<Transaction> partyTransactions = entry.getValue();
//
//            String partyName = partyTransactions.get(0).getParty().getAccountName();
//
//            BigDecimal totalPaymentAmount = partyTransactions.stream()
//                    .filter(t -> t.getTransactionType() == TransactionType.PAYMENT)
//                    .map(Transaction::getAmount)
//                    .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//            BigDecimal totalReceiptAmount = partyTransactions.stream()
//                    .filter(t -> t.getTransactionType() == TransactionType.RECEIPT)
//                    .map(Transaction::getAmount)
//                    .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//            result.add(new GetTransactionResponseAccordingCompanyId(
//                    partyId,
//                    partyName,
//                    totalPaymentAmount,
//                    totalReceiptAmount
//            ));
//        }
//
//        return result;
//    }

}
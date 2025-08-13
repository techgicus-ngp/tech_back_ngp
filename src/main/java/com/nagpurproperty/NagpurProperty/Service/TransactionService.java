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
//      private FileService fileService;
//      private TransactionMapper transactionMapper;
//
//    public TransactionService(TransactionRepository transactionRepository, CompanyRepository companyRepository, PartyRepository partyRepository,
//                              FileService fileService,TransactionMapper transactionMapper) {
//        this.transactionRepository = transactionRepository;
//        this.companyRepository = companyRepository;
//        this.partyRepository = partyRepository;
//        this.fileService = fileService;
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
//               documentUrl = fileService.uploadFile(document);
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



import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.GetTransactionResponseAccordingCompanyId;
import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.GetTransactionResponseAccordingParty;
import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponse;
import com.nagpurproperty.NagpurProperty.Entity.Company;
import com.nagpurproperty.NagpurProperty.Entity.Party;
import com.nagpurproperty.NagpurProperty.Entity.Transaction;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.TransactionMapper;
import com.nagpurproperty.NagpurProperty.Repository.CompanyRepository;
import com.nagpurproperty.NagpurProperty.Repository.PartyRepository;
import com.nagpurproperty.NagpurProperty.Repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private TransactionRepository transactionRepository;
    private CompanyRepository companyRepository;
    private PartyRepository partyRepository;
    private FileService fileService;
    private TransactionMapper transactionMapper;

    public TransactionService(TransactionRepository transactionRepository, CompanyRepository companyRepository, PartyRepository partyRepository,
                              FileService fileService,TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.companyRepository = companyRepository;
        this.partyRepository = partyRepository;
        this.fileService = fileService;
        this.transactionMapper = transactionMapper;
    }


    public TransactionResponse createdTransaction(BigDecimal amount, TransactionType transactionType,
                                                  TransactionMode transactionMode, String checkNo,
                                                  String onlineTransactionId, String reamrk,String bankName,
                                                  MultipartFile document,Long partyId){


        Party party = partyRepository.findById(partyId)
                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));

        String documentUrl = null;

        try{
            if ( document != null && !document.isEmpty()){
                documentUrl = fileService.uploadFile(document);
            }

            Transaction transaction = new Transaction();
            transaction.setParty(party);
            transaction.setTransactionDate(LocalDate.now());
            transaction.setAmount(amount);
            transaction.setTransactionMode(transactionMode);
            transaction.setTransactionType(transactionType);
            transaction.setRemark(reamrk);
            transaction.setDocumentUrl(documentUrl);

            if (transactionMode.equals(TransactionMode.CHECK)){
                transaction.setCheckNo(checkNo);
            }
            if (transactionMode.equals(TransactionMode.ONLINE)){
                transaction.setOnlineTransactionId(onlineTransactionId);
            }
            if (transactionMode.equals(TransactionMode.BANK)){
                transaction.setBankName(bankName);
            }

            Transaction saveTransaction = transactionRepository.save(transaction);

            TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(saveTransaction);

            return transactionResponse;

        } catch (IOException exception) {
            // Handle the exception — you can log and return an error response
            exception.printStackTrace(); // or use a logger
            throw new RuntimeException("Failed to upload file(s): " + exception.getMessage());
        }


    }


    public GetTransactionResponseAccordingParty getTransactionAccordingPartyAndDate(Long partyId, String startingDate, String endingDate){

        Party party = partyRepository.findById(partyId)
                .orElseThrow(()-> new ResourceNotFoundException("Party with id : "+partyId+" is not found"));

        List<Transaction> transactions = transactionRepository.findAllByPartyAndTransactionDateBetween(party,
                LocalDate.parse(startingDate),LocalDate.parse(endingDate));

        List<TransactionResponse> payments = new ArrayList<>();
        List<TransactionResponse> receipts = new ArrayList<>();

//         List<TransactionResponse> transactionResponses = transactions.stream()
//                 .map(transaction -> {
//                     TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
//                     return transactionResponse;
//                 }).toList();
//
//         return transactionResponses;

        for (Transaction transaction : transactions) {
            TransactionResponse response = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
            if (transaction.getTransactionType() == TransactionType.PAYMENT) {
                payments.add(response);
            } else if (transaction.getTransactionType() == TransactionType.RECEIPT) {
                receipts.add(response);
            }
        }

        return new GetTransactionResponseAccordingParty(payments,receipts);
    }


    public List<GetTransactionResponseAccordingCompanyId> getAllTransactionByCompanyIdAndAccordingDate(Long companyId, String startingDate, String endingDate){

        Company company = companyRepository.findById(companyId)
                .orElseThrow(()-> new ResourceNotFoundException("Company with id : "+companyId+" is not found"));

        List<Transaction> transactions = transactionRepository.findAllByCompanyIdAndTransactionDateBetween(companyId,
                LocalDate.parse(startingDate),LocalDate.parse(endingDate));

        List<TransactionResponse> transactionResponses = transactions.stream()
                .map(transaction -> {
                    TransactionResponse transactionResponse = transactionMapper.convertTransactionIntoTransactionResponse(transaction);
                    return  transactionResponse;
                }).toList();

        // Group by Party
        Map<Long, List<Transaction>> transactionsByParty = transactions.stream()
                .collect(Collectors.groupingBy(t -> t.getParty().getPartyId()));

        List<GetTransactionResponseAccordingCompanyId> result = new ArrayList<>();

        for (Map.Entry<Long, List<Transaction>> entry : transactionsByParty.entrySet()) {
            Long partyId = entry.getKey();
            List<Transaction> partyTransactions = entry.getValue();

            String partyName = partyTransactions.get(0).getParty().getAccountName();

            BigDecimal totalPaymentAmount = partyTransactions.stream()
                    .filter(t -> t.getTransactionType() == TransactionType.PAYMENT)
                    .map(Transaction::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalReceiptAmount = partyTransactions.stream()
                    .filter(t -> t.getTransactionType() == TransactionType.RECEIPT)
                    .map(Transaction::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            result.add(new GetTransactionResponseAccordingCompanyId(
                    partyId,
                    partyName,
                    totalPaymentAmount,
                    totalReceiptAmount
            ));
        }

        return result;
    }

}
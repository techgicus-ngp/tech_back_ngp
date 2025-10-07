package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.TransactionDto.*;
import com.nagpurproperty.NagpurProperty.Entity.BankDetails;
import com.nagpurproperty.NagpurProperty.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {

//    List<Transaction> findAllByPartyAndTransactionDateBetween(Party party, LocalDate startingDate,LocalDate endingDate);
//
//
//    @Query("SELECT t FROM Transaction t JOIN t.party p JOIN p.company c WHERE c.companyId  =:companyId AND " +
//            "t.transactionDate >= :startingDate AND t.transactionDate <= :endingDate")
//    List<Transaction> findAllByCompanyIdAndTransactionDateBetween(@Param("companyId") Long companyId,
//                                                       @Param("startingDate") LocalDate startingDate,
//
//                                                       @Param("endingDate")   LocalDate endingDate);


    List<Transaction> findAllByBankDetails(BankDetails bankDetails);


    @Query("SELECT new com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponseWithPartyDetails(" +
            "t.transactionId,t.amount,t.transactionType,t.transactionMode," +
            "t.transactionDate," +
            "t.checkNo,t.onlineTransactionId,t.remark,t.documentUrl," +
            "p.partyId,p.partyName,p.phoneNo,p.address,p.emailId) " +
            "FROM Transaction t LEFT JOIN " +
            "t.party p where t.bankDetails.bankDetailsId =:bankId AND (t.transactionDate >= :startingDate AND " +
            "t.transactionDate <= :endingDate) ORDER BY t.transactionDate DESC")
    List<TransactionResponseWithPartyDetails> findAllTransactionByBankIdAndDate(@Param("bankId")Long bankId,
                                                                                @Param("startingDate") LocalDate startingDate, @Param("endingDate")LocalDate endingDate);


    @Query("SELECT new com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponseWithBankDetails(" +
            "t.transactionId,t.amount,t.transactionType,t.transactionMode," +
            "t.transactionDate," +
            "t.checkNo,t.onlineTransactionId,t.remark,t.documentUrl," +
            "b.bankDetailsId,b.bankName,b.accountNumber,b.ifscCode,b.branchName) " +
            "FROM Transaction t LEFT JOIN " +
            "t.bankDetails b where t.party.partyId =:partyId AND (t.transactionDate >= :startingDate AND " +
            "t.transactionDate <= :endingDate) ORDER BY t.transactionDate DESC")
    List<TransactionResponseWithBankDetails> findStartingAndEndingTransactionsByPartyId(@Param("partyId")Long partyId,
                                                                                        @Param("startingDate") LocalDate startingDate,
                                                                                        @Param("endingDate")LocalDate endingDate);


    @Query("SELECT new com.nagpurproperty.NagpurProperty.DTO.TransactionDto.TransactionResponseWithBankDetailAndPartDetail(" +
            "t.transactionId,t.amount,t.transactionType,t.transactionMode," +
            "t.transactionDate," +
            "t.checkNo,t.onlineTransactionId,t.remark,t.documentUrl," +
            "b.bankDetailsId,b.bankName,b.accountNumber,b.ifscCode,b.branchName," +
            "p.partyId,p.partyName,p.phoneNo,p.address,p.emailId) " +
            "FROM Transaction t LEFT JOIN " +
            "t.bankDetails b " +
            "LEFT JOIN t.party p " +
            "WHERE t.transactionDate >= :startingDate AND " +
            "t.transactionDate <= :endingDate ORDER BY t.transactionDate DESC")
     List<TransactionResponseWithBankDetailAndPartDetail> findStartingAndEndingTransactions(
             @Param("startingDate") LocalDate startingDate,
             @Param("endingDate")LocalDate endingDate);



    @Query(value = """
    SELECT 
        t.transaction_date AS transactionDate,
        t.total_credit_amount AS totalCreditAmount,
        t.total_debit_amount AS totalDebitAmount,

        (@opening_balance := @running_balance) AS openingBalance,
        (@running_balance := @running_balance + t.total_credit_amount - t.total_debit_amount) AS closingBalance,

        t.credit_cash_amount AS creditCashAmount,
        t.credit_check_amount AS creditCheckAmount,
        t.credit_bank_amount AS creditBankAmount,
        t.credit_dd_amount AS creditDdAmount,
        t.credit_online_amount AS creditOnlineAmount,
        t.credit_other_amount AS creditOtherAmount,

        t.debit_cash_amount AS debitCashAmount,
        t.debit_check_amount AS debitCheckAmount,
        t.debit_bank_amount AS debitBankAmount,
        t.debit_dd_amount AS debitDdAmount,
        t.debit_online_amount AS debitOnlineAmount,
        t.debit_other_amount AS debitOtherAmount,

        t.credit_cash_count AS creditCashCount,
        t.credit_check_count AS creditCheckCount,
        t.credit_bank_count AS creditBankCount,
        t.credit_dd_count AS creditDdCount,
        t.credit_online_count AS creditOnlineCount,
        t.credit_other_count AS creditOtherCount,

        t.debit_cash_count AS debitCashCount,
        t.debit_check_count AS debitCheckCount,
        t.debit_bank_count AS debitBankCount,
        t.debit_dd_count AS debitDdCount,
        t.debit_online_count AS debitOnlineCount,
        t.debit_other_count AS debitOtherCount

    FROM (
        SELECT 
            t.transaction_date,
            SUM(CASE WHEN t.transaction_type='CREDIT' THEN t.amount ELSE 0 END) AS total_credit_amount,
            SUM(CASE WHEN t.transaction_type='DEBIT' THEN t.amount ELSE 0 END) AS total_debit_amount,

            SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CASH' THEN t.amount ELSE 0 END) AS credit_cash_amount,
            SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CHECK' THEN t.amount ELSE 0 END) AS credit_check_amount,
            SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='BANK' THEN t.amount ELSE 0 END) AS credit_bank_amount,
            SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='DD' THEN t.amount ELSE 0 END) AS credit_dd_amount,
            SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='ONLINE' THEN t.amount ELSE 0 END) AS credit_online_amount,
            SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='OTHER' THEN t.amount ELSE 0 END) AS credit_other_amount,

            SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CASH' THEN t.amount ELSE 0 END) AS debit_cash_amount,
            SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CHECK' THEN t.amount ELSE 0 END) AS debit_check_amount,
            SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='BANK' THEN t.amount ELSE 0 END) AS debit_bank_amount,
            SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='DD' THEN t.amount ELSE 0 END) AS debit_dd_amount,
            SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='ONLINE' THEN t.amount ELSE 0 END) AS debit_online_amount,
            SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='OTHER' THEN t.amount ELSE 0 END) AS debit_other_amount,

            COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CASH' THEN 1 END) AS credit_cash_count,
            COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CHECK' THEN 1 END) AS credit_check_count,
            COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='BANK' THEN 1 END) AS credit_bank_count,
            COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='DD' THEN 1 END) AS credit_dd_count,
            COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='ONLINE' THEN 1 END) AS credit_online_count,
            COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='OTHER' THEN 1 END) AS credit_other_count,

            COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CASH' THEN 1 END) AS debit_cash_count,
            COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CHECK' THEN 1 END) AS debit_check_count,
            COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='BANK' THEN 1 END) AS debit_bank_count,
            COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='DD' THEN 1 END) AS debit_dd_count,
            COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='ONLINE' THEN 1 END) AS debit_online_count,
            COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='OTHER' THEN 1 END) AS debit_other_count

        FROM transaction t
        INNER JOIN bank_details b ON t.bank_id = b.bank_details_id
        WHERE b.bank_details_id = :bankId
          AND t.transaction_date BETWEEN :startingDate AND :endingDate
        GROUP BY t.transaction_date
        ORDER BY t.transaction_date ASC
    ) t
    JOIN (SELECT @running_balance := 0, @opening_balance := 0) vars
    """, nativeQuery = true)
    List<BankTransactionSummaryInterface> getBankTransactionSummaryAccordingDates(
            @Param("startingDate") LocalDate startingDate,
            @Param("endingDate") LocalDate endingDate,
            @Param("bankId") Long bankId
    );





//    @Query(value = """
//            SET @running_balance = 0;
//
//            SELECT
//                transaction_date as transactionDate,
//                total_credit_amount as totalCreditAmount,
//                total_debit_amount as totalDebitAmount,
//
//                (@opening_balance := @running_balance) AS openingBalance,
//
//                (@running_balance := @running_balance + total_credit_amount - total_debit_amount) AS closingBalance,
//
//                 credit_cash_amount as creditCashAmount, credit_check_amount as creditCheckAmount,
//                  credit_bank_amount as creditBankAmount, credit_dd_amount as creditDdAmount,
//                   credit_online_amount as creditOnlineAmount, credit_other_amount as creditOtherAmount,
//
//                debit_cash_amount as debitCashAmount, debit_check_amount as debitCheckAmount,
//                debit_bank_amount as debitBankAmount, debit_dd_amount as debitDdAmount,
//                 debit_online_amount as debitOnlineAmount, debit_other_amount as debitOtherAmount,
//
//                credit_cash_count as creditCashCount, credit_check_count as creditCheckCount,
//                credit_bank_count as creditBankCount, credit_dd_count as creditDdCount,
//                 credit_online_count as creditOnlineCount, credit_other_count as creditOtherCount,
//
//                debit_cash_count as debitCashCount, debit_check_count as debitCheckCount,
//                 debit_bank_count as debitBankCount, debit_dd_count as debitDdCount,
//                 debit_online_count as debitOnlineCount, debit_other_count as debitOtherCount
//
//
//            FROM (
//                SELECT
//                    t.transaction_date,
//                    SUM(CASE WHEN t.transaction_type='CREDIT' THEN t.amount ELSE 0 END) AS total_credit_amount,
//                    SUM(CASE WHEN t.transaction_type='DEBIT' THEN t.amount ELSE 0 END) AS total_debit_amount,
//
//                      SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CASH' THEN t.amount ELSE 0 END) AS credit_cash_amount,
//                    SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CHECK' THEN t.amount ELSE 0 END) AS credit_check_amount,
//                    SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='BANK' THEN t.amount ELSE 0 END) AS credit_bank_amount,
//                    SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='DD' THEN t.amount ELSE 0 END) AS credit_dd_amount,
//                    SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='ONLINE' THEN t.amount ELSE 0 END) AS credit_online_amount,
//                    SUM(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='OTHER' THEN t.amount ELSE 0 END) AS credit_other_amount,
//
//                    SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CASH' THEN t.amount ELSE 0 END) AS debit_cash_amount,
//                    SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CHECK' THEN t.amount ELSE 0 END) AS debit_check_amount,
//                    SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='BANK' THEN t.amount ELSE 0 END) AS debit_bank_amount,
//                    SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='DD' THEN t.amount ELSE 0 END) AS debit_dd_amount,
//                    SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='ONLINE' THEN t.amount ELSE 0 END) AS debit_online_amount,
//                    SUM(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='OTHER' THEN t.amount ELSE 0 END) AS debit_other_amount,
//
//                    COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CASH' THEN 1 END) AS credit_cash_count,
//                    COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='CHECK' THEN 1 END) AS credit_check_count,
//                    COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='BANK' THEN 1 END) AS credit_bank_count,
//                    COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='DD' THEN 1 END) AS credit_dd_count,
//                    COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='ONLINE' THEN 1 END) AS credit_online_count,
//                    COUNT(CASE WHEN t.transaction_type='CREDIT' AND t.transaction_mode='OTHER' THEN 1 END) AS credit_other_count,
//
//                    COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CASH' THEN 1 END) AS debit_cash_count,
//                    COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='CHECK' THEN 1 END) AS debit_check_count,
//                    COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='BANK' THEN 1 END) AS debit_bank_count,
//                    COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='DD' THEN 1 END) AS debit_dd_count,
//                    COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='ONLINE' THEN 1 END) AS debit_online_count,
//                    COUNT(CASE WHEN t.transaction_type='DEBIT' AND t.transaction_mode='OTHER' THEN 1 END) AS debit_other_count
//
//
//                FROM transaction t
//                INNER JOIN bank_details b ON t.bank_id = b.bank_details_id
//                WHERE b.bank_details_id = :bankId
//                  AND t.transaction_date BETWEEN :startingDate AND :endingDate
//                GROUP BY t.transaction_date
//                ORDER BY t.transaction_date ASC
//            ) AS t
//            """,nativeQuery = true)
//    List<BankTransactionSummaryInterface> getBankTransactionSummaryAccordingDates(
//            @Param("startingDate") LocalDate startingDate,
//            @Param("endingDate")LocalDate endingDate,
//            @Param("bankId") Long bankId
//    );
}
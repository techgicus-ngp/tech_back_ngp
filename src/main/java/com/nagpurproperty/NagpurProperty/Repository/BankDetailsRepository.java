package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.DTO.BankDetailDto.BankDetailInterface;
import com.nagpurproperty.NagpurProperty.Entity.BankDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BankDetailsRepository extends JpaRepository<BankDetails,Long> {

//    @Query(value = """
//            SELECT b.bank_details_id AS bankDetailsId,
//            b.bank_name AS bankName,
//            b.account_number AS accountNumber,
//            b.ifsc_code AS ifscCode,
//            b.branch_name AS branchName,
//            b.current_balance AS currentBalance,
//             sum(case when t.transaction_date = :todayDate
//            and t.transaction_type ='CREDIT' then amount else 0 end) AS todayReceiveAmount,
//             sum(case when t.transaction_date = :todayDate
//            and t.transaction_type ='DEBIT' then amount else 0 end) AS todaySendAmount,
//            sum(case when t.transaction_date < :todayDate
//            and t.transaction_type ='CREDIT' then amount
//            when t.transaction_date< :todayDate
//            and t.transaction_type = 'DEBIT' then -amount
//            else 0 end) AS todayOpeningAmount,
//            sum(case when t.transaction_date <= :todayDate
//            and t.transaction_type ='CREDIT' then amount
//            when t.transaction_date <= :todayDate
//            and t.transaction_type = 'DEBIT' then -amount
//            else 0 end) AS todayClosingAmount
//            from nagpurproperty.bank_details b
//            left join nagpurproperty.transaction t on b.bank_details_id = t.bank_id
//            group by
//            b.bank_details_id,
//            bank_name,
//            b.account_number,
//            b.ifsc_code,
//            b.branch_name,
//            b.current_balance
//            """,nativeQuery = true)
//    List<BankDetailInterface> findAllBankDetailWithTodayTransactionSummary(@Param("todayDate") LocalDate todayDate);


    @Query(value = """
            SELECT b.bank_details_id AS bankDetailsId,
            b.bank_name AS bankName,
            b.account_number AS accountNumber,
            b.ifsc_code AS ifscCode,
            b.branch_name AS branchName,
            b.current_balance AS currentBalance,
             sum(case when t.transaction_date = :todayDate
            and t.transaction_type ='CREDIT' then amount else 0 end) AS todayReceiveAmount,
             sum(case when t.transaction_date = :todayDate
            and t.transaction_type ='DEBIT' then amount else 0 end) AS todaySendAmount,
            sum(case when t.transaction_date < :todayDate
            and t.transaction_type ='CREDIT' then amount
            when t.transaction_date< :todayDate
            and t.transaction_type = 'DEBIT' then -amount
            else 0 end) AS todayOpeningAmount,
            sum(case when t.transaction_date <= :todayDate
            and t.transaction_type ='CREDIT' then amount
            when t.transaction_date <= :todayDate
            and t.transaction_type = 'DEBIT' then -amount
            else 0 end) AS todayClosingAmount
            from nagpurpropp .bank_details b
            left join nagpurpropp.transaction t on b.bank_details_id = t.bank_id
            group by 
            b.bank_details_id,
            b.bank_name,
            b.account_number,
            b.ifsc_code,
            b.branch_name,
            b.current_balance
            """,nativeQuery = true)
    List<BankDetailInterface> findAllBankDetailWithTodayTransactionSummary(@Param("todayDate") LocalDate todayDate);
}

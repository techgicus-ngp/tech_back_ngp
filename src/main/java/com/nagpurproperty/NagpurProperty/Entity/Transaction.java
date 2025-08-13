package com.nagpurproperty.NagpurProperty.Entity;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionMode;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TransactionType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
public class Transaction {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long transactionId;

     private BigDecimal amount;

     @Enumerated(EnumType.STRING)
     private TransactionType transactionType;

     @Enumerated(EnumType.STRING)
     private TransactionMode transactionMode;

     private LocalDate transactionDate;

     private String checkNo;

     private String onlineTransactionId;

     private String remark;

     private String documentUrl;

     private String bankName;


     @ManyToOne
     @JoinColumn(name = "party_id")
     private Party party;


     public Transaction() {
     }

     public Transaction(Long transactionId, BigDecimal amount, TransactionType transactionType, TransactionMode transactionMode, LocalDate transactionDate, String checkNo, String onlineTransactionId, String remark, String documentUrl, String bankName, Party party) {
          this.transactionId = transactionId;
          this.amount = amount;
          this.transactionType = transactionType;
          this.transactionMode = transactionMode;
          this.transactionDate = transactionDate;
          this.checkNo = checkNo;
          this.onlineTransactionId = onlineTransactionId;
          this.remark = remark;
          this.documentUrl = documentUrl;
          this.bankName = bankName;
          this.party = party;
     }

     public Long getTransactionId() {
          return transactionId;
     }

     public void setTransactionId(Long transactionId) {
          this.transactionId = transactionId;
     }

     public BigDecimal getAmount() {
          return amount;
     }

     public void setAmount(BigDecimal amount) {
          this.amount = amount;
     }

     public TransactionType getTransactionType() {
          return transactionType;
     }

     public void setTransactionType(TransactionType transactionType) {
          this.transactionType = transactionType;
     }

     public TransactionMode getTransactionMode() {
          return transactionMode;
     }

     public void setTransactionMode(TransactionMode transactionMode) {
          this.transactionMode = transactionMode;
     }

     public LocalDate getTransactionDate() {
          return transactionDate;
     }

     public void setTransactionDate(LocalDate transactionDate) {
          this.transactionDate = transactionDate;
     }

     public String getCheckNo() {
          return checkNo;
     }

     public void setCheckNo(String checkNo) {
          this.checkNo = checkNo;
     }

     public String getOnlineTransactionId() {
          return onlineTransactionId;
     }

     public void setOnlineTransactionId(String onlineTransactionId) {
          this.onlineTransactionId = onlineTransactionId;
     }

     public String getRemark() {
          return remark;
     }

     public void setRemark(String remark) {
          this.remark = remark;
     }

     public String getDocumentUrl() {
          return documentUrl;
     }

     public void setDocumentUrl(String documentUrl) {
          this.documentUrl = documentUrl;
     }

     public Party getParty() {
          return party;
     }

     public void setParty(Party party) {
          this.party = party;
     }

     public String getBankName() {
          return bankName;
     }

     public void setBankName(String bankName) {
          this.bankName = bankName;
     }
}
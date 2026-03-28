package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "general_ledger")
public class GeneralLedger {
    @Id
    @Column(name = "\"GLID\"")
    private String glId;
    @Column(name = "\"AccountNumber\"")
    private Long accountNumber;
    @Column(name = "\"BranchID\"")
    private String branchId;
    @Column(name = "\"AccountType\"")
    private String accountType;
    @Column(name = "\"Debit\"")
    private BigDecimal debit;
    @Column(name = "\"Credit\"")
    private BigDecimal credit;
    @Column(name = "\"Currency\"")
    private String currency;
    @Column(name = "\"TransactionDate\"")
    private LocalDate transactionDate;
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    @JsonIgnore
    private RawDataBatch rawDataBatch;

    public String getGlId() {
        return this.glId;
    }

    public Long getAccountNumber() {
        return this.accountNumber;
    }

    public String getBranchId() {
        return this.branchId;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public BigDecimal getDebit() {
        return this.debit;
    }

    public BigDecimal getCredit() {
        return this.credit;
    }

    public String getCurrency() {
        return this.currency;
    }

    public LocalDate getTransactionDate() {
        return this.transactionDate;
    }

    public RawDataBatch getRawDataBatch() {
        return this.rawDataBatch;
    }

    public void setGlId(final String glId) {
        this.glId = glId;
    }

    public void setAccountNumber(final Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBranchId(final String branchId) {
        this.branchId = branchId;
    }

    public void setAccountType(final String accountType) {
        this.accountType = accountType;
    }

    public void setDebit(final BigDecimal debit) {
        this.debit = debit;
    }

    public void setCredit(final BigDecimal credit) {
        this.credit = credit;
    }

    public void setCurrency(final String currency) {
        this.currency = currency;
    }

    public void setTransactionDate(final LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public void setRawDataBatch(final RawDataBatch rawDataBatch) {
        this.rawDataBatch = rawDataBatch;
    }

    public GeneralLedger() {
    }
}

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
@Table(name = "deposits")
public class Deposit {
    @Id
    @Column(name = "\"DepositID\"")
    private String depositId;
    @Column(name = "\"CustomerID\"")
    private Integer customerId;
    @Column(name = "\"BranchID\"")
    private String branchId;
    @Column(name = "\"DepositType\"")
    private String depositType;
    @Column(name = "\"Amount\"")
    private BigDecimal amount;
    @Column(name = "\"InterestRate\"")
    private BigDecimal interestRate;
    @Column(name = "\"Currency\"")
    private String currency;
    @Column(name = "\"OpenDate\"")
    private LocalDate openDate;
    @Column(name = "\"MaturityDate\"")
    private LocalDate maturityDate;
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    @JsonIgnore
    private RawDataBatch rawDataBatch;

    public String getDepositId() {
        return this.depositId;
    }

    public Integer getCustomerId() {
        return this.customerId;
    }

    public String getBranchId() {
        return this.branchId;
    }

    public String getDepositType() {
        return this.depositType;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public BigDecimal getInterestRate() {
        return this.interestRate;
    }

    public String getCurrency() {
        return this.currency;
    }

    public LocalDate getOpenDate() {
        return this.openDate;
    }

    public LocalDate getMaturityDate() {
        return this.maturityDate;
    }

    public RawDataBatch getRawDataBatch() {
        return this.rawDataBatch;
    }

    public void setDepositId(final String depositId) {
        this.depositId = depositId;
    }

    public void setCustomerId(final Integer customerId) {
        this.customerId = customerId;
    }

    public void setBranchId(final String branchId) {
        this.branchId = branchId;
    }

    public void setDepositType(final String depositType) {
        this.depositType = depositType;
    }

    public void setAmount(final BigDecimal amount) {
        this.amount = amount;
    }

    public void setInterestRate(final BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public void setCurrency(final String currency) {
        this.currency = currency;
    }

    public void setOpenDate(final LocalDate openDate) {
        this.openDate = openDate;
    }

    public void setMaturityDate(final LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public void setRawDataBatch(final RawDataBatch rawDataBatch) {
        this.rawDataBatch = rawDataBatch;
    }

    public Deposit() {
    }
}

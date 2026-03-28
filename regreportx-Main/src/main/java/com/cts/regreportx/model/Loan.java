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
@Table(name = "loans")
public class Loan {
    @Id
    @Column(name = "\"LoanID\"")
    private String loanId;
    @Column(name = "\"CustomerID\"")
    private Integer customerId;
    @Column(name = "\"BranchID\"")
    private String branchId;
    @Column(name = "\"LoanType\"")
    private String loanType;
    @Column(name = "\"LoanAmount\"")
    private BigDecimal loanAmount;
    @Column(name = "\"InterestRate\"")
    private BigDecimal interestRate;
    @Column(name = "\"Currency\"")
    private String currency;
    @Column(name = "\"StartDate\"")
    private LocalDate startDate;
    @Column(name = "\"MaturityDate\"")
    private LocalDate maturityDate;
    @Column(name = "\"Status\"")
    private String status;
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    @JsonIgnore
    private RawDataBatch rawDataBatch;

    public String getLoanId() {
        return this.loanId;
    }

    public Integer getCustomerId() {
        return this.customerId;
    }

    public String getBranchId() {
        return this.branchId;
    }

    public String getLoanType() {
        return this.loanType;
    }

    public BigDecimal getLoanAmount() {
        return this.loanAmount;
    }

    public BigDecimal getInterestRate() {
        return this.interestRate;
    }

    public String getCurrency() {
        return this.currency;
    }

    public LocalDate getStartDate() {
        return this.startDate;
    }

    public LocalDate getMaturityDate() {
        return this.maturityDate;
    }

    public String getStatus() {
        return this.status;
    }

    public RawDataBatch getRawDataBatch() {
        return this.rawDataBatch;
    }

    public void setLoanId(final String loanId) {
        this.loanId = loanId;
    }

    public void setCustomerId(final Integer customerId) {
        this.customerId = customerId;
    }

    public void setBranchId(final String branchId) {
        this.branchId = branchId;
    }

    public void setLoanType(final String loanType) {
        this.loanType = loanType;
    }

    public void setLoanAmount(final BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public void setInterestRate(final BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public void setCurrency(final String currency) {
        this.currency = currency;
    }

    public void setStartDate(final LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setMaturityDate(final LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public void setRawDataBatch(final RawDataBatch rawDataBatch) {
        this.rawDataBatch = rawDataBatch;
    }

    public Loan() {
    }
}

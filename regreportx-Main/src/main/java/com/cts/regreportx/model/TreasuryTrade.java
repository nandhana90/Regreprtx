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
@Table(name = "treasury")
public class TreasuryTrade {
    @Id
    @Column(name = "\"TradeID\"")
    private String tradeId;
    @Column(name = "\"Instrument\"")
    private String instrument;
    @Column(name = "\"Counterparty\"")
    private String counterparty;
    @Column(name = "\"Notional\"")
    private BigDecimal notional;
    @Column(name = "\"Currency\"")
    private String currency;
    @Column(name = "\"TradeDate\"")
    private LocalDate tradeDate;
    @Column(name = "\"MaturityDate\"")
    private LocalDate maturityDate;
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    @JsonIgnore
    private RawDataBatch rawDataBatch;

    public String getTradeId() {
        return this.tradeId;
    }

    public String getInstrument() {
        return this.instrument;
    }

    public String getCounterparty() {
        return this.counterparty;
    }

    public BigDecimal getNotional() {
        return this.notional;
    }

    public String getCurrency() {
        return this.currency;
    }

    public LocalDate getTradeDate() {
        return this.tradeDate;
    }

    public LocalDate getMaturityDate() {
        return this.maturityDate;
    }

    public RawDataBatch getRawDataBatch() {
        return this.rawDataBatch;
    }

    public void setTradeId(final String tradeId) {
        this.tradeId = tradeId;
    }

    public void setInstrument(final String instrument) {
        this.instrument = instrument;
    }

    public void setCounterparty(final String counterparty) {
        this.counterparty = counterparty;
    }

    public void setNotional(final BigDecimal notional) {
        this.notional = notional;
    }

    public void setCurrency(final String currency) {
        this.currency = currency;
    }

    public void setTradeDate(final LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }

    public void setMaturityDate(final LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public void setRawDataBatch(final RawDataBatch rawDataBatch) {
        this.rawDataBatch = rawDataBatch;
    }

    public TreasuryTrade() {
    }
}

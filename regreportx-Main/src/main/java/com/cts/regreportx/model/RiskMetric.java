package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "RiskMetric")
public class RiskMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MetricID")
    private Integer metricId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ReportID")
    private RegReport report;
    @Column(name = "MetricName")
    private String metricName;
    @Column(name = "MetricValue")
    private BigDecimal metricValue;
    @Column(name = "CalculationDate")
    private LocalDateTime calculationDate;

    public Integer getMetricId() {
        return this.metricId;
    }

    public RegReport getReport() {
        return this.report;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public BigDecimal getMetricValue() {
        return this.metricValue;
    }

    public LocalDateTime getCalculationDate() {
        return this.calculationDate;
    }

    public void setMetricId(final Integer metricId) {
        this.metricId = metricId;
    }

    public void setReport(final RegReport report) {
        this.report = report;
    }

    public void setMetricName(final String metricName) {
        this.metricName = metricName;
    }

    public void setMetricValue(final BigDecimal metricValue) {
        this.metricValue = metricValue;
    }

    public void setCalculationDate(final LocalDateTime calculationDate) {
        this.calculationDate = calculationDate;
    }

    public RiskMetric() {
    }
}

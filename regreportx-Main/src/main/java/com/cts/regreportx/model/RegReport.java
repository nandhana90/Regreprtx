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
import java.time.LocalDateTime;

@Entity
@Table(name = "RegReport")
public class RegReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReportID")
    private Integer reportId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TemplateID")
    private RegTemplate template;
    @Column(name = "Period")
    private String period;
    @Column(name = "GeneratedDate")
    private LocalDateTime generatedDate;
    @Column(name = "Status")
    private String status;

    public Integer getReportId() {
        return this.reportId;
    }

    public RegTemplate getTemplate() {
        return this.template;
    }

    public String getPeriod() {
        return this.period;
    }

    public LocalDateTime getGeneratedDate() {
        return this.generatedDate;
    }

    public String getStatus() {
        return this.status;
    }

    public void setReportId(final Integer reportId) {
        this.reportId = reportId;
    }

    public void setTemplate(final RegTemplate template) {
        this.template = template;
    }

    public void setPeriod(final String period) {
        this.period = period;
    }

    public void setGeneratedDate(final LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public RegReport() {
    }
}

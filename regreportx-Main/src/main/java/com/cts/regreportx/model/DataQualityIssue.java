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
@Table(name = "DataQualityIssue")
public class DataQualityIssue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IssueID")
    private Integer issueId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    private RawDataBatch batch;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RuleID")
    private ValidationRule rule;
    @Column(name = "RecordID")
    private String recordId;
    @Column(name = "Message")
    private String message;
    @Column(name = "Severity")
    private String severity;
    @Column(name = "LoggedDate")
    private LocalDateTime loggedDate;
    @Column(name = "Status")
    private String status;

    public Integer getIssueId() {
        return this.issueId;
    }

    public RawDataBatch getBatch() {
        return this.batch;
    }

    public ValidationRule getRule() {
        return this.rule;
    }

    public String getRecordId() {
        return this.recordId;
    }

    public String getMessage() {
        return this.message;
    }

    public String getSeverity() {
        return this.severity;
    }

    public LocalDateTime getLoggedDate() {
        return this.loggedDate;
    }

    public String getStatus() {
        return this.status;
    }

    public void setIssueId(final Integer issueId) {
        this.issueId = issueId;
    }

    public void setBatch(final RawDataBatch batch) {
        this.batch = batch;
    }

    public void setRule(final ValidationRule rule) {
        this.rule = rule;
    }

    public void setRecordId(final String recordId) {
        this.recordId = recordId;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setSeverity(final String severity) {
        this.severity = severity;
    }

    public void setLoggedDate(final LocalDateTime loggedDate) {
        this.loggedDate = loggedDate;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public DataQualityIssue() {
    }
}

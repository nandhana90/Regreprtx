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

@Entity
@Table(name = "ExceptionRecord")
public class ExceptionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ExceptionID")
    private Integer exceptionId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ReportID")
    private RegReport report;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FieldID")
    private TemplateField templateField;
    @Column(name = "Issue")
    private String issue;
    @Column(name = "Severity")
    private String severity;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AssignedTo")
    private User assignedUser;
    @Column(name = "Status")
    private String status;

    public Integer getExceptionId() {
        return this.exceptionId;
    }

    public RegReport getReport() {
        return this.report;
    }

    public TemplateField getTemplateField() {
        return this.templateField;
    }

    public String getIssue() {
        return this.issue;
    }

    public String getSeverity() {
        return this.severity;
    }

    public User getAssignedUser() {
        return this.assignedUser;
    }

    public String getStatus() {
        return this.status;
    }

    public void setExceptionId(final Integer exceptionId) {
        this.exceptionId = exceptionId;
    }

    public void setReport(final RegReport report) {
        this.report = report;
    }

    public void setTemplateField(final TemplateField templateField) {
        this.templateField = templateField;
    }

    public void setIssue(final String issue) {
        this.issue = issue;
    }

    public void setSeverity(final String severity) {
        this.severity = severity;
    }

    public void setAssignedUser(final User assignedUser) {
        this.assignedUser = assignedUser;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public ExceptionRecord() {
    }
}

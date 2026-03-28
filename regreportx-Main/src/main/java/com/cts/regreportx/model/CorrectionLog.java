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
@Table(name = "CorrectionLog")
public class CorrectionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CorrectionID")
    private Integer correctionId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ExceptionID")
    private ExceptionRecord exceptionRecord;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DataQualityIssueID")
    private DataQualityIssue dataQualityIssue;
    @Column(name = "OldValue")
    private String oldValue;
    @Column(name = "NewValue")
    private String newValue;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CorrectedBy")
    private User correctedByUser;
    @Column(name = "CorrectedDate")
    private LocalDateTime correctedDate;

    public Integer getCorrectionId() {
        return this.correctionId;
    }

    public ExceptionRecord getExceptionRecord() {
        return this.exceptionRecord;
    }

    public DataQualityIssue getDataQualityIssue() {
        return this.dataQualityIssue;
    }

    public String getOldValue() {
        return this.oldValue;
    }

    public String getNewValue() {
        return this.newValue;
    }

    public User getCorrectedByUser() {
        return this.correctedByUser;
    }

    public LocalDateTime getCorrectedDate() {
        return this.correctedDate;
    }

    public void setCorrectionId(final Integer correctionId) {
        this.correctionId = correctionId;
    }

    public void setExceptionRecord(final ExceptionRecord exceptionRecord) {
        this.exceptionRecord = exceptionRecord;
    }

    public void setDataQualityIssue(final DataQualityIssue dataQualityIssue) {
        this.dataQualityIssue = dataQualityIssue;
    }

    public void setOldValue(final String oldValue) {
        this.oldValue = oldValue;
    }

    public void setNewValue(final String newValue) {
        this.newValue = newValue;
    }

    public void setCorrectedByUser(final User correctedByUser) {
        this.correctedByUser = correctedByUser;
    }

    public void setCorrectedDate(final LocalDateTime correctedDate) {
        this.correctedDate = correctedDate;
    }

    public CorrectionLog() {
    }
}

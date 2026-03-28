package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "RawRecord")
public class RawRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RawRecordID")
    private Integer rawRecordId;
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    private RawDataBatch batch;
    @Column(name = "PayloadJSON", columnDefinition = "TEXT")
    private String payloadJson;
    @Column(name = "RecordDate")
    private LocalDateTime recordDate;

    public Integer getRawRecordId() {
        return this.rawRecordId;
    }

    public RawDataBatch getBatch() {
        return this.batch;
    }

    public String getPayloadJson() {
        return this.payloadJson;
    }

    public LocalDateTime getRecordDate() {
        return this.recordDate;
    }

    public void setRawRecordId(final Integer rawRecordId) {
        this.rawRecordId = rawRecordId;
    }

    public void setBatch(final RawDataBatch batch) {
        this.batch = batch;
    }

    public void setPayloadJson(final String payloadJson) {
        this.payloadJson = payloadJson;
    }

    public void setRecordDate(final LocalDateTime recordDate) {
        this.recordDate = recordDate;
    }

    public RawRecord() {
    }
}

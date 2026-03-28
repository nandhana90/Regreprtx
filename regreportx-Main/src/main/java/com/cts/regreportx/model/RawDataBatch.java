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
@Table(name = "RawDataBatch")
public class RawDataBatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BatchID")
    private Integer batchId;
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "SourceID")
    private DataSource source;
    @Column(name = "IngestedDate")
    private LocalDateTime ingestedDate;
    @Column(name = "RowCount")
    private Integer rowCount;
    @Column(name = "Status")
    private String status;

    public Integer getBatchId() {
        return this.batchId;
    }

    public DataSource getSource() {
        return this.source;
    }

    public LocalDateTime getIngestedDate() {
        return this.ingestedDate;
    }

    public Integer getRowCount() {
        return this.rowCount;
    }

    public String getStatus() {
        return this.status;
    }

    public void setBatchId(final Integer batchId) {
        this.batchId = batchId;
    }

    public void setSource(final DataSource source) {
        this.source = source;
    }

    public void setIngestedDate(final LocalDateTime ingestedDate) {
        this.ingestedDate = ingestedDate;
    }

    public void setRowCount(final Integer rowCount) {
        this.rowCount = rowCount;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public RawDataBatch() {
    }
}

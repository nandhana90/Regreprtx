package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DataSource")
public class DataSource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SourceID")
    private Integer sourceId;
    @Column(name = "Name")
    private String name;
    @Column(name = "SourceType")
    private String sourceType;
    @Column(name = "Schedule")
    private String schedule;
    @Column(name = "Status")
    private String status;

    public Integer getSourceId() {
        return this.sourceId;
    }

    public String getName() {
        return this.name;
    }

    public String getSourceType() {
        return this.sourceType;
    }

    public String getSchedule() {
        return this.schedule;
    }

    public String getStatus() {
        return this.status;
    }

    public void setSourceId(final Integer sourceId) {
        this.sourceId = sourceId;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setSourceType(final String sourceType) {
        this.sourceType = sourceType;
    }

    public void setSchedule(final String schedule) {
        this.schedule = schedule;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public DataSource() {
    }
}

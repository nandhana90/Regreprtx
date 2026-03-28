package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "RegTemplate")
public class RegTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TemplateID")
    private Integer templateId;
    @Column(name = "RegulationCode")
    private String regulationCode;
    @Column(name = "Description")
    private String description;
    @Column(name = "Frequency")
    private String frequency;
    @Column(name = "Status")
    private String status;

    public Integer getTemplateId() {
        return this.templateId;
    }

    public String getRegulationCode() {
        return this.regulationCode;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFrequency() {
        return this.frequency;
    }

    public String getStatus() {
        return this.status;
    }

    public void setTemplateId(final Integer templateId) {
        this.templateId = templateId;
    }

    public void setRegulationCode(final String regulationCode) {
        this.regulationCode = regulationCode;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public void setFrequency(final String frequency) {
        this.frequency = frequency;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public RegTemplate() {
    }
}

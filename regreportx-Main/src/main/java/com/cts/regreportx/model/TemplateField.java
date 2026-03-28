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
@Table(name = "TemplateField")
public class TemplateField {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FieldID")
    private Integer fieldId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TemplateID")
    private RegTemplate template;
    @Column(name = "FieldName")
    private String fieldName;
    @Column(name = "DataType")
    private String dataType;
    @Column(name = "MappingExpression")
    private String mappingExpression;
    @Column(name = "RequiredFlag")
    private Boolean requiredFlag;

    public Integer getFieldId() {
        return this.fieldId;
    }

    public RegTemplate getTemplate() {
        return this.template;
    }

    public String getFieldName() {
        return this.fieldName;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getMappingExpression() {
        return this.mappingExpression;
    }

    public Boolean getRequiredFlag() {
        return this.requiredFlag;
    }

    public void setFieldId(final Integer fieldId) {
        this.fieldId = fieldId;
    }

    public void setTemplate(final RegTemplate template) {
        this.template = template;
    }

    public void setFieldName(final String fieldName) {
        this.fieldName = fieldName;
    }

    public void setDataType(final String dataType) {
        this.dataType = dataType;
    }

    public void setMappingExpression(final String mappingExpression) {
        this.mappingExpression = mappingExpression;
    }

    public void setRequiredFlag(final Boolean requiredFlag) {
        this.requiredFlag = requiredFlag;
    }

    public TemplateField() {
    }
}

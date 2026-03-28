package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ValidationRule")
public class ValidationRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RuleID")
    private Integer ruleId;
    @Column(name = "Name")
    private String name;
    @Column(name = "RuleExpression")
    private String ruleExpression;
    @Column(name = "Severity")
    private String severity;
    @Column(name = "Status")
    private String status;

    public Integer getRuleId() {
        return this.ruleId;
    }

    public String getName() {
        return this.name;
    }

    public String getRuleExpression() {
        return this.ruleExpression;
    }

    public String getSeverity() {
        return this.severity;
    }

    public String getStatus() {
        return this.status;
    }

    public void setRuleId(final Integer ruleId) {
        this.ruleId = ruleId;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setRuleExpression(final String ruleExpression) {
        this.ruleExpression = ruleExpression;
    }

    public void setSeverity(final String severity) {
        this.severity = severity;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public ValidationRule() {
    }
}

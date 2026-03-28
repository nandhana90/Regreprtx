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
@Table(name = "FilingWorkflow")
public class FilingWorkflow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "WorkflowID")
    private Integer workflowId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ReportID")
    private RegReport report;
    @Column(name = "StepName")
    private String stepName;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ActorID")
    private User actor;
    @Column(name = "StepDate")
    private LocalDateTime stepDate;
    @Column(name = "Status")
    private String status;

    public Integer getWorkflowId() {
        return this.workflowId;
    }

    public RegReport getReport() {
        return this.report;
    }

    public String getStepName() {
        return this.stepName;
    }

    public User getActor() {
        return this.actor;
    }

    public LocalDateTime getStepDate() {
        return this.stepDate;
    }

    public String getStatus() {
        return this.status;
    }

    public void setWorkflowId(final Integer workflowId) {
        this.workflowId = workflowId;
    }

    public void setReport(final RegReport report) {
        this.report = report;
    }

    public void setStepName(final String stepName) {
        this.stepName = stepName;
    }

    public void setActor(final User actor) {
        this.actor = actor;
    }

    public void setStepDate(final LocalDateTime stepDate) {
        this.stepDate = stepDate;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public FilingWorkflow() {
    }
}

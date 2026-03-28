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
@Table(name = "AuditLog")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AuditID")
    private Integer auditId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UserID")
    private User user;
    @Column(name = "Action")
    private String action;
    @Column(name = "Resource")
    private String resource;
    @Column(name = "Timestamp")
    private LocalDateTime timestamp;
    @Column(name = "Metadata", columnDefinition = "TEXT")
    private String metadata;

    public Integer getAuditId() {
        return this.auditId;
    }

    public User getUser() {
        return this.user;
    }

    public String getAction() {
        return this.action;
    }

    public String getResource() {
        return this.resource;
    }

    public LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public void setAuditId(final Integer auditId) {
        this.auditId = auditId;
    }

    public void setUser(final User user) {
        this.user = user;
    }

    public void setAction(final String action) {
        this.action = action;
    }

    public void setResource(final String resource) {
        this.resource = resource;
    }

    public void setTimestamp(final LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setMetadata(final String metadata) {
        this.metadata = metadata;
    }

    public AuditLog() {
    }
}

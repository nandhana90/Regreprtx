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
@Table(name = "Notification")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NotificationID")
    private Integer notificationId;
    @ManyToOne
    @JoinColumn(name = "UserID")
    private User user;
    @Column(name = "Message")
    private String message;
    @Column(name = "Category")
    private String category;
    @Column(name = "Status")
    private String status;
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;

    public Integer getNotificationId() {
        return this.notificationId;
    }

    public User getUser() {
        return this.user;
    }

    public String getMessage() {
        return this.message;
    }

    public String getCategory() {
        return this.category;
    }

    public String getStatus() {
        return this.status;
    }

    public LocalDateTime getCreatedDate() {
        return this.createdDate;
    }

    public void setNotificationId(final Integer notificationId) {
        this.notificationId = notificationId;
    }

    public void setUser(final User user) {
        this.user = user;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public void setCategory(final String category) {
        this.category = category;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public void setCreatedDate(final LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public Notification() {
    }
}

package com.network.orchestration.taskmanager.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
@Entity
@Table(name = "log_entries")
public class LogEntry{
    


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "order_id",nullable = false)
    private Order order;

    private String action;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String autoService;

    private String logLevel;

    private LocalDateTime timesstamp;

    @PrePersist
    protected void onCreate(){

    }

    public LogEntry() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAutoService() {
        return autoService;
    }

    public void setAutoService(String autoService) {
        this.autoService = autoService;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }

    public LocalDateTime getTimesstamp() {
        return timesstamp;
    }

    public void setTimesstamp(LocalDateTime timesstamp) {
        this.timesstamp = timesstamp;
    }

    

    
}

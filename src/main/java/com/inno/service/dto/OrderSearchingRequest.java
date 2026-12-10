package com.inno.service.dto;

import java.time.LocalDateTime;

public class OrderSearchingRequest {
    private String value;
    private LocalDateTime createdFrom;
    private LocalDateTime createdTo;

    public OrderSearchingRequest(String value, LocalDateTime createdFrom, LocalDateTime createdTo) {
        this.value = value;
        this.createdFrom = createdFrom;
        this.createdTo = createdTo;
    }

    public OrderSearchingRequest() {
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public LocalDateTime getCreatedFrom() {
        return createdFrom;
    }

    public void setCreatedFrom(LocalDateTime createdFrom) {
        this.createdFrom = createdFrom;
    }

    public LocalDateTime getCreatedTo() {
        return createdTo;
    }

    public void setCreatedTo(LocalDateTime createdTo) {
        this.createdTo = createdTo;
    }
}

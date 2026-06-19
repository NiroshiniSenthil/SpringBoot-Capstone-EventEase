package com.eventease.dto;

import jakarta.validation.constraints.NotNull;

public class RegistrationDTO {

    @NotNull
    private Long userId;

    @NotNull
    private Long eventId;

    // Getters and Setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }
    
}
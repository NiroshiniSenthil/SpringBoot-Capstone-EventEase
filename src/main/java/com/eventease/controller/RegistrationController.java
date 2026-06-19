package com.eventease.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventease.dto.RegistrationDTO;
import com.eventease.entity.Registration;
import com.eventease.service.RegistrationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/registrations")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<Registration> registerUser(
            @Valid @RequestBody RegistrationDTO dto) {

        return new ResponseEntity<>(
                registrationService.registerUser(dto),
                HttpStatus.CREATED);
    }

    @GetMapping("/event/{eventId}")
    public List<Registration> getByEvent(
            @PathVariable Long eventId) {

        return registrationService.getRegistrationsByEvent(eventId);
    }
}
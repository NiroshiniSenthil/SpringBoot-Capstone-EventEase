package com.eventease.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.eventease.dto.RegistrationDTO;
import com.eventease.entity.Event;
import com.eventease.entity.Registration;
import com.eventease.entity.User;
import com.eventease.exception.ResourceNotFoundException;
import com.eventease.repository.EventRepository;
import com.eventease.repository.RegistrationRepository;
import com.eventease.repository.UserRepository;
import com.eventease.service.RegistrationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Override
    public Registration registerUser(RegistrationDTO dto) {

        User user = userRepository.findById(dto.getUserId()).orElseThrow(() ->new ResourceNotFoundException("User not found"));

        Event event = eventRepository.findById(dto.getEventId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found"));

        Registration registration = new Registration();

        registration.setUser(user);
        registration.setEvent(event);
        registration.setRegistrationDate(LocalDate.now());

        return registrationRepository.save(registration);
    }

    @Override
    public List<Registration> getRegistrationsByEvent(Long eventId) {
        return registrationRepository.findByEventId(eventId);
    }
}
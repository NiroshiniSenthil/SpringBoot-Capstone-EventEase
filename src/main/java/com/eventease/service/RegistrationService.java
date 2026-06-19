package com.eventease.service;

import java.util.List;

import com.eventease.dto.RegistrationDTO;
import com.eventease.entity.Registration;

public interface RegistrationService {

    Registration registerUser(RegistrationDTO dto);

    List<Registration> getRegistrationsByEvent(Long eventId);
}
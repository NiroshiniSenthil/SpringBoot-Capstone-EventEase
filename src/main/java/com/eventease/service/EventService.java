package com.eventease.service;

import java.util.List;
import com.eventease.dto.EventDTO;
import com.eventease.dto.EventRequestDTO;
import com.eventease.dto.EventResponseDTO;
import com.eventease.entity.Event;

public interface EventService {

    Event createEvent(EventDTO eventDTO);

    EventResponseDTO createEvent(EventRequestDTO eventRequestDTO);

    EventResponseDTO getEventById(Long id);

    List<EventResponseDTO> getAllEvents();

    EventResponseDTO updateEvent(Long id, EventRequestDTO eventRequestDTO);

    void deleteEvent(Long id);
}

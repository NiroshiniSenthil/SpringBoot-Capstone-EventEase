package com.eventease.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.eventease.dto.EventDTO;
import com.eventease.dto.EventRequestDTO;
import com.eventease.dto.EventResponseDTO;
import com.eventease.entity.Event;
import com.eventease.exception.ResourceNotFoundException;
import com.eventease.repository.EventRepository;
import com.eventease.service.EventService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    public Event createEvent(EventDTO dto) {
        // --- BUGGY CODE DEBUGGING FIXES & JUSTIFICATIONS ---
        // 1. Bug: In the original code, the condition checked `event.getTitle().length() < 0`.
        //    Justification: A String length can never be less than zero. If the title was empty, 
        //    its length would be 0, so the validation would pass incorrectly. Furthermore, 
        //    if title was null, it would throw a NullPointerException.
        //    Fix: Check if the title is null or blank using `title == null || title.trim().isEmpty()`.
        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Event title cannot be null or empty");
        }

        // 2. Bug: The original code used field injection (`@Autowired` on a private field).
        //    Justification: Field injection makes unit testing difficult (requires reflection/MockitoRunner) 
        //    and can lead to circular dependencies.
        //    Fix: Constructor injection is used (facilitated by Lombok's `@RequiredArgsConstructor` 
        //    and the `private final` repository declaration).

        // 3. Bug: The original code took the JPA Entity (`Event`) directly as a parameter.
        //    Justification: Exposing entities directly in API endpoints tightly couples the 
        //    persistence model to the API request contract.
        //    Fix: Accept a DTO (`EventDTO`) and map its properties to a new `Event` entity inside the service.

        // 4. Bug: The original code threw a generic `RuntimeException("Invalid title")`.
        //    Justification: Throwing raw `RuntimeException` is a bad practice as it prevents selective 
        //    exception handling in `@ControllerAdvice`.
        //    Fix: Throw `IllegalArgumentException`, which is mapped to a HTTP 400 Bad Request.

        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());

        return eventRepository.save(event);
    }

    @Override
    public EventResponseDTO createEvent(EventRequestDTO dto) {
        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Event title cannot be null or empty");
        }

        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());

        Event saved = eventRepository.save(event);
        return mapToResponse(saved);
    }

    @Override
    public EventResponseDTO getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
        return mapToResponse(event);
    }

    @Override
    public List<EventResponseDTO> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EventResponseDTO updateEvent(Long id, EventRequestDTO dto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));

        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Event title cannot be null or empty");
        }

        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(dto.getDate());
        event.setLocation(dto.getLocation());

        Event updated = eventRepository.save(event);
        return mapToResponse(updated);
    }

    @Override
    public void deleteEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
        eventRepository.delete(event);
    }

    private EventResponseDTO mapToResponse(Event event) {
        return new EventResponseDTO(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getDate(),
                event.getLocation()
        );
    }
}
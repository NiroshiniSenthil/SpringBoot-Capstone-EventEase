package com.eventease.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.eventease.dto.EventDTO;
import com.eventease.dto.EventRequestDTO;
import com.eventease.dto.EventResponseDTO;
import com.eventease.entity.Event;
import com.eventease.service.EventService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

   
    @PostMapping("/events")
    public ResponseEntity<Event> createEvent(
            @Valid @RequestBody EventDTO dto) {

        return new ResponseEntity<>(
                eventService.createEvent(dto),
                HttpStatus.CREATED);
    }

   
    @PostMapping("/api/events")
    public ResponseEntity<EventResponseDTO> create(
            @RequestBody @Valid EventRequestDTO dto) {
        return new ResponseEntity<>(
                eventService.createEvent(dto),
                HttpStatus.CREATED);
    }

    @GetMapping({"/api/events/{id}", "/events/{id}"})
    public ResponseEntity<EventResponseDTO> getById(
            @PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @GetMapping({"/api/events", "/events"})
    public ResponseEntity<List<EventResponseDTO>> getAll() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @PutMapping({"/api/events/{id}", "/events/{id}"})
    public ResponseEntity<EventResponseDTO> update(
            @PathVariable Long id,
            @RequestBody @Valid EventRequestDTO dto) {
        return ResponseEntity.ok(eventService.updateEvent(id, dto));
    }

    @DeleteMapping({"/api/events/{id}", "/events/{id}"})
    public ResponseEntity<String> delete(
            @PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.ok("Deleted");
    }
}

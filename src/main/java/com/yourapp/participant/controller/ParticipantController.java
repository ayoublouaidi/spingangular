package com.yourapp.participant.controller;

import com.yourapp.participant.entity.Participant;
import com.yourapp.participant.repository.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/participants")
@CrossOrigin(origins = "http://localhost:4200")
public class ParticipantController {

    @Autowired
    private ParticipantRepository participantRepository;

    @PostMapping("/register")
    public ResponseEntity<Participant> register(@Valid @RequestBody Participant participant) {
        if (participant.getStatus() == null || participant.getStatus().isBlank()) {
            participant.setStatus("inscrit");
        }
        return ResponseEntity.ok(participantRepository.save(participant));
    }

    @GetMapping
    public ResponseEntity<List<Participant>> getAll() {
        return ResponseEntity.ok(participantRepository.findAll());
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Participant>> getByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(participantRepository.findByEventId(eventId));
    }
}

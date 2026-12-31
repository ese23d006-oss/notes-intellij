package com.example.notes.presentation.controller;

import com.example.notes.application.service.NoteService;
import com.example.notes.domain.entity.Note;
import com.example.notes.presentation.dto.NoteRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public List<Note> getAll() {
        return noteService.getAll();
    }

    @GetMapping("/{id}")
    public Note getById(@PathVariable Long id) {
        return noteService.getById(id);
    }

    @GetMapping("/search")
    public List<Note> search(@RequestParam String title) {
        return noteService.search(title);
    }

    @PostMapping
    public Note create(@Valid @RequestBody NoteRequest request) {
        return noteService.create(request.toNote());
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @Valid @RequestBody NoteRequest request) {
        return noteService.update(id, request.toNote());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        noteService.delete(id);
    }
}
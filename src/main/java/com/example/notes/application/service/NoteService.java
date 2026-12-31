package com.example.notes.application.service;

import com.example.notes.domain.entity.Note;
import com.example.notes.domain.exception.NoteNotFoundException;
import com.example.notes.domain.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public List<Note> getAll() {
        return noteRepository.findAll();
    }

    public Note getById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));
    }

    public Note create(Note note) {
        return noteRepository.save(note);
    }

    public Note update(Long id, Note data) {
        Note note = getById(id);
        note.setTitle(data.getTitle());
        note.setContent(data.getContent());
        return noteRepository.save(note);
    }

    public void delete(Long id) {
        noteRepository.delete(getById(id));
    }

    public List<Note> search(String title) {
        return noteRepository.findByTitleContainingIgnoreCase(title);
    }
}
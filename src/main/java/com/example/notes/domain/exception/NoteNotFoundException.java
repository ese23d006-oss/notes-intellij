package com.example.notes.domain.exception;

public class NoteNotFoundException extends RuntimeException {
    public NoteNotFoundException(Long id) {
        super("Note олдсонгүй: " + id);
    }
}
package com.example.notes.presentation.dto;

import com.example.notes.domain.entity.Note;
import jakarta.validation.constraints.NotBlank;

public record NoteRequest(
        @NotBlank(message = "Гарчиг хоосон байж болохгүй")
        String title,
        String content
) {
    public Note toNote() {
        Note note = new Note();
        note.setTitle(title);
        note.setContent(content);
        return note;
    }
}
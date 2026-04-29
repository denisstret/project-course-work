package com.sakunov.notesservice.service;

import com.sakunov.notesservice.dto.NoteDto;
import com.sakunov.notesservice.model.Note;
import com.sakunov.notesservice.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public List<NoteDto> getAllNotes() {
        return noteRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public NoteDto getNoteById(Long id) {
        return noteRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    public NoteDto createNote(String title, String content) {
        Note note = new Note(title, content);
        Note savedNote = noteRepository.save(note);
        return convertToDto(savedNote);
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }

    private NoteDto convertToDto(Note note) {
        return new NoteDto(note.getId(), note.getTitle(), note.getContent());
    }
}

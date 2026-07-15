package com.beageek.notesapp.service;

import com.beageek.notesapp.repository.NoteRepository;
import com.beageek.notesapp.entity.Note;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public Note createNote(Note note) {
        return noteRepository.save(note);
    }

    public List<Note> findAll() {
        return noteRepository.findAll();
    }
}

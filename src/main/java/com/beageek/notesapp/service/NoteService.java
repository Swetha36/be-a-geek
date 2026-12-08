package com.beageek.notesapp.service;

import com.beageek.notesapp.exception.NoteNotFoundException;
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

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note getNote(Long id) {
        return noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException("No Note present with the requested id " + id));
    }

    public Note updateNote(Long id, Note note) {
        Note existingNote = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException("No Note found with the given id " + id));
        existingNote.setTitle(note.getTitle());
        existingNote.setContent(note.getContent());
        return noteRepository.save(existingNote);
    }

    public void deleteNote(Long id) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException("No Note found with the given id " + id));
        noteRepository.delete(note);
    }
}

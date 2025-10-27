package com.example.notesbackend.service;

import com.example.notesbackend.model.Note;
import com.example.notesbackend.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service providing CRUD operations on notes.
 */
@Service
public class NoteService {

    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    // PUBLIC_INTERFACE
    public Note create(Note note) {
        return repository.save(note);
    }

    // PUBLIC_INTERFACE
    public List<Note> findAll() {
        return repository.findAll();
    }

    // PUBLIC_INTERFACE
    public Note findById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Note with id " + id + " not found"));
    }

    // PUBLIC_INTERFACE
    public Note update(Long id, Note updated) {
        Note existing = findById(id);
        existing.setTitle(updated.getTitle());
        existing.setContent(updated.getContent());
        return repository.save(existing);
    }

    // PUBLIC_INTERFACE
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Note with id " + id + " not found");
        }
        repository.deleteById(id);
    }

    /**
     * Exception for 404 cases.
     */
    public static class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }
}

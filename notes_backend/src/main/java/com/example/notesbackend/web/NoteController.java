package com.example.notesbackend.web;

import com.example.notesbackend.model.Note;
import com.example.notesbackend.service.NoteService;
import com.example.notesbackend.web.dto.NoteDtos;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST Controller for Notes CRUD.
 */
@RestController
@RequestMapping(path = "/api/notes", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Notes", description = "CRUD operations for notes")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    /**
     * Create a new note.
     */
    // PUBLIC_INTERFACE
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Create note",
            description = "Creates a new note. Title is required.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Created",
                            content = @Content(schema = @Schema(implementation = NoteDtos.Response.class))),
                    @ApiResponse(responseCode = "400", description = "Validation error",
                            content = @Content(schema = @Schema(implementation = Map.class)))
            }
    )
    public ResponseEntity<NoteDtos.Response> create(@Valid @RequestBody NoteDtos.CreateRequest request) {
        Note saved = service.create(request.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED).body(NoteDtos.Response.from(saved));
    }

    /**
     * List all notes.
     */
    // PUBLIC_INTERFACE
    @GetMapping
    @Operation(summary = "List notes", description = "Returns all notes")
    public List<NoteDtos.Response> list() {
        return service.findAll().stream().map(NoteDtos.Response::from).collect(Collectors.toList());
    }

    /**
     * Get a note by id.
     */
    // PUBLIC_INTERFACE
    @GetMapping("/{id}")
    @Operation(summary = "Get note", description = "Returns a single note by id")
    public NoteDtos.Response get(
            @Parameter(description = "Note id", example = "1") @PathVariable Long id) {
        return NoteDtos.Response.from(service.findById(id));
    }

    /**
     * Update a note by id.
     */
    // PUBLIC_INTERFACE
    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Update note", description = "Updates a note by id. Title is required.")
    public NoteDtos.Response update(
            @Parameter(description = "Note id", example = "1") @PathVariable Long id,
            @Valid @RequestBody NoteDtos.UpdateRequest request) {
        Note existing = service.findById(id);
        request.applyTo(existing);
        return NoteDtos.Response.from(service.update(id, existing));
    }

    /**
     * Delete a note by id.
     */
    // PUBLIC_INTERFACE
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete note", description = "Deletes a note by id")
    public ResponseEntity<Void> delete(@Parameter(description = "Note id", example = "1") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Handle validation errors uniformly (400 with field messages).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = ex.getBindingResult().getAllErrors().stream()
                .collect(Collectors.toMap(
                        err -> ((FieldError) err).getField(),
                        err -> err.getDefaultMessage(),
                        (a, b) -> a
                ));
        return ResponseEntity.badRequest().body(errors);
    }

    /**
     * Map resource not found from service to 404.
     */
    @ExceptionHandler(NoteService.ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(NoteService.ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }
}

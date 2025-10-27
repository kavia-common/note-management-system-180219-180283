package com.example.notesbackend.web.dto;

import com.example.notesbackend.model.Note;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

import java.time.OffsetDateTime;

/**
 * DTOs for Note operations.
 */
public class NoteDtos {

    @Schema(name = "NoteCreateRequest", description = "Payload to create a note")
    public static class CreateRequest {
        @NotBlank(message = "title is required")
        @Schema(description = "Title of the note", example = "Shopping List", requiredMode = Schema.RequiredMode.REQUIRED)
        public String title;

        @Schema(description = "Content of the note", example = "Eggs, Milk, Bread")
        public String content;

        public Note toEntity() {
            return new Note(title, content);
        }
    }

    @Schema(name = "NoteUpdateRequest", description = "Payload to update a note")
    public static class UpdateRequest {
        @NotBlank(message = "title is required")
        @Schema(description = "Title of the note", example = "Updated title", requiredMode = Schema.RequiredMode.REQUIRED)
        public String title;

        @Schema(description = "Content of the note", example = "Updated content")
        public String content;

        public Note applyTo(Note note) {
            note.setTitle(title);
            note.setContent(content);
            return note;
        }
    }

    @Schema(name = "NoteResponse", description = "Representation of a note")
    public static class Response {
        @Schema(description = "Unique identifier", example = "1")
        public Long id;

        @Schema(description = "Title of the note")
        public String title;

        @Schema(description = "Content of the note")
        public String content;

        @Schema(description = "Creation timestamp (UTC)")
        public OffsetDateTime createdAt;

        @Schema(description = "Last update timestamp (UTC)")
        public OffsetDateTime updatedAt;

        public static Response from(Note note) {
            Response r = new Response();
            r.id = note.getId();
            r.title = note.getTitle();
            r.content = note.getContent();
            r.createdAt = note.getCreatedAt();
            r.updatedAt = note.getUpdatedAt();
            return r;
        }
    }
}

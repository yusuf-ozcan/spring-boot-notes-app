package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.NoteCreateRequest;
import com.example.demo.dto.NoteUpdateRequest;
import com.example.demo.model.Note;
import com.example.demo.service.NoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    // READ - Listeleme
    @GetMapping
    public List<Note> getAllNotes() {
        return noteService.getAllNotesSorted();
    }

    // CREATE - Not ekleme
    @PostMapping
    public Note createNote(@Valid @RequestBody NoteCreateRequest request) {
        return noteService.saveNote(request);
    }

    // UPDATE - Not güncelleme
    @PutMapping("/{id}")
    public Note updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteUpdateRequest request) {

        return noteService.updateNote(id, request);
    }

    // DELETE - Not silme
    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
    }


    // NoteController.java içine eklenecek metod:
    @GetMapping("/search")
    public List<Note> searchNotes(@RequestParam String query) {
        return noteService.searchNotes(query);
    }

}

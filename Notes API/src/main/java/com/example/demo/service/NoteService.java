package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; // EKLENDİ

import com.example.demo.dto.NoteCreateRequest;
import com.example.demo.dto.NoteUpdateRequest; // EKLENDİ
import com.example.demo.model.Category;
import com.example.demo.model.Note;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.NoteRepository;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private CategoryRepository categoryRepository; // EKLENDİ (Kategorileri bulmak için)

    // READ - Listeleme
    public List<Note> getAllNotesSorted() {
        return noteRepository.findAllByOrderByCreatedAtDesc();
    }

    // CREATE - Not ekleme (Kategori ile birlikte)
    public Note saveNote(NoteCreateRequest request) {
        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());

        // Kategori ID gelmişse, kategoriyi bul ve nota bağla
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElse(null); // Kategori bulunamazsa null bırakır
            note.setCategory(category);
        }

        return noteRepository.save(note);
    }

    // UPDATE - Not güncelleme (Kategori ile birlikte)
    public Note updateNote(Long id, NoteUpdateRequest request) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Note not found with id: " + id)
                );

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());

        // Güncelleme sırasında kategori değişikliğini uygula
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElse(null);
            note.setCategory(category);
        }

        return noteRepository.save(note);
    }

    // DELETE - Not silme
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new RuntimeException("Note not found with id: " + id);
        }
        noteRepository.deleteById(id);
    }

    // SEARCH - Arama
    public List<Note> searchNotes(String query) {
        return noteRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(query, query);
    }
}
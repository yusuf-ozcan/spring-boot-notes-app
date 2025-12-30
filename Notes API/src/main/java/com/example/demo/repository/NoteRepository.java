package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Note;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    // 1. Mevcut Özellik: Notları tarihe göre yeniden eskiye (azalan) sıralar
    List<Note> findAllByOrderByCreatedAtDesc();

    // 2. Yeni Özellik: Başlık veya içerik içinde büyük/küçük harf duyarsız arama yapar
    // Spring Data JPA bu uzun metot isminden otomatik olarak SQL "LIKE" sorgusu üretir
    List<Note> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content);
}
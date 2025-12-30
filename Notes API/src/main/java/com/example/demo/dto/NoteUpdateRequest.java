package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data // Getter ve Setter'ları otomatik oluşturur
public class NoteUpdateRequest {

    @NotBlank(message = "Başlık boş olamaz")
    private String title;

    @NotBlank(message = "İçerik boş olamaz")
    @Size(min = 3, message = "İçerik en az 3 karakter olmalıdır")
    private String content;

    private Long categoryId; // Güncelleme sırasında kategoriyi değiştirebilmek için ekledik
}
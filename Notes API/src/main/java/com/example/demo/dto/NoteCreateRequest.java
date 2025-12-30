package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data // Bu sayede getter, setter ve toString otomatik oluşur
public class NoteCreateRequest {

    @NotBlank(message = "Başlık boş olamaz")
    private String title;

    @NotBlank(message = "İçerik boş olamaz")
    @Size(min = 3, message = "İçerik en az 3 karakter olmalıdır") // 10 karakter test yaparken seni yorabilir, 3 idealdir
    private String content;

    private Long categoryId; // Kategori ilişkisi için ekledik
}
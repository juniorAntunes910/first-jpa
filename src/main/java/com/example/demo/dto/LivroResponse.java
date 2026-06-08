package com.example.demo.dto;

public record LivroResponse(
        Long id,
        String nome,
        String autor,
        String editora,
        String isbn) {

}

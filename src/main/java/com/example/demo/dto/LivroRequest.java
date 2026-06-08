package com.example.demo.dto;

public record LivroRequest(
    String nome,
    String autor,
    String editora,
    String isbn
) {

}

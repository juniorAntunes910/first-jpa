package com.example.demo.dto;

public record AlunoResponse(
        Long id,
        String nome,
        String matricula,
        String email,
        Boolean status) {

}

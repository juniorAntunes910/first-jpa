package com.example.demo.dto;

public record TurmaResponse(
        Long id,
        int ano,
        String sigla,
        Boolean tecnico, 
        Boolean status
    ) {

}

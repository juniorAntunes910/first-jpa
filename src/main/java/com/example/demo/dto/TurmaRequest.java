package com.example.demo.dto;

public record TurmaRequest(
    int ano,
    String sigla, 
    Boolean tecnico,
    Boolean status
) {

}

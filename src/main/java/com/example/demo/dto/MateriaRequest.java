package com.example.demo.dto;

public record MateriaRequest(
    String nome,
    int horas,
    int ano,
    boolean status
) {

}

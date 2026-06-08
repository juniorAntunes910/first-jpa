package com.example.demo.dto;

public record AlunoRequest(
    String nome,
    String matricula,
    String email,
    Boolean status

) {

}

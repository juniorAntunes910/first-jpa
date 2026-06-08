package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aluno_nome", nullable = false)
    private String nome;
    @Column(name = "aluno_matricula", nullable = false)
    private String matricula;

    @Column(name = "aluno_email", nullable = false)
    private String email;

    @Column(name = "aluno_status", nullable = false)
    private Boolean status;

    public Aluno(String nome, String matricula, String email, Boolean status) {
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
        this.status = status;
    }

}

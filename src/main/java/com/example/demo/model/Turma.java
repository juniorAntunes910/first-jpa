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
@AllArgsConstructor
@NoArgsConstructor
public class Turma {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "turma_ano", nullable = false)
    private int ano;
    
    @Column(name = "turma_sigla", nullable = false)
    private String sigla;
    
    @Column(name = "turma_tecnico", nullable = false)
    private Boolean tecnico;

    @Column(name = "turma_status", nullable = false)
    private Boolean status;

    public Turma(int ano, String sigla, Boolean tecnico, Boolean status) {
        this.ano = ano;
        this.sigla = sigla;
        this.tecnico = tecnico;
        this.status = status;
    }

    
}

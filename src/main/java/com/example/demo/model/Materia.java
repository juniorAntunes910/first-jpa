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
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "materia_nome", nullable = false)
    private String nome;
    
    @Column(name = "materia_horas", nullable = false)
    private int horas;

    @Column(name = "materia_ano", nullable = false)
    private int ano;

    @Column(name = "materia_status", nullable = false)
    private Boolean status;

    public Materia(String nome, int horas, int ano, boolean status) {
        this.nome = nome;
        this.horas = horas;
        this.ano = ano;
        this.status = status;
    }

}

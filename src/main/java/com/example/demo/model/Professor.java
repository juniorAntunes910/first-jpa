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
public class Professor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "professor_nome", nullable = false)
    private String nome;

    @Column(name = "professor_email", nullable = false)
    private String email;

    @Column(name = "professor_user", nullable = false)
    private String user;

    @Column(name = "professor_senha", nullable = false)
    private String senha;

    public Professor(String nome, String email, String user, String senha) {
        this.nome = nome;
        this.email = email;
        this.user = user;
        this.senha = senha;
    }

    


}

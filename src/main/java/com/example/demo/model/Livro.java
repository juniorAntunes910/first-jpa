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
public class Livro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "livro_nome", nullable = false)
    private String nome;

    @Column(name = "livro_autor", nullable = false)
    private String autor;

    @Column(name = "livro_editora", nullable = false)
    private String editora;

    @Column(name = "isbn", nullable = false)
    private String isbn;

    public Livro(String nome, String autor, String editora, String isbn) {
        this.nome = nome;
        this.autor = autor;
        this.editora = editora;
        this.isbn = isbn;
    }

    

}

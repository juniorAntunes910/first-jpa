package com.example.demo.Mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.LivroRequest;
import com.example.demo.dto.LivroResponse;
import com.example.demo.model.Livro;

@Component
public class LivroMapper {
    public Livro toEntity(LivroRequest livroRequest) {
        return new Livro(
                livroRequest.nome(),
                livroRequest.autor(),
                livroRequest.editora(),
                livroRequest.isbn());
    }

    public LivroResponse toResponse(Livro livro){
        return new LivroResponse(
            livro.getId(),
            livro.getNome(),
            livro.getAutor(),
            livro.getEditora(),
            livro.getIsbn()
        );
    }

}



/*
 * this.nome = nome;
 * this.autor = autor;
 * this.editora = editora;
 * this.isbn = isbn;
 */
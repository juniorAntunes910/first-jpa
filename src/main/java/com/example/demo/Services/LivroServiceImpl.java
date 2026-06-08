package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Mapper.LivroMapper;
import com.example.demo.dto.LivroRequest;
import com.example.demo.dto.LivroResponse;
import com.example.demo.model.Livro;
import com.example.demo.repository.LivroRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LivroServiceImpl implements LivroService{
    private LivroRepository livroRepository;
    private LivroMapper livroMapper;

    @Override
    public LivroResponse create(LivroRequest livroRequest) {
        if(livroRepository.existsByNome(livroRequest.nome())){
            throw new RuntimeException("Livro já cadastrado!");
        }
        Livro livro = livroMapper.toEntity(livroRequest);
        livroRepository.save(livro);
        return livroMapper.toResponse(livro);
    }

    @Override
    public LivroResponse readById(Long id) {
        Livro livro = livroRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Livro não existe"));
            return livroMapper.toResponse(livro);
    }

    @Override
    public List<LivroResponse> readAll() {
        List<Livro> livros = livroRepository.findAll();
        return  livros.stream()
                .map(livroMapper::toResponse)
                .toList();
    }

    @Override
    public LivroResponse update(Long id, LivroRequest livroRequest) {
         Livro livro = livroRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Livro não existe"));
        livro.setNome(livroRequest.nome());
        livro.setAutor(livroRequest.autor());
        livro.setEditora(livroRequest.editora());
        livro.setIsbn(livroRequest.isbn());
        livroRepository.save(livro);
        return livroMapper.toResponse(livro);
    }

    @Override
    public void delete(Long id) {
        if(!livroRepository.existsById(id)){
            throw new RuntimeException("Livro não existe");
        }
        livroRepository.deleteById(id);
    }

}

/*
  this.nome = nome;
        this.autor = autor;
        this.editora = editora;
        this.isbn = isbn; */

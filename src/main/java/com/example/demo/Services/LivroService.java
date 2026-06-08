package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.LivroRequest;
import com.example.demo.dto.LivroResponse;


@Service
public interface LivroService {

    public LivroResponse create(LivroRequest livroRequest);

    public LivroResponse readById(Long id);

    public List<LivroResponse> readAll();

    public LivroResponse update(Long id, LivroRequest livroRequest);

    public void delete(Long id);
}

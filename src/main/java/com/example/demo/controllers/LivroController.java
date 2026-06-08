package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Services.LivroService;
import com.example.demo.dto.LivroRequest;
import com.example.demo.dto.LivroResponse;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/livros")
public class LivroController {
        private LivroService livroService;

    @PostMapping()
    public LivroResponse create(@RequestBody LivroRequest entity) {        
        return livroService.create(entity);
    }

    @GetMapping()
    public List<LivroResponse> readAll() {
        return livroService.readAll();
    }

    @GetMapping("/{id}")
    public LivroResponse readById(@PathVariable Long id) {
        return livroService.readById(id);
    }
    


    @PutMapping("/{id}")
    public LivroResponse update(@PathVariable Long id, @RequestBody LivroRequest entity) {
        return livroService.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        livroService.delete(id);
    }
    

}

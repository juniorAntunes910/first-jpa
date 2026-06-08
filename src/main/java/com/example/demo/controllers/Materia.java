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

import com.example.demo.Services.MateriaService;
import com.example.demo.dto.MateriaRequest;
import com.example.demo.dto.MateriaResponse;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/materias")
public class Materia {

    private MateriaService materiaService;

    @PostMapping()
    public MateriaResponse create(@RequestBody MateriaRequest entity) {
        return materiaService.create(entity);
    }

    @GetMapping()
    public List<MateriaResponse> readAll() {
        return materiaService.readAll();
    }

    @GetMapping("/{id}")
    public MateriaResponse readById(@PathVariable Long id) {
        return materiaService.readById(id);
    }

    @PutMapping("/{id}")
    public MateriaResponse update(@PathVariable Long id, @RequestBody MateriaRequest entity) {
        return materiaService.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        materiaService.delete(id);
    }

}

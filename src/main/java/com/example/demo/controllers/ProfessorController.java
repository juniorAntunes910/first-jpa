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

import com.example.demo.Services.ProfessorService;
import com.example.demo.dto.ProfessorRequest;
import com.example.demo.dto.ProfessorResponse;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/professores")
public class ProfessorController {

    private ProfessorService professorService;

    @PostMapping()
    public ProfessorResponse create(@RequestBody ProfessorRequest entity) {
        return professorService.create(entity);
    }

    @GetMapping()
    public List<ProfessorResponse> readAll() {
        return professorService.readAll();
    }

    @GetMapping("/{id}")
    public ProfessorResponse readById(@PathVariable Long id) {
        return professorService.readById(id);
    }

    @PutMapping("/{id}")
    public ProfessorResponse update(@PathVariable Long id, @RequestBody ProfessorRequest entity) {
        return professorService.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        professorService.delete(id);
    }

}

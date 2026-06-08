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

import com.example.demo.Services.TurmaService;
import com.example.demo.dto.TurmaRequest;
import com.example.demo.dto.TurmaResponse;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/turmas")
public class TurmaController {

    private TurmaService turmaService;

    @PostMapping()
    public TurmaResponse create(@RequestBody TurmaRequest entity) {
        return turmaService.create(entity);
    }

    @GetMapping()
    public List<TurmaResponse> readAll() {
        return turmaService.readAll();
    }

    @GetMapping("/{id}")
    public TurmaResponse readById(@PathVariable Long id) {
        return turmaService.readById(id);
    }

    @PutMapping("/{id}")
    public TurmaResponse update(@PathVariable Long id, @RequestBody TurmaRequest entity) {
        return turmaService.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        turmaService.delete(id);
    }
}

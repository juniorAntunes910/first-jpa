package com.example.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Services.AlunoService;
import com.example.demo.dto.AlunoRequest;
import com.example.demo.dto.AlunoResponse;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@AllArgsConstructor
@RequestMapping("/alunos")
public class AlunoController {
    private AlunoService alunoService;

    @PostMapping()
    public AlunoResponse create(@RequestBody AlunoRequest entity) {        
        return alunoService.create(entity);
    }

    @GetMapping()
    public List<AlunoResponse> readAll() {
        return alunoService.readAll();
    }

    @GetMapping("/{id}")
    public AlunoResponse getMethodName(@PathVariable Long id) {
        return alunoService.readById(id);
    }
    


    @PutMapping("/{id}")
    public AlunoResponse update(@PathVariable Long id, @RequestBody AlunoRequest entity) {
        return alunoService.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        alunoService.delete(id);
    }
    
    

}

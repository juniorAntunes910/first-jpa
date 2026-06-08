package com.example.demo.Mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.ProfessorRequest;
import com.example.demo.dto.ProfessorResponse;
import com.example.demo.model.Professor;

@Component
public class ProfessorMapper {

    public Professor toEntity(ProfessorRequest professorRequest) {
        return new Professor(
                professorRequest.nome(),
                professorRequest.email(),
                professorRequest.user(),
                professorRequest.senha()
            );
    }

    public ProfessorResponse toResponse(Professor professor){
        return new ProfessorResponse(
            professor.getId(),
            professor.getNome(),
            professor.getEmail(),
            professor.getUser(),
            professor.getSenha()
        );
    }
}

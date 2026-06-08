package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Mapper.ProfessorMapper;
import com.example.demo.dto.ProfessorRequest;
import com.example.demo.dto.ProfessorResponse;
import com.example.demo.model.Professor;
import com.example.demo.repository.ProfessorRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProfessorServiceimpl implements ProfessorService {
    private ProfessorRepository professorRepository;
    private ProfessorMapper professorMapper;

    @Override
    public ProfessorResponse create(ProfessorRequest professorRequest) {
        if (professorRepository.existsByNome(professorRequest.nome())) {
            throw new RuntimeException("Professor já existe");
        }
        Professor professor = professorMapper.toEntity(professorRequest);
        professorRepository.save(professor);
        return professorMapper.toResponse(professor);
    }

    @Override
    public ProfessorResponse readById(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não existe"));
        return professorMapper.toResponse(professor);
    }

    @Override
    public List<ProfessorResponse> readAll() {
        List<Professor> professors = professorRepository.findAll();
        return professors.stream()
                .map(professorMapper::toResponse)
                .toList();
    }

    @Override
    public ProfessorResponse update(Long id, ProfessorRequest professorRequest) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não existe"));
        professor.setNome(professorRequest.nome());
        professor.setEmail(professorRequest.email());
        professor.setUser(professorRequest.user());
        professor.setSenha(professorRequest.senha());
        professorRepository.save(professor);
        return professorMapper.toResponse(professor);
    }
    /*
     * this.nome = nome;
     * this.email = email;
     * this.user = user;
     * this.senha = senha;
     */

    @Override
    public void delete(Long id) {
        if(!professorRepository.existsById(id)){
            throw new RuntimeException("Professor não existe");
        }
        professorRepository.deleteById(id);
    }

}

package com.example.demo.Services;

import java.util.List;

import com.example.demo.dto.ProfessorRequest;
import com.example.demo.dto.ProfessorResponse;


public interface ProfessorService {

    public ProfessorResponse create(ProfessorRequest professorRequest);

    public ProfessorResponse readById(Long id);

    public List<ProfessorResponse> readAll();

    public ProfessorResponse update(Long id, ProfessorRequest professorRequest);

    public void delete(Long id);
}

package com.example.demo.Services;

import java.util.List;

import com.example.demo.dto.AlunoRequest;
import com.example.demo.dto.AlunoResponse;

public interface AlunoService {

    public AlunoResponse create(AlunoRequest alunoRequest);
    public AlunoResponse readById(Long id);
    public List<AlunoResponse> readAll();
    public AlunoResponse update(Long id, AlunoRequest alunoRequest);
    public void delete (Long id);

}

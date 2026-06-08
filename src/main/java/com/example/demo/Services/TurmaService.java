package com.example.demo.Services;

import java.util.List;

import com.example.demo.dto.TurmaRequest;
import com.example.demo.dto.TurmaResponse;


public interface TurmaService {

    public TurmaResponse create(TurmaRequest turmaRequest);

    public TurmaResponse readById(Long id);

    public List<TurmaResponse> readAll();

    public TurmaResponse update(Long id, TurmaRequest turmaRequest);

    public void delete(Long id);

}

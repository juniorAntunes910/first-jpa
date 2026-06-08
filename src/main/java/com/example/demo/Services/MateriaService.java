package com.example.demo.Services;

import java.util.List;

import com.example.demo.dto.MateriaRequest;
import com.example.demo.dto.MateriaResponse;


public interface MateriaService {

    public MateriaResponse create(MateriaRequest materiaRequest);

    public MateriaResponse readById(Long id);

    public List<MateriaResponse> readAll();

    public MateriaResponse update(Long id, MateriaRequest materiaRequest);

    public void delete(Long id);
}

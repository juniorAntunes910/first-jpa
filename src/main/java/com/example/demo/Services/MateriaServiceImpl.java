package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Mapper.MateriaMapper;
import com.example.demo.dto.MateriaRequest;
import com.example.demo.dto.MateriaResponse;
import com.example.demo.model.Materia;
import com.example.demo.repository.MateriaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MateriaServiceImpl implements MateriaService {
    private MateriaRepository materiaRepository;
    private MateriaMapper materiaMapper;

    @Override
    public MateriaResponse create(MateriaRequest materiaRequest) {
        if (materiaRepository.existsByNome(materiaRequest.nome())) {
            throw new RuntimeException("Materia já existe");
        }
        Materia materia = materiaMapper.toEntity(materiaRequest);
        materiaRepository.save(materia);
        return materiaMapper.toResponse(materia);
    }

    @Override
    public MateriaResponse readById(Long id) {
        Materia materia = materiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matéria não existe"));
        return materiaMapper.toResponse(materia);
    }

    @Override
    public List<MateriaResponse> readAll() {
        List<Materia> materiras = materiaRepository.findAll();
        return materiras.stream()
                .map(materiaMapper::toResponse)
                .toList();
    }

    @Override
    public MateriaResponse update(Long id, MateriaRequest materiaRequest) {
        Materia materia = materiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matéria não existe"));
        materia.setNome(materiaRequest.nome());
        materia.setHoras(materiaRequest.horas());
        materia.setAno(materiaRequest.ano());
        materia.setStatus(materiaRequest.status());
        materiaRepository.save(materia);
        return materiaMapper.toResponse(materia);
    }

    /*
      this.nome = nome;
        this.horas = horas;
        this.ano = ano;
        this.status = status; */

    @Override
    public void delete(Long id) {
        if(!materiaRepository.existsById(id)){
            throw new RuntimeException("Materia não existe");
        }
        materiaRepository.deleteById(id);
    }

}

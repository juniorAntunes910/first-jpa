package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Mapper.TurmaMapper;
import com.example.demo.dto.TurmaRequest;
import com.example.demo.dto.TurmaResponse;
import com.example.demo.model.Turma;
import com.example.demo.repository.TurmaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TurmaServiceImpl implements TurmaService {
    private TurmaRepository turmaRepository;
    private TurmaMapper turmaMapper;

    @Override
    public TurmaResponse create(TurmaRequest turmaRequest) {
        if(turmaRepository.existsBySigla(turmaRequest.sigla())){
            throw new RuntimeException("Turma já existe");
        }
        Turma turma = turmaMapper.toEntity(turmaRequest);
        turmaRepository.save(turma);
        return turmaMapper.toResponse(turma);
    }

    @Override
    public TurmaResponse readById(Long id) {
        Turma turma = turmaRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Turma não existe!"));
        return turmaMapper.toResponse(turma);
                } 

    @Override
    public List<TurmaResponse> readAll() {
        List<Turma> turmas = turmaRepository.findAll();
        return turmas.stream()
            .map(turmaMapper::toResponse)
            .toList();
    }

    @Override
    public TurmaResponse update(Long id, TurmaRequest turmaRequest) {
        Turma turma = turmaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Turma não existe"));
            turma.setAno(turmaRequest.ano());
            turma.setSigla(turmaRequest.sigla());
            turma.setTecnico(turmaRequest.tecnico());
            turma.setStatus(turmaRequest.status());
            turmaRepository.save(turma);
            return turmaMapper.toResponse(turma);
        }
        /*
         this.ano = ano;
        this.sigla = sigla;
        this.tecnico = tecnico;
        this.status = status;
        */


    @Override
    public void delete(Long id) {
        if(!turmaRepository.existsById(id)){
            throw new RuntimeException("Turma não existe");
        }
        turmaRepository.deleteById(id);
    }

}

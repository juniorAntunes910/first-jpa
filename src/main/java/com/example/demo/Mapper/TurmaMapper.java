package com.example.demo.Mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.TurmaRequest;
import com.example.demo.dto.TurmaResponse;
import com.example.demo.model.Turma;

@Component
public class TurmaMapper {

    public Turma toEntity(TurmaRequest turmaRequest){
        return new Turma(
            turmaRequest.ano(),
            turmaRequest.sigla(),
            turmaRequest.tecnico(),
            turmaRequest.status()
        );
    }

    public TurmaResponse toResponse(Turma turma){
        return new TurmaResponse(
            turma.getId(),
            turma.getAno(),
            turma.getSigla(),
            turma.getTecnico(),
            turma.getStatus()
        );
    }
}

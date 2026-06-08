package com.example.demo.Mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.AlunoRequest;
import com.example.demo.dto.AlunoResponse;
import com.example.demo.model.Aluno;

@Component
public class AlunoMapper {
    public Aluno toEntity(AlunoRequest alunoRequest){
        return new Aluno(
            alunoRequest.nome(),
            alunoRequest.matricula(),
            alunoRequest.email(),
            alunoRequest.status()
        );
    }

    public AlunoResponse toResponse(Aluno aluno){
        return new AlunoResponse(
            aluno.getId(),
            aluno.getNome(),
            aluno.getMatricula(),
            aluno.getEmail(),
            aluno.getStatus()
        );
    }

}

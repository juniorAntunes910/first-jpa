package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Mapper.AlunoMapper;
import com.example.demo.dto.AlunoRequest;
import com.example.demo.dto.AlunoResponse;
import com.example.demo.model.Aluno;
import com.example.demo.repository.AlunoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AlunoServiceImpl implements AlunoService {
    private AlunoRepository alunoRepository;
    private AlunoMapper alunoMapper;

    @Override
    public AlunoResponse create(AlunoRequest alunoRequest) {
        if (alunoRepository.existsByNome(alunoRequest.nome())) {
            throw new RuntimeException("Aluno já existe");
        }
        Aluno aluno = alunoMapper.toEntity(alunoRequest);
        alunoRepository.save(aluno);
        return alunoMapper.toResponse(aluno);

    }

    @Override
    public AlunoResponse readById(Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não existe"));
        return alunoMapper.toResponse(aluno);
    }

    @Override
    public List<AlunoResponse> readAll() {
        List<Aluno> alunos = alunoRepository.findAll();

        return alunos.stream()
                .map(alunoMapper::toResponse)
                .toList();
    }

    @Override
    public AlunoResponse update(Long id, AlunoRequest alunoRequest) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não existe"));
        aluno.setMatricula(alunoRequest.matricula());
        aluno.setNome(alunoRequest.nome());
        alunoRepository.save(aluno);
        return alunoMapper.toResponse(aluno);
    }

    @Override
    public void delete(Long id) {
        if(!alunoRepository.existsById(id)){
            throw new RuntimeException("Aluno não existe");
        }
        alunoRepository.deleteById(id);
    }
}

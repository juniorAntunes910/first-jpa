package com.example.demo.Mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.MateriaRequest;
import com.example.demo.dto.MateriaResponse;
import com.example.demo.model.Materia;

@Component
public class MateriaMapper {
    
    public Materia toEntity(MateriaRequest materiaRequest){
        return new Materia(
            materiaRequest.nome(),
            materiaRequest.horas(),
            materiaRequest.ano(),
            materiaRequest.status()
        );
    }
    
    public MateriaResponse toResponse(Materia materia){
        return new MateriaResponse(
            materia.getId(),
            materia.getNome(),
            materia.getHoras(),
            materia.getAno(),
            materia.getStatus()
        );
    }
}

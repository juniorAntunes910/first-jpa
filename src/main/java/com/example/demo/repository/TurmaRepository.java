package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Turma;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
    boolean existsBySigla(String sigla);
}

package com.nathan.atividade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nathan.atividade.domain.Propriedade;

public interface PropriedadeRepository extends JpaRepository<Propriedade, String> {

    List<Propriedade> findByNomeContainingIgnoreCase(String nome);
}

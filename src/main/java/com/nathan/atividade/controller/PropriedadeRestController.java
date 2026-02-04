package com.nathan.atividade.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nathan.atividade.domain.Propriedade;
import com.nathan.atividade.repository.PropriedadeRepository;

@RestController
@RequestMapping("/api/propriedades")
public class PropriedadeRestController {

    private final PropriedadeRepository repository;

    public PropriedadeRestController(PropriedadeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Propriedade> listar() {
        return repository.findAll();
    }

    @GetMapping("/buscar")
    public List<Propriedade> buscar(@RequestParam("q") String q) {
        return repository.findByNomeContainingIgnoreCase(q);
    }
}

package com.example.demo.service;

import com.example.demo.model.EstudanteModel;
import com.example.demo.repository.EstudanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudanteService {

    private final EstudanteRepository repository;

    public EstudanteService(EstudanteRepository repository) {
        this.repository = repository;
    }

    public EstudanteModel create(EstudanteModel estudante){
        return repository.save(estudante);
    }

    public List<EstudanteModel> getAll(){
        return repository.findAll();
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }
    public EstudanteModel findById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Id Não Encontrado"));
    }
}

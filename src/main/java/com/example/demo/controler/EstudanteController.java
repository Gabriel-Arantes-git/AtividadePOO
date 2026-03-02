package com.example.demo.controler;

import com.example.demo.model.EstudanteModel;
import com.example.demo.service.EstudanteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "estudantes")
public class EstudanteController {
    private final EstudanteService service;

    public EstudanteController(EstudanteService service) {
        this.service = service;
    }

    @GetMapping
    public List<EstudanteModel> getAll(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id){
        service.deleteById(id);

        return "Deletado com Sucesso";
    }

    @PostMapping
    public EstudanteModel create(@RequestBody EstudanteModel estudante){
        return service.create(estudante);
    }

    @GetMapping("/{id}")
    public EstudanteModel findById(@PathVariable Long id){
        return service.findById(id);
    }

}

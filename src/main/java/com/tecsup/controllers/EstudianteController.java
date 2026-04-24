package com.tecsup.controllers;

import com.tecsup.models.Estudiante;
import com.tecsup.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteRepository repo;

    @PostMapping // Registrar estudiante con cursos
    public Estudiante registrar(@RequestBody Estudiante estudiante) {
        return repo.save(estudiante);
    }

    @GetMapping // Listar estudiantes con sus cursos
    public List<Estudiante> listar() {
        return repo.findAll();
    }
}
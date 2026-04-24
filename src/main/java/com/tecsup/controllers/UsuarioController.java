package com.tecsup.controllers;

import com.tecsup.models.Usuario;
import com.tecsup.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repo;

    @PostMapping // Registrar usuario con perfil
    public Usuario registrar(@RequestBody Usuario usuario) {
        return repo.save(usuario);
    }

    @GetMapping // Listar todos
    public List<Usuario> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}") // Obtener por ID
    public Usuario obtener(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}") // Eliminar (esto borrará también el perfil por el Cascade)
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
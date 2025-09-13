
package com.autores.autores.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autores.autores.model.Autor;
import com.autores.autores.repository.AutorRepository;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorRepository repository;

    // Criar
    @PostMapping
    public Autor criar(@RequestBody Autor autor) {
        return repository.save(autor);
    }

    // Listar todos
    @GetMapping
    public List<Autor> listar() {
        return repository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Optional<Autor> buscar(@PathVariable Long id) {
        return repository.findById(id);
    }

    // Atualizar
    @PutMapping("/{id}")
    public Autor atualizar(@PathVariable Long id, @RequestBody Autor autor) {
        autor.setId(id);
        return repository.save(autor);
    }

    // Excluir
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repository.deleteById(id);
    }
}


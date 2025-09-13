package com.autores.autores.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.autores.autores.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}

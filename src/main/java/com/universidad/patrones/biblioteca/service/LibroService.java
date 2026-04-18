package com.universidad.patrones.biblioteca.service;

import com.universidad.patrones.biblioteca.model.Libro;
import com.universidad.patrones.biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class LibroService {
    @Autowired
    private LibroRepository repository;

    public List<Libro> listarTodos() { return repository.findAll(); }
    public Libro guardar(Libro libro) { return repository.save(libro); }
}
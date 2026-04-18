package com.universidad.patrones.biblioteca.controller;

import com.universidad.patrones.biblioteca.model.Libro;
import com.universidad.patrones.biblioteca.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/libros") // <--- ¡Esta línea es CRÍTICA!
public class LibroController {
    
    @Autowired
    private LibroService service;

    @GetMapping
    public List<Libro> getAll() {
        return service.listarTodos();
    }
}
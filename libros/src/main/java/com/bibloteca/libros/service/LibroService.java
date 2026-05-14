package com.bibloteca.libros.service;

import com.bibloteca.libros.model.libro;
import com.bibloteca.libros.repository.libroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final libroRepository libroRepository;

    public LibroService(libroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public libro guardarLibro(libro libro) {
        return libroRepository.save(libro);
    }

    public Optional<libro> obtenerPorId(String id) {
        return libroRepository.findById(id);
    }

    public List<libro> listarTodos() {
        return libroRepository.findAll();
    }

    public libro actualizarLibro(String id, libro libroActualizado) {
        return libroRepository.findById(id).map(libro -> {
            libro.setTitulo(libroActualizado.getTitulo());
            libro.setAutor(libroActualizado.getAutor());
            libro.setIsbn(libroActualizado.getIsbn());
            libro.setPublicacion(libroActualizado.getPublicacion());
            libro.setPrecio(libroActualizado.getPrecio());

            return libroRepository.save(libro);
        }).orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    public void eliminarLibro(String id) {
        libroRepository.deleteById(id);
    }
}

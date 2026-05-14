package com.bibloteca.libros.controller;

import com.bibloteca.libros.model.libro;
import com.bibloteca.libros.service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @PostMapping("/Libros")
    @ResponseBody
    public ResponseEntity<libro> crearLibro(@RequestBody libro libro) {
        return ResponseEntity.ok(libroService.guardarLibro(libro));
    }

    // Obtener libro por ID
    @GetMapping("/Libros/{id}")
    @ResponseBody
    public ResponseEntity<libro> obtenerLibro(@PathVariable String id) {
        return libroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Listar todos
    @GetMapping("/Listado")
    @ResponseBody
    public ResponseEntity<List<libro>> listarLibros() {
        return ResponseEntity.ok(libroService.listarTodos());
    }

    // Actualizar libro
    @PutMapping("/modifica/{id}")
    @ResponseBody
    public ResponseEntity<libro> actualizarLibro(@PathVariable String id,
            @RequestBody libro libro) {
        return ResponseEntity.ok(libroService.actualizarLibro(id, libro));
    }

    @DeleteMapping("/elimina/{id}")
    @ResponseBody
    public ResponseEntity<String> eliminarLibro(@PathVariable String id) {
        libroService.eliminarLibro(id);
        return ResponseEntity.ok("Libro eliminado correctamente");
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new libro());
        model.addAttribute("libros", libroService.listarTodos());
        return "formulario";
    }

    @PostMapping("/guardarFormulario")
    public String guardarDesdeFormulario(@ModelAttribute libro libro) {
        libroService.guardarLibro(libro);
        return "redirect:/formulario";
    }
}

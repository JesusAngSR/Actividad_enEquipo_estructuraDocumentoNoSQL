package com.bibloteca.libros.repository;

import com.bibloteca.libros.model.libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface libroRepository extends MongoRepository<libro, String> {

    Optional<libro> findByIsbn(String isbn);
}

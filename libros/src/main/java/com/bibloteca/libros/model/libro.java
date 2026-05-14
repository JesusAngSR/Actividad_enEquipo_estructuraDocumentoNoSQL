package com.bibloteca.libros.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "libros")
public class libro {

    @Id
    private String id;

    private String titulo;

    private String autor;

    @Indexed(unique = true)
    private String isbn;

    private Integer publicacion;

    private Double precio;
}

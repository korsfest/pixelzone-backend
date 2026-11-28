package com.pixelzone.msjuegos.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "juegos")
public class Juego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;
    private Double precio;
    private String imagenUrl;
    private String categoria;
    private Integer stock;
}
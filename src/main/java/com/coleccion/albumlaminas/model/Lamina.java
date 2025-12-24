package com.coleccion.albumlaminas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "laminas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lamina {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "El número de lámina es obligatorio")
    @Min(value = 1, message = "El número debe ser mayor a 0")
    @Column(nullable = false)
    private Integer numero;
    
    private String nombre; // Nombre o descripción de la lámina
    
    @Column(name = "foto_url")
    private String fotoUrl; // URL o ruta de la foto (opcional)
    
    @Column(nullable = false)
    private Boolean tengo = false; // Indica si el coleccionista tiene esta lámina
    
    @Column(name = "cantidad_repetidas")
    private Integer cantidadRepetidas = 0; // Cantidad de láminas repetidas
    
    private String categoria; // Categoría o tipo específico (ej: "Delantero", "Mediocampista")
    
    // Relación con el álbum: muchas láminas pertenecen a un álbum
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id", nullable = false)
    @JsonIgnore // Evita recursión infinita al serializar
    private Album album;
    
    // Constructor auxiliar
    public Lamina(Integer numero, String nombre, Album album) {
        this.numero = numero;
        this.nombre = nombre;
        this.album = album;
        this.tengo = false;
        this.cantidadRepetidas = 0;
    }
}

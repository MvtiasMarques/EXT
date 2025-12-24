package com.coleccion.albumlaminas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "albumes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Album {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre del álbum es obligatorio")
    @Column(nullable = false)
    private String nombre;
    
    @Column(name = "imagen_portada")
    private String imagenPortada;
    
    @Column(name = "fecha_lanzamiento")
    private LocalDate fechaLanzamiento;
    
    @Column(name = "tipo_laminas")
    private String tipoLaminas; // Ej: "Futbolistas", "Pokemon", "Animales", etc.
    
    @Column(name = "cantidad_total")
    private Integer cantidadTotal; // Total de láminas que debería tener el álbum completo
    
    private String descripcion;
    
    // Relación con las láminas: un álbum tiene muchas láminas
    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lamina> laminas = new ArrayList<>();
    
    // Métodos auxiliares para mantener la consistencia bidireccional
    public void agregarLamina(Lamina lamina) {
        laminas.add(lamina);
        lamina.setAlbum(this);
    }
    
    public void removerLamina(Lamina lamina) {
        laminas.remove(lamina);
        lamina.setAlbum(null);
    }
}

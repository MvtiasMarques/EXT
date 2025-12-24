package com.coleccion.albumlaminas.controller;

import com.coleccion.albumlaminas.model.Album;
import com.coleccion.albumlaminas.service.AlbumService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de álbumes.
 * Proporciona endpoints para realizar operaciones CRUD sobre los álbumes de láminas.
 * 
 * @author Desarrollo de Software Web II
 * @version 1.0
 */
@RestController
@RequestMapping("/api/albumes")
@CrossOrigin(origins = "*")
public class AlbumController {
    
    @Autowired
    private AlbumService albumService;
    
    // Crear un nuevo álbum
    @PostMapping
    public ResponseEntity<?> crearAlbum(@Valid @RequestBody Album album) {
        try {
            Album nuevoAlbum = albumService.crearAlbum(album);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoAlbum);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    // Obtener todos los álbumes
    @GetMapping
    public ResponseEntity<List<Album>> obtenerTodos() {
        List<Album> albumes = albumService.obtenerTodosLosAlbumes();
        return ResponseEntity.ok(albumes);
    }
    
    // Obtener un álbum por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return albumService.obtenerAlbumPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(null));
    }
    
    // Actualizar un álbum
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarAlbum(@PathVariable Long id, @Valid @RequestBody Album album) {
        try {
            Album albumActualizado = albumService.actualizarAlbum(id, album);
            return ResponseEntity.ok(albumActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    // Eliminar un álbum
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarAlbum(@PathVariable Long id) {
        try {
            albumService.eliminarAlbum(id);
            return ResponseEntity.ok(Map.of("mensaje", "Álbum eliminado correctamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    // Buscar álbumes por tipo
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Album>> buscarPorTipo(@PathVariable String tipo) {
        List<Album> albumes = albumService.buscarPorTipo(tipo);
        return ResponseEntity.ok(albumes);
    }
}

package com.coleccion.albumlaminas.controller;

import com.coleccion.albumlaminas.model.Lamina;
import com.coleccion.albumlaminas.service.LaminaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de láminas.
 * Proporciona endpoints para operaciones CRUD y funcionalidades especiales
 * como gestión de faltantes, repetidas y estadísticas.
 * 
 * @author Desarrollo de Software Web II
 * @version 1.0
 */
@RestController
@RequestMapping("/api/laminas")
@CrossOrigin(origins = "*")
public class LaminaController {
    
    @Autowired
    private LaminaService laminaService;
    
    // Crear una lámina para un álbum
    @PostMapping("/album/{albumId}")
    public ResponseEntity<?> crearLamina(@PathVariable Long albumId, @Valid @RequestBody Lamina lamina) {
        try {
            Lamina nuevaLamina = laminaService.crearLamina(albumId, lamina);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaLamina);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    // Agregar múltiples láminas a la vez (carga masiva)
    @PostMapping("/album/{albumId}/lote")
    public ResponseEntity<?> agregarLaminasEnLote(@PathVariable Long albumId, @RequestBody List<Lamina> laminas) {
        try {
            List<Lamina> laminasCreadas = laminaService.agregarLaminasEnLote(albumId, laminas);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "mensaje", "Láminas agregadas correctamente",
                "cantidad", laminasCreadas.size(),
                "laminas", laminasCreadas
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    // Obtener todas las láminas de un álbum
    @GetMapping("/album/{albumId}")
    public ResponseEntity<List<Lamina>> obtenerLaminasPorAlbum(@PathVariable Long albumId) {
        List<Lamina> laminas = laminaService.obtenerLaminasPorAlbum(albumId);
        return ResponseEntity.ok(laminas);
    }
    
    // Obtener una lámina específica
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return laminaService.obtenerLaminaPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }
    
    // Actualizar una lámina
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarLamina(@PathVariable Long id, @Valid @RequestBody Lamina lamina) {
        try {
            Lamina laminaActualizada = laminaService.actualizarLamina(id, lamina);
            return ResponseEntity.ok(laminaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    // Marcar lámina como obtenida
    @PatchMapping("/{id}/marcar-obtenida")
    public ResponseEntity<?> marcarComoObtenida(@PathVariable Long id) {
        try {
            Lamina lamina = laminaService.marcarComoObtenida(id);
            return ResponseEntity.ok(Map.of(
                "mensaje", "Lámina marcada como obtenida",
                "lamina", lamina
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    // Agregar una repetida
    @PatchMapping("/{id}/agregar-repetida")
    public ResponseEntity<?> agregarRepetida(@PathVariable Long id) {
        try {
            Lamina lamina = laminaService.agregarRepetida(id);
            return ResponseEntity.ok(Map.of(
                "mensaje", "Repetida agregada",
                "lamina", lamina
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    // Eliminar una lámina
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarLamina(@PathVariable Long id) {
        try {
            laminaService.eliminarLamina(id);
            return ResponseEntity.ok(Map.of("mensaje", "Lámina eliminada correctamente"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    // Obtener láminas faltantes de un álbum
    @GetMapping("/album/{albumId}/faltantes")
    public ResponseEntity<List<Lamina>> obtenerLaminasFaltantes(@PathVariable Long albumId) {
        List<Lamina> faltantes = laminaService.obtenerLaminasFaltantes(albumId);
        return ResponseEntity.ok(faltantes);
    }
    
    // Obtener láminas repetidas con sus cantidades
    @GetMapping("/album/{albumId}/repetidas")
    public ResponseEntity<List<Map<String, Object>>> obtenerLaminasRepetidas(@PathVariable Long albumId) {
        List<Map<String, Object>> repetidas = laminaService.obtenerLaminasRepetidas(albumId);
        return ResponseEntity.ok(repetidas);
    }
    
    // Obtener estadísticas del álbum
    @GetMapping("/album/{albumId}/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas(@PathVariable Long albumId) {
        Map<String, Object> estadisticas = laminaService.obtenerEstadisticas(albumId);
        return ResponseEntity.ok(estadisticas);
    }
}

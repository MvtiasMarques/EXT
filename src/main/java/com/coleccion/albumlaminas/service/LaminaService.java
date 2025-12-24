package com.coleccion.albumlaminas.service;

import com.coleccion.albumlaminas.model.Album;
import com.coleccion.albumlaminas.model.Lamina;
import com.coleccion.albumlaminas.repository.AlbumRepository;
import com.coleccion.albumlaminas.repository.LaminaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Servicio que contiene la lógica de negocio para la gestión de láminas.
 * Proporciona funcionalidades para administrar láminas individuales,
 * cargas masivas, y consultas especiales como faltantes y repetidas.
 * 
 * @author Desarrollo de Software Web II
 * @version 1.0
 */
@Service
@Transactional
public class LaminaService {
    
    @Autowired
    private LaminaRepository laminaRepository;
    
    @Autowired
    private AlbumRepository albumRepository;
    
    // Crear una lámina para un álbum específico
    public Lamina crearLamina(Long albumId, Lamina lamina) {
        Album album = albumRepository.findById(albumId)
            .orElseThrow(() -> new RuntimeException("Álbum no encontrado"));
        
        // Verificar si ya existe una lámina con ese número en el álbum
        Optional<Lamina> laminaExistente = laminaRepository.findByNumeroAndAlbumId(lamina.getNumero(), albumId);
        if (laminaExistente.isPresent()) {
            throw new RuntimeException("Ya existe una lámina con el número " + lamina.getNumero() + " en este álbum");
        }
        
        lamina.setAlbum(album);
        return laminaRepository.save(lamina);
    }
    
    // Agregar múltiples láminas a la vez (carga masiva)
    public List<Lamina> agregarLaminasEnLote(Long albumId, List<Lamina> laminas) {
        Album album = albumRepository.findById(albumId)
            .orElseThrow(() -> new RuntimeException("Álbum no encontrado"));
        
        // Asignar el álbum a cada lámina
        laminas.forEach(lamina -> {
            lamina.setAlbum(album);
            if (lamina.getTengo() == null) lamina.setTengo(false);
            if (lamina.getCantidadRepetidas() == null) lamina.setCantidadRepetidas(0);
        });
        
        return laminaRepository.saveAll(laminas);
    }
    
    // Obtener todas las láminas de un álbum
    public List<Lamina> obtenerLaminasPorAlbum(Long albumId) {
        return laminaRepository.findByAlbumId(albumId);
    }
    
    // Obtener una lámina por ID
    public Optional<Lamina> obtenerLaminaPorId(Long id) {
        return laminaRepository.findById(id);
    }
    
    // Actualizar información de una lámina
    public Lamina actualizarLamina(Long id, Lamina laminaActualizada) {
        return laminaRepository.findById(id)
            .map(lamina -> {
                lamina.setNumero(laminaActualizada.getNumero());
                lamina.setNombre(laminaActualizada.getNombre());
                lamina.setFotoUrl(laminaActualizada.getFotoUrl());
                lamina.setTengo(laminaActualizada.getTengo());
                lamina.setCantidadRepetidas(laminaActualizada.getCantidadRepetidas());
                lamina.setCategoria(laminaActualizada.getCategoria());
                return laminaRepository.save(lamina);
            })
            .orElseThrow(() -> new RuntimeException("Lámina no encontrada con id: " + id));
    }
    
    // Marcar lámina como obtenida
    public Lamina marcarComoObtenida(Long id) {
        return laminaRepository.findById(id)
            .map(lamina -> {
                lamina.setTengo(true);
                return laminaRepository.save(lamina);
            })
            .orElseThrow(() -> new RuntimeException("Lámina no encontrada"));
    }
    
    // Agregar una repetida
    public Lamina agregarRepetida(Long id) {
        return laminaRepository.findById(id)
            .map(lamina -> {
                lamina.setCantidadRepetidas(lamina.getCantidadRepetidas() + 1);
                return laminaRepository.save(lamina);
            })
            .orElseThrow(() -> new RuntimeException("Lámina no encontrada"));
    }
    
    // Eliminar una lámina
    public void eliminarLamina(Long id) {
        if (!laminaRepository.existsById(id)) {
            throw new RuntimeException("Lámina no encontrada con id: " + id);
        }
        laminaRepository.deleteById(id);
    }
    
    // Obtener láminas faltantes
    public List<Lamina> obtenerLaminasFaltantes(Long albumId) {
        return laminaRepository.findLaminasFaltantes(albumId);
    }
    
    // Obtener láminas repetidas con sus cantidades
    public List<Map<String, Object>> obtenerLaminasRepetidas(Long albumId) {
        List<Lamina> repetidas = laminaRepository.findLaminasRepetidas(albumId);
        
        // Crear una lista con información detallada
        return repetidas.stream()
            .map(lamina -> Map.of(
                "id", lamina.getId(),
                "numero", lamina.getNumero(),
                "nombre", lamina.getNombre() != null ? lamina.getNombre() : "",
                "cantidadRepetidas", lamina.getCantidadRepetidas()
            ))
            .collect(Collectors.toList());
    }
    
    // Obtener estadísticas del álbum
    public Map<String, Object> obtenerEstadisticas(Long albumId) {
        Long obtenidas = laminaRepository.contarLaminasObtenidas(albumId);
        Long faltantes = laminaRepository.contarLaminasFaltantes(albumId);
        Long total = obtenidas + faltantes;
        
        double porcentajeCompletado = total > 0 ? (obtenidas * 100.0 / total) : 0;
        
        return Map.of(
            "totalLaminas", total,
            "laminasObtenidas", obtenidas,
            "laminasFaltantes", faltantes,
            "porcentajeCompletado", String.format("%.2f", porcentajeCompletado) + "%"
        );
    }
}

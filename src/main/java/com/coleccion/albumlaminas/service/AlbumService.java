package com.coleccion.albumlaminas.service;

import com.coleccion.albumlaminas.model.Album;
import com.coleccion.albumlaminas.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la lógica de negocio para la gestión de álbumes.
 * Implementa las reglas de negocio y validaciones necesarias antes de
 * interactuar con la capa de persistencia.
 * 
 * @author Desarrollo de Software Web II
 * @version 1.0
 */
@Service
@Transactional
public class AlbumService {
    
    @Autowired
    private AlbumRepository albumRepository;
    
    // Crear un nuevo álbum
    public Album crearAlbum(Album album) {
        // Verificar que no exista otro álbum con el mismo nombre
        if (albumRepository.existsByNombre(album.getNombre())) {
            throw new RuntimeException("Ya existe un álbum con ese nombre");
        }
        return albumRepository.save(album);
    }
    
    // Obtener todos los álbumes
    public List<Album> obtenerTodosLosAlbumes() {
        return albumRepository.findAll();
    }
    
    // Obtener un álbum por ID
    public Optional<Album> obtenerAlbumPorId(Long id) {
        return albumRepository.findById(id);
    }
    
    // Actualizar un álbum existente
    public Album actualizarAlbum(Long id, Album albumActualizado) {
        return albumRepository.findById(id)
            .map(album -> {
                album.setNombre(albumActualizado.getNombre());
                album.setImagenPortada(albumActualizado.getImagenPortada());
                album.setFechaLanzamiento(albumActualizado.getFechaLanzamiento());
                album.setTipoLaminas(albumActualizado.getTipoLaminas());
                album.setCantidadTotal(albumActualizado.getCantidadTotal());
                album.setDescripcion(albumActualizado.getDescripcion());
                return albumRepository.save(album);
            })
            .orElseThrow(() -> new RuntimeException("Álbum no encontrado con id: " + id));
    }
    
    // Eliminar un álbum
    public void eliminarAlbum(Long id) {
        if (!albumRepository.existsById(id)) {
            throw new RuntimeException("Álbum no encontrado con id: " + id);
        }
        albumRepository.deleteById(id);
    }
    
    // Buscar álbumes por tipo
    public List<Album> buscarPorTipo(String tipo) {
        return albumRepository.findByTipoLaminas(tipo);
    }
    
    // Verificar si existe un álbum
    public boolean existeAlbum(Long id) {
        return albumRepository.existsById(id);
    }
}

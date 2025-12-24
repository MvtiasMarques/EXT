package com.coleccion.albumlaminas.repository;

import com.coleccion.albumlaminas.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {
    
    // Buscar álbum por nombre
    Optional<Album> findByNombre(String nombre);
    
    // Buscar álbumes por tipo de láminas
    List<Album> findByTipoLaminas(String tipoLaminas);
    
    // Buscar álbumes lanzados después de una fecha
    List<Album> findByFechaLanzamientoAfter(LocalDate fecha);
    
    // Verificar si existe un álbum con ese nombre
    boolean existsByNombre(String nombre);
}

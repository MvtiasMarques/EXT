package com.coleccion.albumlaminas.repository;

import com.coleccion.albumlaminas.model.Lamina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LaminaRepository extends JpaRepository<Lamina, Long> {
    
    // Obtener todas las láminas de un álbum específico
    List<Lamina> findByAlbumId(Long albumId);
    
    // Obtener láminas faltantes (que no tengo)
    @Query("SELECT l FROM Lamina l WHERE l.album.id = :albumId AND l.tengo = false")
    List<Lamina> findLaminasFaltantes(@Param("albumId") Long albumId);
    
    // Obtener láminas repetidas (que tengo más de una)
    @Query("SELECT l FROM Lamina l WHERE l.album.id = :albumId AND l.cantidadRepetidas > 0")
    List<Lamina> findLaminasRepetidas(@Param("albumId") Long albumId);
    
    // Buscar lámina por número y álbum
    Optional<Lamina> findByNumeroAndAlbumId(Integer numero, Long albumId);
    
    // Contar cuántas láminas tengo en un álbum
    @Query("SELECT COUNT(l) FROM Lamina l WHERE l.album.id = :albumId AND l.tengo = true")
    Long contarLaminasObtenidas(@Param("albumId") Long albumId);
    
    // Contar láminas faltantes
    @Query("SELECT COUNT(l) FROM Lamina l WHERE l.album.id = :albumId AND l.tengo = false")
    Long contarLaminasFaltantes(@Param("albumId") Long albumId);
}

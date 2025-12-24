package com.coleccion.albumlaminas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AlbumLaminasApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlbumLaminasApplication.class, args);
        System.out.println("===========================================");
        System.out.println("Sistema de Gestión de Álbumes iniciado");
        System.out.println("Servidor ejecutándose en: http://localhost:8080");
        System.out.println("===========================================");
    }
}

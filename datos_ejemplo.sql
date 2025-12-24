-- ============================================
-- Script de Datos de Ejemplo
-- Sistema de Gestión de Álbumes de Láminas
-- ============================================

-- Nota: Este script es opcional y sirve para realizar pruebas rápidas
-- La aplicación Spring Boot crea las tablas automáticamente

USE album_laminas_db;

-- Limpiar datos existentes (opcional)
-- DELETE FROM laminas;
-- DELETE FROM albumes;

-- ============================================
-- ÁLBUMES DE EJEMPLO
-- ============================================

-- Álbum 1: Mundial Qatar 2022
INSERT INTO albumes (nombre, imagen_portada, fecha_lanzamiento, tipo_laminas, cantidad_total, descripcion) 
VALUES (
    'Mundial Qatar 2022',
    'qatar2022.jpg',
    '2022-08-20',
    'Futbolistas',
    670,
    'Álbum oficial de la Copa Mundial de la FIFA Qatar 2022. Incluye todos los equipos participantes y jugadores destacados.'
);

-- Álbum 2: Pokemon Primera Generación
INSERT INTO albumes (nombre, imagen_portada, fecha_lanzamiento, tipo_laminas, cantidad_total, descripcion) 
VALUES (
    'Pokemon Primera Generación',
    'pokemon_gen1.jpg',
    '1999-01-15',
    'Pokemon',
    151,
    'Colección completa de los 151 Pokemon originales de la región de Kanto.'
);

-- Álbum 3: Animales del Mundo
INSERT INTO albumes (nombre, imagen_portada, fecha_lanzamiento, tipo_laminas, cantidad_total, descripcion) 
VALUES (
    'Animales del Mundo',
    'animales.jpg',
    '2023-03-10',
    'Naturaleza',
    200,
    'Descubre la fauna de todos los continentes con esta increíble colección.'
);

-- ============================================
-- LÁMINAS DE EJEMPLO - Mundial Qatar 2022
-- ============================================

-- Obtener el ID del álbum de Qatar (asumiendo que es el primero)
SET @album_qatar = (SELECT id FROM albumes WHERE nombre = 'Mundial Qatar 2022' LIMIT 1);

-- Láminas de Argentina
INSERT INTO laminas (numero, nombre, foto_url, tengo, cantidad_repetidas, categoria, album_id) VALUES
(1, 'Escudo Argentina', 'arg_escudo.jpg', true, 0, 'Escudo', @album_qatar),
(2, 'Emiliano Martínez', 'martinez.jpg', true, 1, 'Portero', @album_qatar),
(3, 'Nahuel Molina', 'molina.jpg', false, 0, 'Defensa', @album_qatar),
(4, 'Cristian Romero', 'romero.jpg', true, 0, 'Defensa', @album_qatar),
(5, 'Nicolás Otamendi', 'otamendi.jpg', true, 2, 'Defensa', @album_qatar),
(6, 'Marcos Acuña', 'acuna.jpg', false, 0, 'Defensa', @album_qatar),
(7, 'Rodrigo De Paul', 'depaul.jpg', true, 0, 'Mediocampista', @album_qatar),
(8, 'Leandro Paredes', 'paredes.jpg', true, 1, 'Mediocampista', @album_qatar),
(9, 'Enzo Fernández', 'enzo.jpg', true, 3, 'Mediocampista', @album_qatar),
(10, 'Lionel Messi', 'messi.jpg', true, 5, 'Delantero', @album_qatar),
(11, 'Ángel Di María', 'dimaria.jpg', true, 2, 'Delantero', @album_qatar),
(12, 'Lautaro Martínez', 'lautaro.jpg', false, 0, 'Delantero', @album_qatar),
(13, 'Julián Álvarez', 'julian.jpg', true, 1, 'Delantero', @album_qatar);

-- Láminas de Brasil
INSERT INTO laminas (numero, nombre, foto_url, tengo, cantidad_repetidas, categoria, album_id) VALUES
(50, 'Escudo Brasil', 'bra_escudo.jpg', true, 0, 'Escudo', @album_qatar),
(51, 'Alisson', 'alisson.jpg', false, 0, 'Portero', @album_qatar),
(52, 'Thiago Silva', 'thiago.jpg', true, 0, 'Defensa', @album_qatar),
(53, 'Marquinhos', 'marquinhos.jpg', false, 0, 'Defensa', @album_qatar),
(54, 'Casemiro', 'casemiro.jpg', true, 1, 'Mediocampista', @album_qatar),
(55, 'Neymar Jr', 'neymar.jpg', true, 4, 'Delantero', @album_qatar),
(56, 'Vinícius Jr', 'vinicius.jpg', true, 2, 'Delantero', @album_qatar);

-- ============================================
-- LÁMINAS DE EJEMPLO - Pokemon
-- ============================================

SET @album_pokemon = (SELECT id FROM albumes WHERE nombre = 'Pokemon Primera Generación' LIMIT 1);

INSERT INTO laminas (numero, nombre, foto_url, tengo, cantidad_repetidas, categoria, album_id) VALUES
(1, 'Bulbasaur', 'bulbasaur.png', true, 2, 'Planta/Veneno', @album_pokemon),
(2, 'Ivysaur', 'ivysaur.png', true, 0, 'Planta/Veneno', @album_pokemon),
(3, 'Venusaur', 'venusaur.png', false, 0, 'Planta/Veneno', @album_pokemon),
(4, 'Charmander', 'charmander.png', true, 3, 'Fuego', @album_pokemon),
(5, 'Charmeleon', 'charmeleon.png', true, 1, 'Fuego', @album_pokemon),
(6, 'Charizard', 'charizard.png', false, 0, 'Fuego/Volador', @album_pokemon),
(7, 'Squirtle', 'squirtle.png', true, 2, 'Agua', @album_pokemon),
(8, 'Wartortle', 'wartortle.png', true, 0, 'Agua', @album_pokemon),
(9, 'Blastoise', 'blastoise.png', false, 0, 'Agua', @album_pokemon),
(25, 'Pikachu', 'pikachu.png', true, 10, 'Eléctrico', @album_pokemon),
(26, 'Raichu', 'raichu.png', true, 1, 'Eléctrico', @album_pokemon),
(150, 'Mewtwo', 'mewtwo.png', false, 0, 'Psíquico', @album_pokemon),
(151, 'Mew', 'mew.png', false, 0, 'Psíquico', @album_pokemon);

-- ============================================
-- LÁMINAS DE EJEMPLO - Animales del Mundo
-- ============================================

SET @album_animales = (SELECT id FROM albumes WHERE nombre = 'Animales del Mundo' LIMIT 1);

INSERT INTO laminas (numero, nombre, foto_url, tengo, cantidad_repetidas, categoria, album_id) VALUES
(1, 'León Africano', 'leon.jpg', true, 1, 'África - Mamíferos', @album_animales),
(2, 'Elefante Africano', 'elefante.jpg', true, 0, 'África - Mamíferos', @album_animales),
(3, 'Jirafa', 'jirafa.jpg', false, 0, 'África - Mamíferos', @album_animales),
(10, 'Oso Panda', 'panda.jpg', true, 2, 'Asia - Mamíferos', @album_animales),
(11, 'Tigre de Bengala', 'tigre.jpg', false, 0, 'Asia - Mamíferos', @album_animales),
(20, 'Águila Calva', 'aguila.jpg', true, 0, 'América del Norte - Aves', @album_animales),
(30, 'Delfín', 'delfin.jpg', true, 1, 'Océanos - Mamíferos Marinos', @album_animales),
(31, 'Ballena Azul', 'ballena.jpg', false, 0, 'Océanos - Mamíferos Marinos', @album_animales);

-- ============================================
-- Consultas útiles para verificar los datos
-- ============================================

-- Ver todos los álbumes
SELECT * FROM albumes;

-- Ver cuántas láminas tiene cada álbum
SELECT a.nombre, COUNT(l.id) as total_laminas
FROM albumes a
LEFT JOIN laminas l ON a.id = l.album_id
GROUP BY a.id, a.nombre;

-- Ver estadísticas de un álbum específico
SELECT 
    a.nombre as album,
    COUNT(l.id) as total_laminas,
    SUM(CASE WHEN l.tengo = true THEN 1 ELSE 0 END) as obtenidas,
    SUM(CASE WHEN l.tengo = false THEN 1 ELSE 0 END) as faltantes,
    SUM(l.cantidad_repetidas) as total_repetidas
FROM albumes a
LEFT JOIN laminas l ON a.id = l.album_id
WHERE a.nombre = 'Mundial Qatar 2022'
GROUP BY a.id, a.nombre;

-- Ver láminas repetidas
SELECT a.nombre as album, l.numero, l.nombre, l.cantidad_repetidas
FROM laminas l
JOIN albumes a ON l.album_id = a.id
WHERE l.cantidad_repetidas > 0
ORDER BY a.nombre, l.numero;

-- Ver láminas faltantes
SELECT a.nombre as album, l.numero, l.nombre
FROM laminas l
JOIN albumes a ON l.album_id = a.id
WHERE l.tengo = false
ORDER BY a.nombre, l.numero;

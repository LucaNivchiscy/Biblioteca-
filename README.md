# Biblioteca (UNPAZ)

Proyecto academico para la materia Programacion Orientada a Objetos (UNPAZ). El objetivo es practicar conceptos basicos de POO con una pequena aplicacion de gestion de libros.

## Funcionalidades

- Cargar libros desde un archivo de texto.
- Listar todos los libros.
- Buscar libros por codigo.
- Prestar y devolver libros.
- Listar libros prestados y contar cuantos hay.
- Mostrar el libro mas antiguo.

## Conceptos utilizados

- Clases y objetos: `Libro`, `LecturaArchivos`, `GestionLibroImpl`.
- Encapsulamiento: atributos privados con getters y setters.
- Interfaces: `GestionLibroService` define el contrato de servicios.
- Implementacion de interfaces: `GestionLibroImpl` aplica la logica.
- Colecciones: uso de `List<Libro>` para almacenar datos en memoria.
- Lectura de archivos: `LecturaArchivos` parsea un archivo CSV simple.
- Separacion de responsabilidades: modelo, repositorio, servicio y main.

## Estructura del proyecto

- `src/`: codigo fuente.
- `bin/`: compilados.
- `libros.txt`: datos de prueba.

## Como ejecutar

Ejecutar la clase `Main` y seguir el menu por consola.

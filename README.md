# Sistema de Biblioteca

Implementación basada en los requisitos de `PROYECTO FINAL DE ESTRUCTURA DE DATOS.pdf` y en los TDA de `texto.pdf`.

## Estructuras del manual utilizadas

- `NodoGP<T>`: nodo genérico con dato y enlace al siguiente nodo.
- `ListaG<T>`: lista genérica simplemente enlazada, dinámica, ordenada y serializable. Almacena libros, estudiantes, prestatarios y préstamos.
- `VectorNbits`: vector que almacena valores usando una cantidad fija de bits. En `Libro` compacta páginas, año y tomo en tres posiciones de 20 bits.
- `Bitwise`: TDA del manual que enciende, apaga y consulta bits. Representa simultáneamente los estados de un libro (`DISPONIBLE`, `PRESTADO`, `DAÑADO`, `RESERVADO`), de un estudiante (`ACTIVO`, `SANCIONADO`) y la activación de un prestatario.

`VectorNbits` no se usa para nombres, títulos o direcciones porque son textos de longitud variable. Codificarlos como números dificultaría las búsquedas, necesitaría una tabla de caracteres y no aportaría una reducción útil para este sistema.

## Persistencia

Todo el estado se serializa en `biblioteca.dat`. Al cargar un archivo creado por la versión anterior, sus `ArrayList` se migran automáticamente a `ListaG` y los atributos numéricos antiguos de los libros se trasladan a `VectorNbits`.

## Compilar y ejecutar

```bash
mvn -q package
java -cp target/classes Vista.BibliotecaApp
```

## Ejecutar las pruebas de estructuras

```bash
mvn -q test-compile
java -ea -cp target/classes:target/test-classes com.mycompany.biblioteca.PruebaEstructuras
```

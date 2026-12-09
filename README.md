# Sistema de Biblioteca

Implementación basada en los requisitos de `PROYECTO FINAL DE ESTRUCTURA DE DATOS.pdf` y en los TDA de `texto.pdf`.

## Estructuras del manual utilizadas

- `NodoGP<T>`: nodo genérico con dato y enlace al siguiente nodo.
- `ListaG<T>`: lista genérica simplemente enlazada, dinámica, ordenada y serializable. Almacena libros, estudiantes, prestatarios y préstamos.
- `VectorNbits`: vector que almacena valores usando una cantidad fija de bits. En `Libro` compacta páginas, año y tomo en tres posiciones de 20 bits.
- `Bitwise`: TDA del manual que enciende, apaga y consulta bits. Representa simultáneamente los estados de un libro (`DISPONIBLE`, `PRESTADO`, `DAÑADO`, `RESERVADO`), de un estudiante (`ACTIVO`, `SANCIONADO`) y la activación de un prestatario.

`VectorNbits` no se usa para nombres, títulos o direcciones porque son textos de longitud variable. Codificarlos como números dificultaría las búsquedas, necesitaría una tabla de caracteres y no aportaría una reducción útil para este sistema.

## Persistencia

Todo el estado se serializa en `biblioteca.dat`, incluidas las cuatro colecciones `ListaG`, los atributos almacenados con `Bitwise` y `VectorNbits` y el contador de préstamos.

## Compilar y ejecutar

```bash
mvn -q package
java -cp target/classes com.mycompany.examen.BibliotecaApp
```

## Abrir los datos de ejemplo

```bash
java -cp target/classes com.mycompany.examen.BibliotecaApp biblioteca-ejemplo.dat
```

El archivo de ejemplo contiene libros, estudiantes, prestatarios y préstamos ficticios. Incluye un préstamo vigente, uno vencido y uno devuelto para recorrer los reportes. Puedes editar una copia del archivo para practicar.

## Ejecutar las pruebas de estructuras

```bash
mvn -q test-compile
java -ea -cp target/classes:target/test-classes com.mycompany.biblioteca.PruebaEstructuras
```

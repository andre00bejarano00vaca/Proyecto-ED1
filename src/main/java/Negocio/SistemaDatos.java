package Negocio;

import java.io.Serializable;

public class SistemaDatos implements Serializable {

    private static final long serialVersionUID = 1L;

    private final ListaG<Libro> libros = new ListaG<>();
    private final ListaG<Estudiante> estudiantes = new ListaG<>();
    private final ListaG<Prestatario> prestatarios = new ListaG<>();
    private final ListaG<Prestamo> prestamos = new ListaG<>();
    private long siguientePrestamo = 1;

    public ListaG<Libro> getLibros() {
        return libros;
    }

    public ListaG<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public ListaG<Prestatario> getPrestatarios() {
        return prestatarios;
    }

    public ListaG<Prestamo> getPrestamos() {
        return prestamos;
    }

    public long nuevoCodigoPrestamo() {
        return siguientePrestamo++;
    }
}

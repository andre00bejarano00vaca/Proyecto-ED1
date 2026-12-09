package Negocio;

import java.io.Serializable;
import java.util.List;

public class SistemaDatos implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Libro> libros = new ListaG<>();
    private List<Estudiante> estudiantes = new ListaG<>();
    private List<Prestatario> prestatarios = new ListaG<>();
    private List<Prestamo> prestamos = new ListaG<>();
    private long siguientePrestamo = 1;

    public List<Libro> getLibros() { return libros; }
    public List<Estudiante> getEstudiantes() { return estudiantes; }
    public List<Prestatario> getPrestatarios() { return prestatarios; }
    public List<Prestamo> getPrestamos() { return prestamos; }
    public long nuevoCodigoPrestamo() { return siguientePrestamo++; }

    /** Migra las ArrayList serializadas por versiones anteriores al TDA ListaG. */
    public void normalizarEstructuras() {
        libros = convertir(libros);
        estudiantes = convertir(estudiantes);
        prestatarios = convertir(prestatarios);
        prestamos = convertir(prestamos);
    }

    private static <T extends Comparable<? super T>> List<T> convertir(List<T> origen) {
        if (origen instanceof ListaG<?>) return origen;
        ListaG<T> resultado = new ListaG<>();
        if (origen != null) resultado.addAll(origen);
        return resultado;
    }
}

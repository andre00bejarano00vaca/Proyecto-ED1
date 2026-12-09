package Negocio;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Prestamo implements Serializable, Comparable<Prestamo> {

    private static final long serialVersionUID = 1L;

    private final long codigo;
    private final String codigoLibro;
    private final String registroEstudiante;
    private final String codigoPrestatario;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaDevolucionPrevista;
    private LocalDate fechaDevolucionReal;
    private final LocalTime horaPrestamo;
    private String observacion;

    public Prestamo(long codigo, String codigoLibro, String registroEstudiante, String codigoPrestatario,
            LocalDate fechaPrestamo, LocalDate fechaDevolucionPrevista,
            LocalTime horaPrestamo, String observacion) {
        this.codigo = codigo;
        this.codigoLibro = codigoLibro;
        this.registroEstudiante = registroEstudiante;
        this.codigoPrestatario = codigoPrestatario;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
        this.horaPrestamo = horaPrestamo;
        this.observacion = observacion == null ? "" : observacion.trim();
    }

    public boolean estaDevuelto() {
        return fechaDevolucionReal != null;
    }

    public void devolver(LocalDate fecha, String nota) {
        if (estaDevuelto()) {
            throw new IllegalStateException("El préstamo ya fue devuelto");
        }
        fechaDevolucionReal = fecha;
        if (nota != null && !nota.isBlank()) {
            observacion = observacion.isBlank() ? nota.trim() : observacion + " | Devolución: " + nota.trim();
        }
    }

    public long getCodigo() {
        return codigo;
    }

    public String getCodigoLibro() {
        return codigoLibro;
    }

    public String getRegistroEstudiante() {
        return registroEstudiante;
    }

    public String getCodigoPrestatario() {
        return codigoPrestatario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucionPrevista() {
        return fechaDevolucionPrevista;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public LocalTime getHoraPrestamo() {
        return horaPrestamo;
    }

    public String getObservacion() {
        return observacion;
    }

    @Override
    public int compareTo(Prestamo otro) {
        return Long.compare(codigo, otro.codigo);
    }

    @Override
    public String toString() {
        String devolucion = estaDevuelto() ? "DEVUELTO " + fechaDevolucionReal : "PENDIENTE (vence " + fechaDevolucionPrevista + ")";
        return "#%d | libro %s | estudiante %s | prestatario %s | %s %s | %s | %s"
                .formatted(codigo, codigoLibro, registroEstudiante, codigoPrestatario,
                        fechaPrestamo, horaPrestamo.withNano(0), devolucion,
                        observacion.isBlank() ? "sin observación" : observacion);
    }
}

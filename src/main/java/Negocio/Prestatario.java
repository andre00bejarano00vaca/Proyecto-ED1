package Negocio;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Locale;

public class Prestatario implements Serializable, Comparable<Prestatario> {
    private static final long serialVersionUID = 1L;
    public static final int ACTIVO = 1;

    private final String codigo;
    private String nombre;
    private String ci;
    private LocalDate fechaNacimiento;
    private String sexoAlternativo;
    private Bitwise sexoBits;
    private String telefono;
    private final Bitwise estadoBits = new Bitwise(ACTIVO);

    public Prestatario(String codigo, String nombre, String ci, LocalDate fechaNacimiento,
                       String sexo, String telefono) {
        this.codigo = requerido(codigo, "código");
        actualizar(nombre, ci, fechaNacimiento, sexo, telefono);
    }

    private static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("El campo " + campo + " es obligatorio");
        return valor.trim();
    }

    public final void actualizar(String nombre, String ci, LocalDate fechaNacimiento, String sexo, String telefono) {
        this.nombre = requerido(nombre, "nombre");
        this.ci = requerido(ci, "CI");
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Fecha de nacimiento inválida");
        this.fechaNacimiento = fechaNacimiento;
        establecerSexo(requerido(sexo, "sexo"));
        this.telefono = requerido(telefono, "teléfono");
    }

    private void establecerSexo(String valor) {
        sexoBits = switch (valor.toLowerCase(Locale.ROOT)) {
            case "m", "masculino" -> new Bitwise(Estudiante.MASCULINO);
            case "f", "femenino" -> new Bitwise(Estudiante.FEMENINO);
            default -> null;
        };
        sexoAlternativo = sexoBits == null ? valor : null;
    }

    public boolean estaActivo() { return estadoBits.tieneAlguno(ACTIVO); }
    public void setActivo(boolean activo) {
        if (activo) estadoBits.activarMascara(ACTIVO);
        else estadoBits.desactivarMascara(ACTIVO);
    }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCi() { return ci; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getSexo() {
        if (sexoBits == null) return sexoAlternativo;
        return sexoBits.getBit(1) == Estudiante.FEMENINO ? "Femenino" : "Masculino";
    }
    public String getTelefono() { return telefono; }
    public Bitwise getEstadoBits() { return estadoBits; }

    @Override
    public int compareTo(Prestatario otro) { return codigo.compareToIgnoreCase(otro.codigo); }

    @Override
    public String toString() {
        return "%s | %s | CI %s | nac. %s | %s | tel. %s | %s"
                .formatted(codigo, nombre, ci, fechaNacimiento, getSexo(), telefono, estaActivo() ? "ACTIVO" : "INACTIVO");
    }
}

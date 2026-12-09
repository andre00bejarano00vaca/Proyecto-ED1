package Negocio;

import java.io.Serializable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.time.LocalDate;

public class Estudiante implements Serializable, Comparable<Estudiante> {
    private static final long serialVersionUID = 1L;
    public static final int ACTIVO = 1;
    public static final int SANCIONADO = 1 << 1;
    public static final int MASCULINO = 0;
    public static final int FEMENINO = 1;

    private final String registro;
    private String ci;
    private String nombre;
    private LocalDate fechaNacimiento;
    private String carrera;
    private String facultad;
    /** Conservado para migrar archivos anteriores, que guardaban el sexo como texto. */
    private String sexo;
    private Bitwise sexoBits;
    private String telefono;
    private String direccion;
    /** Conservado únicamente para migrar archivos creados antes del TDA Bitwise. */
    private int estado = ACTIVO;
    private Bitwise estadoBits = new Bitwise(ACTIVO);

    public Estudiante(String registro, String ci, String nombre, LocalDate fechaNacimiento,
                      String carrera, String facultad, String sexo, String telefono, String direccion) {
        this.registro = requerido(registro, "registro");
        actualizar(ci, nombre, fechaNacimiento, carrera, facultad, sexo, telefono, direccion);
    }

    private static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("El campo " + campo + " es obligatorio");
        return valor.trim();
    }

    public final void actualizar(String ci, String nombre, LocalDate fechaNacimiento, String carrera,
                                 String facultad, String sexo, String telefono, String direccion) {
        this.ci = requerido(ci, "CI");
        this.nombre = requerido(nombre, "nombre");
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Fecha de nacimiento inválida");
        this.fechaNacimiento = fechaNacimiento;
        this.carrera = requerido(carrera, "carrera");
        this.facultad = requerido(facultad, "facultad");
        establecerSexo(sexo);
        this.telefono = requerido(telefono, "teléfono");
        this.direccion = requerido(direccion, "dirección");
    }

    private void establecerSexo(String valor) {
        String normalizado = requerido(valor, "sexo");
        boolean femenino;
        if (normalizado.equalsIgnoreCase("F") || normalizado.equalsIgnoreCase("Femenino")) femenino = true;
        else if (normalizado.equalsIgnoreCase("M") || normalizado.equalsIgnoreCase("Masculino")) femenino = false;
        else throw new IllegalArgumentException("El sexo debe ser Masculino o Femenino");
        sexoBits = new Bitwise(femenino ? FEMENINO : MASCULINO);
        sexo = femenino ? "Femenino" : "Masculino";
    }

    public boolean tieneEstado(int bandera) { return estadoBits.tieneAlguno(bandera); }
    public void activarEstado(int bandera) { estadoBits.activarMascara(bandera); }
    public void desactivarEstado(int bandera) { estadoBits.desactivarMascara(bandera); }
    public String descripcionEstado() {
        String estadoTexto = tieneEstado(ACTIVO) ? "ACTIVO" : "INACTIVO";
        return tieneEstado(SANCIONADO) ? estadoTexto + " | SANCIONADO" : estadoTexto;
    }

    public String getRegistro() { return registro; }
    public String getCi() { return ci; }
    public String getNombre() { return nombre; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getCarrera() { return carrera; }
    public String getFacultad() { return facultad; }
    public String getSexo() { return getSexoBit() == FEMENINO ? "Femenino" : "Masculino"; }
    public int getSexoBit() { return sexoBits.getBit(1); }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public int getEstado() { return estadoBits.getValor(); }
    public Bitwise getEstadoBits() { return estadoBits; }

    @Override
    public int compareTo(Estudiante otro) { return registro.compareToIgnoreCase(otro.registro); }

    private void readObject(ObjectInputStream entrada) throws IOException, ClassNotFoundException {
        entrada.defaultReadObject();
        if (estadoBits == null) estadoBits = new Bitwise(estado);
        if (sexoBits == null) establecerSexo(sexo);
    }

    @Override
    public String toString() {
        return "%s | CI %s | %s | nac. %s | %s - %s | %s | tel. %s | %s | %s"
                .formatted(registro, ci, nombre, fechaNacimiento, carrera, facultad, sexo, telefono, direccion, descripcionEstado());
    }
}

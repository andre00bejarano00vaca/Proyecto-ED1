package Negocio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Libro implements Serializable, Comparable<Libro> {
    private static final long serialVersionUID = 1L;

    public static final int DISPONIBLE = 1;
    public static final int PRESTADO = 1 << 1;
    public static final int DANADO = 1 << 2;
    public static final int RESERVADO = 1 << 3;

    private String codigo;
    private String titulo;
    private String autor;
    private String edicion;
    private int paginas;
    private int anio;
    private int tomo;
    private VectorNbits atributosNumericos;
    private String editorial;
    /** Conservado únicamente para migrar archivos creados antes del TDA Bitwise. */
    private int estado;
    private Bitwise estadoBits;

    public Libro(String codigo, String titulo, String autor, String edicion, int paginas,
                 int anio, int tomo, String editorial) {
        this.codigo = textoObligatorio(codigo, "código");
        this.titulo = textoObligatorio(titulo, "título");
        this.autor = textoObligatorio(autor, "autor");
        this.edicion = textoObligatorio(edicion, "edición");
        if (paginas <= 0) throw new IllegalArgumentException("Las páginas deben ser mayores a cero");
        if (anio <= 0) throw new IllegalArgumentException("El año debe ser mayor a cero");
        if (tomo <= 0) throw new IllegalArgumentException("El tomo debe ser mayor a cero");
        this.atributosNumericos = new VectorNbits(3, 20);
        this.atributosNumericos.insertar(paginas, 1);
        this.atributosNumericos.insertar(anio, 2);
        this.atributosNumericos.insertar(tomo, 3);
        this.editorial = textoObligatorio(editorial, "editorial");
        this.estadoBits = new Bitwise(DISPONIBLE);
    }

    private static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("El " + campo + " es obligatorio");
        return valor.trim();
    }

    public boolean tieneEstado(int bandera) { return estadoBits.tieneAlguno(bandera); }
    public void activarEstado(int bandera) { estadoBits.activarMascara(bandera); }
    public void desactivarEstado(int bandera) { estadoBits.desactivarMascara(bandera); }

    public String descripcionEstado() {
        StringBuilder resultado = new StringBuilder();
        agregarEstado(resultado, DISPONIBLE, "DISPONIBLE");
        agregarEstado(resultado, PRESTADO, "PRESTADO");
        agregarEstado(resultado, DANADO, "DAÑADO");
        agregarEstado(resultado, RESERVADO, "RESERVADO");
        return resultado.length() == 0 ? "SIN ESTADO" : resultado.toString();
    }

    private void agregarEstado(StringBuilder texto, int bandera, String nombre) {
        if (tieneEstado(bandera)) {
            if (texto.length() > 0) texto.append(" | ");
            texto.append(nombre);
        }
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getEdicion() { return edicion; }
    public int getPaginas() { return atributosNumericos.sacar(1); }
    public int getAnio() { return atributosNumericos.sacar(2); }
    public int getTomo() { return atributosNumericos.sacar(3); }
    public String getEditorial() { return editorial; }
    public int getEstado() { return estadoBits.getValor(); }
    public Bitwise getEstadoBits() { return estadoBits; }
    public void setTitulo(String titulo) { this.titulo = textoObligatorio(titulo, "título"); }
    public void setAutor(String autor) { this.autor = textoObligatorio(autor, "autor"); }
    public void setEdicion(String edicion) { this.edicion = textoObligatorio(edicion, "edición"); }
    public void setPaginas(int paginas) { if (paginas <= 0) throw new IllegalArgumentException("Páginas inválidas"); atributosNumericos.insertar(paginas, 1); }
    public void setAnio(int anio) { if (anio <= 0) throw new IllegalArgumentException("Año inválido"); atributosNumericos.insertar(anio, 2); }
    public void setTomo(int tomo) { if (tomo <= 0) throw new IllegalArgumentException("Tomo inválido"); atributosNumericos.insertar(tomo, 3); }
    public void setEditorial(String editorial) { this.editorial = textoObligatorio(editorial, "editorial"); }

    @Override
    public String toString() {
        return "%s | %s | %s | ed. %s | %d pág. | año %d | tomo %d | %s | %s"
                .formatted(codigo, titulo, autor, edicion, getPaginas(), getAnio(), getTomo(), editorial, descripcionEstado());
    }

    @Override
    public int compareTo(Libro otro) { return codigo.compareToIgnoreCase(otro.codigo); }

    /** Convierte automáticamente libros guardados por la versión anterior. */
    private void readObject(ObjectInputStream entrada) throws IOException, ClassNotFoundException {
        entrada.defaultReadObject();
        if (atributosNumericos == null) {
            atributosNumericos = new VectorNbits(3, 20);
            atributosNumericos.insertar(paginas, 1);
            atributosNumericos.insertar(anio, 2);
            atributosNumericos.insertar(tomo, 3);
        }
        if (estadoBits == null) estadoBits = new Bitwise(estado);
    }
}

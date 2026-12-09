package Vista;

import Negocio.BibliotecaService;
import Negocio.Libro;
import java.util.List;
import javax.swing.JOptionPane;

public class LibrosFrame extends VentanaTabla {
    private final BibliotecaService servicio;
    public LibrosFrame(BibliotecaService servicio) {
        super("Catálogo de libros", "Código", "Título", "Autor", "Edición", "Páginas", "Año", "Tomo", "Editorial", "Estado");
        this.servicio = servicio;
        actualizar();
    }
    @Override protected List<Object[]> filas() {
        return servicio.buscarLibros(consultaBusqueda()).stream().map(l -> new Object[]{l.getCodigo(), l.getTitulo(), l.getAutor(), l.getEdicion(), l.getPaginas(), l.getAnio(), l.getTomo(), l.getEditorial(), l.descripcionEstado()}).toList();
    }
    @Override protected void registrar() {
        String[] v = Formularios.pedir(this, "Registrar libro", "Código", "Título", "Autor", "Edición", "Páginas", "Año", "Tomo", "Editorial");
        if (v == null) return;
        servicio.agregar(new Libro(v[0], v[1], v[2], v[3], Integer.parseInt(v[4]), Integer.parseInt(v[5]), Integer.parseInt(v[6]), v[7]));
        guardar(servicio);
    }
    @Override protected void editar() {
        Libro libro = servicio.libro(valorSeleccionado(0).toString());
        boolean prestado = libro.tieneEstado(Libro.PRESTADO);
        String estado = estadoEditable(libro);
        String[] opcionesEstado = prestado
                ? new String[]{"Prestado (automático)"}
                : new String[]{"Disponible", "Dañado", "Reservado", "Dañado y reservado"};
        String[] v = Formularios.pedirConSeleccion(this, "Editar libro",
                new String[]{"Título", "Autor", "Edición", "Páginas", "Año", "Tomo", "Editorial", "Estado"},
                new String[]{libro.getTitulo(), libro.getAutor(), libro.getEdicion(),
                        String.valueOf(libro.getPaginas()), String.valueOf(libro.getAnio()),
                        String.valueOf(libro.getTomo()), libro.getEditorial(), estado},
                7, opcionesEstado);
        if (v == null) return;
        servicio.actualizarLibro(libro.getCodigo(), v[0], v[1], v[2],
                Integer.parseInt(v[3]), Integer.parseInt(v[4]), Integer.parseInt(v[5]), v[6]);
        if (!prestado)
            servicio.configurarEstadoLibro(libro.getCodigo(), v[7].contains("Dañado"), v[7].contains("Reservado") || v[7].contains("reservado"));
        guardar(servicio);
    }
    private String estadoEditable(Libro libro) {
        if (libro.tieneEstado(Libro.PRESTADO)) return "Prestado (automático)";
        boolean danado = libro.tieneEstado(Libro.DANADO);
        boolean reservado = libro.tieneEstado(Libro.RESERVADO);
        if (danado && reservado) return "Dañado y reservado";
        if (danado) return "Dañado";
        if (reservado) return "Reservado";
        return "Disponible";
    }
    @Override protected void eliminar() {
        String codigo = valorSeleccionado(0).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar el libro " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { servicio.eliminarLibro(codigo); guardar(servicio); }
    }
}

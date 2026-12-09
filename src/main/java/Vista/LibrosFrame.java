package Vista;

import Negocio.BibliotecaService;
import Negocio.Libro;
import java.util.List;
import javax.swing.JOptionPane;

public class LibrosFrame extends javax.swing.JFrame {

    private final BibliotecaService servicio;
    private final VentanaTabla controlTabla;
    private String consultaBusqueda = "";

    public LibrosFrame(BibliotecaService servicio) {
        this.servicio = servicio;
        initComponents();
        controlTabla = new VentanaTabla(this, tabla, this::filas);

        recargar.addActionListener(e -> controlTabla.actualizar());
        registrar.addActionListener(e -> controlTabla.ejecutar(this::registrar));
        eliminar.addActionListener(e -> controlTabla.ejecutar(this::eliminar));
        editar.addActionListener(e -> controlTabla.ejecutar(this::editar));
        consulta.addActionListener(e -> buscar());
        buscar.addActionListener(e -> buscar());
        limpiar.addActionListener(e -> {
            consulta.setText("");
            buscar();
        });
        setSize(900, 560);
        setMinimumSize(new java.awt.Dimension(720, 420));
        setLocationRelativeTo(null);
        controlTabla.actualizar();
    }

    private void buscar() {
        consultaBusqueda = consulta.getText().trim();
        controlTabla.actualizar();
    }

    private List<Object[]> filas() {
        return servicio.buscarLibros(consultaBusqueda).stream().map(l -> new Object[]{l.getCodigo(), l.getTitulo(), l.getAutor(), l.getEdicion(), l.getPaginas(), l.getAnio(), l.getTomo(), l.getEditorial(), l.descripcionEstado()}).toList();
    }

    private void registrar() {
        String[] v = Formularios.pedir(this, "Registrar libro", "Código", "Título", "Autor", "Edición", "Páginas", "Año", "Tomo", "Editorial");
        if (v == null) {
            return;
        }
        servicio.agregar(new Libro(v[0], v[1], v[2], v[3], Integer.parseInt(v[4]), Integer.parseInt(v[5]), Integer.parseInt(v[6]), v[7]));
        controlTabla.guardar(servicio);
    }

    private void editar() {
        Libro libro = servicio.libro(controlTabla.valorSeleccionado(0).toString());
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
        if (v == null) {
            return;
        }
        servicio.actualizarLibro(libro.getCodigo(), v[0], v[1], v[2],
                Integer.parseInt(v[3]), Integer.parseInt(v[4]), Integer.parseInt(v[5]), v[6]);
        if (!prestado) {
            servicio.configurarEstadoLibro(libro.getCodigo(), v[7].contains("Dañado"), v[7].contains("Reservado") || v[7].contains("reservado"));
        }
        controlTabla.guardar(servicio);
    }

    private String estadoEditable(Libro libro) {
        if (libro.tieneEstado(Libro.PRESTADO)) {
            return "Prestado (automático)";
        }
        boolean danado = libro.tieneEstado(Libro.DANADO);
        boolean reservado = libro.tieneEstado(Libro.RESERVADO);
        if (danado && reservado) {
            return "Dañado y reservado";
        }
        if (danado) {
            return "Dañado";
        }
        if (reservado) {
            return "Reservado";
        }
        return "Disponible";
    }

    private void eliminar() {
        String codigo = controlTabla.valorSeleccionado(0).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar el libro " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            servicio.eliminarLibro(codigo);
            controlTabla.guardar(servicio);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        botones = new javax.swing.JPanel();
        recargar = new javax.swing.JButton();
        registrar = new javax.swing.JButton();
        editar = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        etiquetaBuscar = new javax.swing.JLabel();
        consulta = new javax.swing.JTextField();
        buscar = new javax.swing.JButton();
        limpiar = new javax.swing.JButton();
        desplazamientoTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Catálogo de libros");
        getContentPane().setLayout(new java.awt.BorderLayout(8, 8));
        botones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8));
        recargar.setText("Recargar");
        registrar.setText("Registrar");
        editar.setText("Editar seleccionado");
        eliminar.setText("Eliminar seleccionado");
        etiquetaBuscar.setText("Buscar:");
        consulta.setColumns(14);
        buscar.setText("Buscar");
        limpiar.setText("Limpiar");
        tabla.setRowHeight(26);
        tabla.setAutoCreateRowSorter(true);
        tabla.setModel(new javax.swing.table.DefaultTableModel(
                new String[]{"Código", "Título", "Autor", "Edición", "Páginas", "Año", "Tomo", "Editorial", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        });

        getContentPane().add(botones, java.awt.BorderLayout.NORTH);
        botones.add(recargar);
        botones.add(registrar);
        botones.add(editar);
        botones.add(eliminar);
        botones.add(etiquetaBuscar);
        botones.add(consulta);
        botones.add(buscar);
        botones.add(limpiar);
        getContentPane().add(desplazamientoTabla, java.awt.BorderLayout.CENTER);
        desplazamientoTabla.setViewportView(tabla);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel botones;
    private javax.swing.JButton recargar;
    private javax.swing.JButton registrar;
    private javax.swing.JButton editar;
    private javax.swing.JButton eliminar;
    private javax.swing.JLabel etiquetaBuscar;
    private javax.swing.JTextField consulta;
    private javax.swing.JButton buscar;
    private javax.swing.JButton limpiar;
    private javax.swing.JScrollPane desplazamientoTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}

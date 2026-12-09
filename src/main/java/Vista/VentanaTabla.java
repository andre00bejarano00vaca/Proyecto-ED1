package Vista;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

abstract class VentanaTabla extends JFrame {
    protected final JTable tabla;
    private final DefaultTableModel modelo;
    private String consultaBusqueda = "";

    VentanaTabla(String titulo, String... columnas) {
        this(true, true, titulo, columnas);
    }

    VentanaTabla(boolean permitirEdicion, String titulo, String... columnas) {
        this(permitirEdicion, true, titulo, columnas);
    }

    VentanaTabla(boolean permitirEdicion, boolean permitirBusqueda, String titulo, String... columnas) {
        super(titulo);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setMinimumSize(new Dimension(720, 420));
        setLocationRelativeTo(null);
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int fila, int columna) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);
        tabla.setAutoCreateRowSorter(true);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton recargar = new JButton("Recargar");
        recargar.addActionListener(e -> actualizar());
        botones.add(recargar);
        JButton nuevo = new JButton("Registrar");
        nuevo.addActionListener(e -> ejecutar(this::registrar));
        botones.add(nuevo);
        if (permitirEdicion) {
            JButton editar = new JButton("Editar seleccionado");
            editar.addActionListener(e -> ejecutar(this::editar));
            botones.add(editar);
        }
        JButton eliminar = new JButton("Eliminar seleccionado");
        eliminar.addActionListener(e -> ejecutar(this::eliminar));
        botones.add(eliminar);
        if (permitirBusqueda) {
            botones.add(new JLabel("Buscar:"));
            JTextField consulta = new JTextField(14);
            Runnable buscar = () -> {
                consultaBusqueda = consulta.getText().trim();
                actualizar();
            };
            consulta.addActionListener(e -> buscar.run());
            botones.add(consulta);
            JButton buscarBoton = new JButton("Buscar");
            buscarBoton.addActionListener(e -> buscar.run());
            botones.add(buscarBoton);
            JButton limpiar = new JButton("Limpiar");
            limpiar.addActionListener(e -> {
                consulta.setText("");
                consultaBusqueda = "";
                actualizar();
            });
            botones.add(limpiar);
        }
        setLayout(new BorderLayout(8, 8));
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    protected abstract List<Object[]> filas();
    protected void registrar() { throw new UnsupportedOperationException("Esta vista no permite registrar elementos"); }
    protected void editar() { throw new UnsupportedOperationException("Esta vista no permite editar elementos"); }
    protected void eliminar() { throw new UnsupportedOperationException("Seleccione una fila"); }
    protected void ejecutar(Runnable operacion) {
        try { operacion.run(); actualizar(); }
        catch (Exception error) { JOptionPane.showMessageDialog(this, error.getMessage(), "No se pudo completar", JOptionPane.ERROR_MESSAGE); }
    }
    protected void guardar(Negocio.BibliotecaService servicio) {
        try { servicio.guardar(); }
        catch (java.io.IOException error) { throw new IllegalStateException("No se pudo guardar: " + error.getMessage(), error); }
    }
    protected Object valorSeleccionado(int columna) {
        int fila = tabla.getSelectedRow();
        if (fila < 0) throw new IllegalArgumentException("Seleccione un elemento de la tabla");
        return tabla.getValueAt(tabla.convertRowIndexToModel(fila), columna);
    }
    protected String consultaBusqueda() { return consultaBusqueda; }
    protected void actualizar() {
        modelo.setRowCount(0);
        for (Object[] fila : filas()) modelo.addRow(fila);
    }
}

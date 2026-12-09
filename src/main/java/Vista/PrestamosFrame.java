package Vista;

import Negocio.BibliotecaService;
import Negocio.Prestamo;
import java.util.List;
import javax.swing.JOptionPane;

public class PrestamosFrame extends javax.swing.JFrame {

    private final BibliotecaService servicio;
    private final VentanaTabla controlTabla;

    public PrestamosFrame(BibliotecaService servicio) {
        this.servicio = servicio;
        initComponents();
        controlTabla = new VentanaTabla(this, tabla, this::filas);

        recargar.addActionListener(e -> controlTabla.actualizar());
        registrar.addActionListener(e -> controlTabla.ejecutar(this::registrar));
        eliminar.addActionListener(e -> controlTabla.ejecutar(this::eliminar));
        devolver.addActionListener(e -> controlTabla.ejecutar(this::devolverSeleccionado));
        setSize(900, 560);
        setMinimumSize(new java.awt.Dimension(720, 420));
        setLocationRelativeTo(null);
        controlTabla.actualizar();
    }

    private List<Object[]> filas() {
        return servicio.prestamos().stream().map(p -> new Object[]{p.getCodigo(), p.getCodigoLibro(),
            p.getRegistroEstudiante(), p.getCodigoPrestatario(), p.getFechaPrestamo(),
            p.getHoraPrestamo().withNano(0), p.getFechaDevolucionPrevista(),
            p.getFechaDevolucionReal() == null ? "" : p.getFechaDevolucionReal(),
            p.estaDevuelto() ? "DEVUELTO" : "PENDIENTE", p.getObservacion()}).toList();
    }

    private void registrar() {
        String[] v = Formularios.pedir(this, "Registrar préstamo", "Código del libro", "Registro del estudiante", "Código del prestatario", "Devolución prevista (AAAA-MM-DD)", "Observación");
        if (v == null) {
            return;
        }
        Prestamo p = servicio.prestar(v[0], v[1], v[2], Formularios.fecha(v[3]), v[4]);
        controlTabla.guardar(servicio);
        JOptionPane.showMessageDialog(this, "Préstamo registrado con número " + p.getCodigo());
    }

    private void devolverSeleccionado() {
        Object codigo = controlTabla.valorSeleccionado(0);
        String observacion = JOptionPane.showInputDialog(this, "Observación de devolución:", "Devolución", JOptionPane.PLAIN_MESSAGE);
        if (observacion == null) {
            return;
        }
        servicio.devolver(Long.parseLong(codigo.toString()), observacion);
        controlTabla.guardar(servicio);
    }

    private void eliminar() {
        throw new UnsupportedOperationException("Los préstamos se cierran mediante devolución");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        botones = new javax.swing.JPanel();
        recargar = new javax.swing.JButton();
        registrar = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        devolver = new javax.swing.JButton();
        desplazamientoTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Préstamos y devoluciones");
        getContentPane().setLayout(new java.awt.BorderLayout(8, 8));
        botones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8));
        recargar.setText("Recargar");
        registrar.setText("Registrar");
        eliminar.setText("Eliminar seleccionado");
        devolver.setText("Registrar devolución");
        tabla.setRowHeight(26);
        tabla.setAutoCreateRowSorter(true);
        tabla.setModel(new javax.swing.table.DefaultTableModel(
                new String[]{"N.º", "Libro", "Estudiante", "Prestatario", "Fecha", "Hora", "Devolución prevista", "Devolución real", "Estado", "Observación"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        });

        getContentPane().add(botones, java.awt.BorderLayout.NORTH);
        botones.add(recargar);
        botones.add(registrar);
        botones.add(eliminar);
        botones.add(devolver);
        getContentPane().add(desplazamientoTabla, java.awt.BorderLayout.CENTER);
        desplazamientoTabla.setViewportView(tabla);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel botones;
    private javax.swing.JButton recargar;
    private javax.swing.JButton registrar;
    private javax.swing.JButton eliminar;
    private javax.swing.JButton devolver;
    private javax.swing.JScrollPane desplazamientoTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}

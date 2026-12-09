package Vista;

import Negocio.BibliotecaService;
import java.util.List;
import javax.swing.*;

public class ReportesFrame extends JFrame {
    private final BibliotecaService servicio;
    public ReportesFrame(BibliotecaService servicio) {
        this.servicio = servicio;
        initComponents();
        resultado.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 13));
        generar.addActionListener(e -> generar());
        setSize(760, 520);
        setLocationRelativeTo(null);
        generar();
    }

    private void generar() {
        int seleccionado = tipo.getSelectedIndex();
        if (seleccionado == 0) resultado.setText(unir(servicio.libros()));
        else if (seleccionado == 1) resultado.setText(unir(servicio.librosPrestados()));
        else if (seleccionado == 2) resultado.setText(unir(servicio.activos()));
        else if (seleccionado == 3) resultado.setText(unir(servicio.estudiantesConPrestamos()));
        else if (seleccionado == 4) resultado.setText(unir(servicio.librosPrestadosPorPrestatario()));
        else if (seleccionado == 5) resultado.setText(unir(servicio.vencidos()));
        else {
            try { resultado.setText(unir(servicio.porPrestatario(filtro.getText().trim()))); }
            catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Reporte", JOptionPane.WARNING_MESSAGE); }
        }
    }
    private String unir(List<?> elementos) { return elementos.isEmpty() ? "Sin resultados." : String.join("\n", elementos.stream().map(Object::toString).toList()); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        controles = new javax.swing.JPanel();
        etiquetaReporte = new javax.swing.JLabel();
        tipo = new javax.swing.JComboBox<>();
        etiquetaFiltro = new javax.swing.JLabel();
        filtro = new javax.swing.JTextField();
        generar = new javax.swing.JButton();
        desplazamientoReporte = new javax.swing.JScrollPane();
        resultado = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reportes de biblioteca");
        getContentPane().setLayout(new java.awt.BorderLayout());
        controles.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        etiquetaReporte.setText("Reporte:");
        tipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Inventario de libros", "Inventario de libros prestados", "Préstamos activos", "Estudiantes con préstamos", "Libros prestados por prestatario", "Préstamos vencidos", "Historial por prestatario"}));
        etiquetaFiltro.setText("Código prestatario:");
        filtro.setColumns(12);
        generar.setText("Generar");
        resultado.setEditable(false);

        getContentPane().add(controles, java.awt.BorderLayout.NORTH);
        controles.add(etiquetaReporte);
        controles.add(tipo);
        controles.add(etiquetaFiltro);
        controles.add(filtro);
        controles.add(generar);
        getContentPane().add(desplazamientoReporte, java.awt.BorderLayout.CENTER);
        desplazamientoReporte.setViewportView(resultado);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel controles;
    private javax.swing.JLabel etiquetaReporte;
    private javax.swing.JComboBox<String> tipo;
    private javax.swing.JLabel etiquetaFiltro;
    private javax.swing.JTextField filtro;
    private javax.swing.JButton generar;
    private javax.swing.JScrollPane desplazamientoReporte;
    private javax.swing.JTextArea resultado;
    // End of variables declaration//GEN-END:variables
}

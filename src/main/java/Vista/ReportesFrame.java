package Vista;

import Negocio.BibliotecaService;
import Negocio.Prestamo;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;

public class ReportesFrame extends JFrame {
    private final BibliotecaService servicio;
    private final JComboBox<String> tipo = new JComboBox<>(new String[]{"Inventario de libros",
            "Inventario de libros prestados", "Préstamos activos", "Estudiantes con préstamos",
            "Libros prestados por prestatario", "Préstamos vencidos", "Historial por prestatario"});
    private final JTextField filtro = new JTextField(12);
    private final JTextArea resultado = new JTextArea();
    public ReportesFrame(BibliotecaService servicio) {
        super("Reportes de biblioteca"); this.servicio = servicio;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); setSize(760, 520); setLocationRelativeTo(null);
        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT)); controles.add(new JLabel("Reporte:")); controles.add(tipo);
        controles.add(new JLabel("Código prestatario:")); controles.add(filtro);
        JButton generar = new JButton("Generar"); generar.addActionListener(e -> generar()); controles.add(generar);
        resultado.setEditable(false); resultado.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 13));
        add(controles, BorderLayout.NORTH); add(new JScrollPane(resultado), BorderLayout.CENTER); generar();
    }
    private void generar() {
        int seleccionado = tipo.getSelectedIndex();
        if (seleccionado == 0) resultado.setText(unir(servicio.libros()));
        else if (seleccionado == 1) resultado.setText(unir(servicio.libros().stream()
                .filter(l -> l.tieneEstado(Negocio.Libro.PRESTADO)).toList()));
        else if (seleccionado == 2) resultado.setText(unir(servicio.activos()));
        else if (seleccionado == 3) resultado.setText(unir(servicio.estudiantesConPrestamos()));
        else if (seleccionado == 4) resultado.setText(unir(servicio.librosPrestadosPorPrestatario()));
        else if (seleccionado == 5) resultado.setText(unir(servicio.activos().stream()
                .filter(p -> p.getFechaDevolucionPrevista().isBefore(LocalDate.now())).toList()));
        else {
            try { resultado.setText(unir(servicio.porPrestatario(filtro.getText().trim()))); }
            catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Reporte", JOptionPane.WARNING_MESSAGE); }
        }
    }
    private String unir(List<?> elementos) { return elementos.isEmpty() ? "Sin resultados." : String.join("\n", elementos.stream().map(Object::toString).toList()); }
}

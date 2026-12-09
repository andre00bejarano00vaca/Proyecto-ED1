package Vista;

import Negocio.BibliotecaService;
import java.awt.Component;
import java.io.IOException;
import java.util.List;
import java.util.function.Supplier;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** Operaciones compartidas por las ventanas con una tabla editable en el diseñador. */
final class VentanaTabla {
    private final Component ventana;
    private final JTable tabla;
    private final Supplier<List<Object[]>> filas;

    VentanaTabla(Component ventana, JTable tabla, Supplier<List<Object[]>> filas) {
        this.ventana = ventana;
        this.tabla = tabla;
        this.filas = filas;
    }

    void ejecutar(Runnable operacion) {
        try {
            operacion.run();
            actualizar();
        } catch (Exception error) {
            JOptionPane.showMessageDialog(ventana, error.getMessage(), "No se pudo completar", JOptionPane.ERROR_MESSAGE);
        }
    }

    void guardar(BibliotecaService servicio) {
        try {
            servicio.guardar();
        } catch (IOException error) {
            throw new IllegalStateException("No se pudo guardar: " + error.getMessage(), error);
        }
    }

    Object valorSeleccionado(int columna) {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            throw new IllegalArgumentException("Seleccione un elemento de la tabla");
        }
        return tabla.getModel().getValueAt(tabla.convertRowIndexToModel(fila), columna);
    }

    void actualizar() {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        for (Object[] fila : filas.get()) {
            modelo.addRow(fila);
        }
    }
}

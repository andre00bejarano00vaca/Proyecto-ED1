package Vista;

import java.awt.Component;
import java.awt.Window;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;

/** Ventana modal para los campos solicitados por cada operación. */
public class DialogoFormulario extends JDialog {
    private boolean confirmado;

    DialogoFormulario(Window propietario, String titulo) {
        super(propietario, titulo, ModalityType.APPLICATION_MODAL);
        initComponents();
        aceptar.addActionListener(e -> {
            confirmado = true;
            dispose();
        });
        cancelar.addActionListener(e -> dispose());
        getRootPane().setDefaultButton(aceptar);
    }

    boolean mostrar(Component referencia, String[] etiquetas, JComponent[] entradas) {
        for (int i = 0; i < etiquetas.length; i++) {
            JLabel etiqueta = new JLabel(etiquetas[i]);
            etiqueta.setLabelFor(entradas[i]);
            campos.add(etiqueta);
            campos.add(entradas[i]);
        }
        pack();
        setLocationRelativeTo(referencia);
        setVisible(true);
        return confirmado;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        campos = new javax.swing.JPanel();
        acciones = new javax.swing.JPanel();
        aceptar = new javax.swing.JButton();
        cancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new java.awt.BorderLayout(0, 8));
        campos.setLayout(new java.awt.GridLayout(0, 2, 8, 8));
        acciones.setLayout(new java.awt.FlowLayout());
        aceptar.setText("Aceptar");
        cancelar.setText("Cancelar");

        getContentPane().add(campos, java.awt.BorderLayout.CENTER);
        getContentPane().add(acciones, java.awt.BorderLayout.SOUTH);
        acciones.add(aceptar);
        acciones.add(cancelar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel campos;
    private javax.swing.JPanel acciones;
    private javax.swing.JButton aceptar;
    private javax.swing.JButton cancelar;
    // End of variables declaration//GEN-END:variables
}

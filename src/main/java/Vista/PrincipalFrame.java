package Vista;

import Negocio.BibliotecaService;
import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PrincipalFrame extends JFrame {

    private final BibliotecaService servicio;

    public PrincipalFrame(BibliotecaService servicio) {
        this.servicio = servicio;
        initComponents();
        raiz.setBorder(new EmptyBorder(32, 38, 32, 38));
        raiz.setBackground(new Color(247, 248, 250));
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        subtitulo.setForeground(new Color(90, 99, 112));
        for (JButton boton : new JButton[]{libros, estudiantes, prestatarios, prestamos, reportes, guardarSalir}) {
            boton.setBackground(Color.WHITE);
            boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(224, 228, 234)), new EmptyBorder(12, 12, 12, 12)));
        }
        setSize(820, 560);
        setMinimumSize(new Dimension(700, 480));
        setLocationRelativeTo(null);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                salir();
            }
        });
        libros.addActionListener(e -> new LibrosFrame(servicio).setVisible(true));
        estudiantes.addActionListener(e -> new EstudiantesFrame(servicio).setVisible(true));
        prestatarios.addActionListener(e -> new PrestatariosFrame(servicio).setVisible(true));
        prestamos.addActionListener(e -> new PrestamosFrame(servicio).setVisible(true));
        reportes.addActionListener(e -> new ReportesFrame(servicio).setVisible(true));
        guardarSalir.addActionListener(e -> salir());
    }

    private void salir() {
        try {
            servicio.guardar();
            dispose();
        } catch (IOException error) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar: " + error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        raiz = new javax.swing.JPanel();
        encabezado = new javax.swing.JPanel();
        titulo = new javax.swing.JLabel();
        subtitulo = new javax.swing.JLabel();
        tarjetas = new javax.swing.JPanel();
        libros = new javax.swing.JButton();
        estudiantes = new javax.swing.JButton();
        prestatarios = new javax.swing.JButton();
        prestamos = new javax.swing.JButton();
        reportes = new javax.swing.JButton();
        guardarSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Biblioteca | Panel principal");
        getContentPane().setLayout(new java.awt.BorderLayout());
        raiz.setLayout(new java.awt.BorderLayout(24, 24));
        encabezado.setOpaque(false);
        encabezado.setLayout(new java.awt.GridLayout(2, 1, 0, 5));
        titulo.setText("Sistema de biblioteca");
        subtitulo.setText("Administra el catálogo, los lectores y los préstamos.");
        tarjetas.setOpaque(false);
        tarjetas.setLayout(new java.awt.GridLayout(2, 3, 14, 14));
        libros.setText("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>Libros</b><br><br><span style='color:#596273'>Registrar, consultar y retirar títulos.</span></div></html>");
        libros.setHorizontalAlignment(2);
        libros.setFocusPainted(false);
        estudiantes.setText("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>Estudiantes</b><br><br><span style='color:#596273'>Gestionar lectores y su estado.</span></div></html>");
        estudiantes.setHorizontalAlignment(2);
        estudiantes.setFocusPainted(false);
        prestatarios.setText("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>Prestatarios</b><br><br><span style='color:#596273'>Administrar responsables de préstamo.</span></div></html>");
        prestatarios.setHorizontalAlignment(2);
        prestatarios.setFocusPainted(false);
        prestamos.setText("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>Préstamos</b><br><br><span style='color:#596273'>Registrar préstamos y devoluciones.</span></div></html>");
        prestamos.setHorizontalAlignment(2);
        prestamos.setFocusPainted(false);
        reportes.setText("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>Reportes</b><br><br><span style='color:#596273'>Revisar inventario y actividad.</span></div></html>");
        reportes.setHorizontalAlignment(2);
        reportes.setFocusPainted(false);
        guardarSalir.setText("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>Guardar y salir</b><br><br><span style='color:#596273'>Guardar los cambios del sistema.</span></div></html>");
        guardarSalir.setHorizontalAlignment(2);
        guardarSalir.setFocusPainted(false);

        getContentPane().add(raiz, java.awt.BorderLayout.CENTER);
        raiz.add(encabezado, java.awt.BorderLayout.NORTH);
        encabezado.add(titulo);
        encabezado.add(subtitulo);
        raiz.add(tarjetas, java.awt.BorderLayout.CENTER);
        tarjetas.add(libros);
        tarjetas.add(estudiantes);
        tarjetas.add(prestatarios);
        tarjetas.add(prestamos);
        tarjetas.add(reportes);
        tarjetas.add(guardarSalir);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel raiz;
    private javax.swing.JPanel encabezado;
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel subtitulo;
    private javax.swing.JPanel tarjetas;
    private javax.swing.JButton libros;
    private javax.swing.JButton estudiantes;
    private javax.swing.JButton prestatarios;
    private javax.swing.JButton prestamos;
    private javax.swing.JButton reportes;
    private javax.swing.JButton guardarSalir;
    // End of variables declaration//GEN-END:variables
}

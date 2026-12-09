package Vista;

import Negocio.BibliotecaService;
import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PrincipalFrame extends JFrame {
    private final BibliotecaService servicio;

    public PrincipalFrame(BibliotecaService servicio) {
        super("Biblioteca | Panel principal");
        this.servicio = servicio;
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(820, 560);
        setMinimumSize(new Dimension(700, 480));
        setLocationRelativeTo(null);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) { salir(); }
        });
        construir();
    }

    private void construir() {
        JPanel raiz = new JPanel(new BorderLayout(24, 24));
        raiz.setBorder(new EmptyBorder(32, 38, 32, 38));
        raiz.setBackground(new Color(247, 248, 250));
        JLabel titulo = new JLabel("Sistema de biblioteca");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        JLabel subtitulo = new JLabel("Administra el catálogo, los lectores y los préstamos.");
        subtitulo.setForeground(new Color(90, 99, 112));
        JPanel encabezado = new JPanel(new GridLayout(2, 1, 0, 5));
        encabezado.setOpaque(false);
        encabezado.add(titulo); encabezado.add(subtitulo);
        raiz.add(encabezado, BorderLayout.NORTH);

        JPanel tarjetas = new JPanel(new GridLayout(2, 3, 14, 14));
        tarjetas.setOpaque(false);
        agregar(tarjetas, "Libros", "Registrar, consultar y retirar títulos.", () -> new LibrosFrame(servicio).setVisible(true));
        agregar(tarjetas, "Estudiantes", "Gestionar lectores y su estado.", () -> new EstudiantesFrame(servicio).setVisible(true));
        agregar(tarjetas, "Prestatarios", "Administrar responsables de préstamo.", () -> new PrestatariosFrame(servicio).setVisible(true));
        agregar(tarjetas, "Préstamos", "Registrar préstamos y devoluciones.", () -> new PrestamosFrame(servicio).setVisible(true));
        agregar(tarjetas, "Reportes", "Revisar inventario y actividad.", () -> new ReportesFrame(servicio).setVisible(true));
        agregar(tarjetas, "Guardar y salir", "Guardar los cambios del sistema.", this::salir);
        raiz.add(tarjetas, BorderLayout.CENTER);
        setContentPane(raiz);
    }

    private void agregar(JPanel panel, String nombre, String detalle, Runnable accion) {
        JButton boton = new JButton("<html><div style='text-align:left;padding:8px'><b style='font-size:16px'>" + nombre
                + "</b><br><br><span style='color:#596273'>" + detalle + "</span></div></html>");
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setFocusPainted(false);
        boton.setBackground(Color.WHITE);
        boton.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(224, 228, 234)),
                new EmptyBorder(12, 12, 12, 12)));
        boton.addActionListener(e -> accion.run());
        panel.add(boton);
    }

    private void salir() {
        try {
            servicio.guardar();
            dispose();
        } catch (IOException error) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar: " + error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

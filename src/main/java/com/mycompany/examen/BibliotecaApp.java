package com.mycompany.examen;

import Negocio.BibliotecaService;
import Negocio.Persistencia;
import Vista.PrincipalFrame;
import java.awt.EventQueue;
import java.io.IOException;
import java.nio.file.Path;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public final class BibliotecaApp {

    private BibliotecaApp() {
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                Persistencia persistencia = new Persistencia(Path.of(args.length > 0 ? args[0] : "biblioteca.dat"));
                BibliotecaService servicio = new BibliotecaService(persistencia.cargar(), persistencia);
                new PrincipalFrame(servicio).setVisible(true);
            } catch (IOException | RuntimeException error) {
                JOptionPane.showMessageDialog(null, "No se pudo iniciar la biblioteca:\n" + error.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception error) {
                JOptionPane.showMessageDialog(null, "No se pudo iniciar la interfaz:\n" + error.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

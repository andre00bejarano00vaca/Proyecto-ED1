package Vista;

import java.awt.Component;
import java.awt.Window;
import java.time.LocalDate;
import javax.swing.*;

final class Formularios {

    private Formularios() {
    }

    static String[] pedir(Component padre, String titulo, String... etiquetas) {
        return pedir(padre, titulo, etiquetas, new String[etiquetas.length]);
    }

    static String[] pedir(Component padre, String titulo, String[] etiquetas, String[] valoresIniciales) {
        return pedirConSeleccion(padre, titulo, etiquetas, valoresIniciales, -1, new String[0]);
    }

    static String[] pedirConSeleccion(Component padre, String titulo, String[] etiquetas,
            String[] valoresIniciales, int indiceSeleccion, String[] opciones) {
        if (indiceSeleccion < 0) {
            return pedirConSelecciones(padre, titulo, etiquetas, valoresIniciales, new int[0], new String[0][]);
        }
        return pedirConSelecciones(padre, titulo, etiquetas, valoresIniciales,
                new int[]{indiceSeleccion}, new String[][]{opciones});
    }

    static String[] pedirConSelecciones(Component padre, String titulo, String[] etiquetas,
            String[] valoresIniciales, int[] indicesSeleccion,
            String[][] opciones) {
        if (etiquetas.length != valoresIniciales.length) {
            throw new IllegalArgumentException("Cada campo debe tener un valor inicial");
        }
        if (indicesSeleccion.length != opciones.length) {
            throw new IllegalArgumentException("Cada selector debe tener sus opciones");
        }
        JComponent[] entradas = new JComponent[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            int posicionSelector = -1;
            for (int j = 0; j < indicesSeleccion.length; j++) {
                if (indicesSeleccion[j] == i) {
                    posicionSelector = j;
                }
            }
            if (posicionSelector >= 0) {
                JComboBox<String> seleccion = new JComboBox<>(opciones[posicionSelector]);
                seleccion.setSelectedItem(valoresIniciales[i]);
                entradas[i] = seleccion;
            } else {
                entradas[i] = new JTextField(valoresIniciales[i] == null ? "" : valoresIniciales[i]);
            }
        }
        Window propietario = padre instanceof Window ventana ? ventana : SwingUtilities.getWindowAncestor(padre);
        DialogoFormulario dialogo = new DialogoFormulario(propietario, titulo);
        if (!dialogo.mostrar(padre, etiquetas, entradas)) {
            return null;
        }
        String[] valores = new String[entradas.length];
        for (int i = 0; i < entradas.length; i++) {
            if (entradas[i] instanceof JTextField texto) {
                valores[i] = texto.getText().trim();
            } else {
                valores[i] = ((JComboBox<?>) entradas[i]).getSelectedItem().toString();
            }
        }
        return valores;
    }

    static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Complete el campo: " + campo);
        }
        return valor;
    }

    static LocalDate fecha(String valor) {
        try {
            return LocalDate.parse(requerido(valor, "fecha (AAAA-MM-DD)"));
        } catch (java.time.DateTimeException ex) {
            throw new IllegalArgumentException("Use el formato de fecha AAAA-MM-DD");
        }
    }
}

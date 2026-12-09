package Vista;

import Negocio.BibliotecaService;
import Negocio.Prestatario;
import java.util.List;
import javax.swing.JOptionPane;

public class PrestatariosFrame extends javax.swing.JFrame {

    private final BibliotecaService servicio;
    private final VentanaTabla controlTabla;
    private String consultaBusqueda = "";

    public PrestatariosFrame(BibliotecaService servicio) {
        this.servicio = servicio;
        initComponents();
        controlTabla = new VentanaTabla(this, tabla, this::filas);

        recargar.addActionListener(e -> controlTabla.actualizar());
        registrar.addActionListener(e -> controlTabla.ejecutar(this::registrar));
        eliminar.addActionListener(e -> controlTabla.ejecutar(this::eliminar));
        editar.addActionListener(e -> controlTabla.ejecutar(this::editar));
        consulta.addActionListener(e -> buscar());
        buscar.addActionListener(e -> buscar());
        limpiar.addActionListener(e -> {
            consulta.setText("");
            buscar();
        });
        setSize(900, 560);
        setMinimumSize(new java.awt.Dimension(720, 420));
        setLocationRelativeTo(null);
        controlTabla.actualizar();
    }

    private void buscar() {
        consultaBusqueda = consulta.getText().trim();
        controlTabla.actualizar();
    }

    private List<Object[]> filas() {
        return servicio.buscarPrestatarios(consultaBusqueda).stream().map(p -> new Object[]{p.getCodigo(), p.getNombre(), p.getCi(), p.getFechaNacimiento(), p.getSexo(), p.getTelefono(), p.estaActivo() ? "ACTIVO" : "INACTIVO"}).toList();
    }

    private void registrar() {
        String[] v = Formularios.pedirConSeleccion(this, "Registrar prestatario",
                new String[]{"Código", "Nombre", "CI", "Nacimiento (AAAA-MM-DD)", "Sexo", "Teléfono"},
                new String[]{"", "", "", "", "Masculino", ""},
                4, new String[]{"Masculino", "Femenino"});
        if (v == null) {
            return;
        }
        servicio.agregar(new Prestatario(v[0], v[1], v[2], Formularios.fecha(v[3]), v[4], v[5]));
        controlTabla.guardar(servicio);
    }

    private void editar() {
        Prestatario prestatario = servicio.prestatario(controlTabla.valorSeleccionado(0).toString());
        String sexo = prestatario.getSexo();
        String[] opcionesSexo = "Masculino".equals(sexo) || "Femenino".equals(sexo)
                ? new String[]{"Masculino", "Femenino"}
                : new String[]{"Masculino", "Femenino", sexo};
        String[] v = Formularios.pedirConSelecciones(this, "Editar prestatario",
                new String[]{"Nombre", "CI", "Nacimiento (AAAA-MM-DD)", "Sexo", "Teléfono", "Activo"},
                new String[]{prestatario.getNombre(), prestatario.getCi(),
                    prestatario.getFechaNacimiento().toString(), sexo,
                    prestatario.getTelefono(), prestatario.estaActivo() ? "Sí" : "No"},
                new int[]{3, 5}, new String[][]{opcionesSexo, {"Sí", "No"}});
        if (v == null) {
            return;
        }
        servicio.actualizarPrestatario(prestatario.getCodigo(), v[0], v[1],
                Formularios.fecha(v[2]), v[3], v[4]);
        servicio.estadoPrestatario(prestatario.getCodigo(), v[5].equals("Sí"));
        controlTabla.guardar(servicio);
    }

    private void eliminar() {
        String codigo = controlTabla.valorSeleccionado(0).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar al prestatario " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            servicio.eliminarPrestatario(codigo);
            controlTabla.guardar(servicio);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        botones = new javax.swing.JPanel();
        recargar = new javax.swing.JButton();
        registrar = new javax.swing.JButton();
        editar = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        etiquetaBuscar = new javax.swing.JLabel();
        consulta = new javax.swing.JTextField();
        buscar = new javax.swing.JButton();
        limpiar = new javax.swing.JButton();
        desplazamientoTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Prestatarios");
        getContentPane().setLayout(new java.awt.BorderLayout(8, 8));
        botones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8));
        recargar.setText("Recargar");
        registrar.setText("Registrar");
        editar.setText("Editar seleccionado");
        eliminar.setText("Eliminar seleccionado");
        etiquetaBuscar.setText("Buscar:");
        consulta.setColumns(14);
        buscar.setText("Buscar");
        limpiar.setText("Limpiar");
        tabla.setRowHeight(26);
        tabla.setAutoCreateRowSorter(true);
        tabla.setModel(new javax.swing.table.DefaultTableModel(
                new String[]{"Código", "Nombre", "CI", "Nacimiento", "Sexo", "Teléfono", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        });

        getContentPane().add(botones, java.awt.BorderLayout.NORTH);
        botones.add(recargar);
        botones.add(registrar);
        botones.add(editar);
        botones.add(eliminar);
        botones.add(etiquetaBuscar);
        botones.add(consulta);
        botones.add(buscar);
        botones.add(limpiar);
        getContentPane().add(desplazamientoTabla, java.awt.BorderLayout.CENTER);
        desplazamientoTabla.setViewportView(tabla);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel botones;
    private javax.swing.JButton recargar;
    private javax.swing.JButton registrar;
    private javax.swing.JButton editar;
    private javax.swing.JButton eliminar;
    private javax.swing.JLabel etiquetaBuscar;
    private javax.swing.JTextField consulta;
    private javax.swing.JButton buscar;
    private javax.swing.JButton limpiar;
    private javax.swing.JScrollPane desplazamientoTabla;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}

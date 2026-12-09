package Vista;

import Negocio.BibliotecaService;
import Negocio.Estudiante;
import java.util.List;
import javax.swing.JOptionPane;

public class EstudiantesFrame extends VentanaTabla {
    private final BibliotecaService servicio;
    public EstudiantesFrame(BibliotecaService servicio) {
        super("Estudiantes", "Registro", "CI", "Nombre", "Nacimiento", "Carrera", "Facultad", "Sexo", "Teléfono", "Estado"); this.servicio = servicio; actualizar();
    }
    @Override protected List<Object[]> filas() {
        return servicio.buscarEstudiantes(consultaBusqueda()).stream().map(e -> new Object[]{e.getRegistro(), e.getCi(), e.getNombre(), e.getFechaNacimiento(), e.getCarrera(), e.getFacultad(), e.getSexo(), e.getTelefono(), e.descripcionEstado()}).toList();
    }
    @Override protected void registrar() {
        String[] etiquetas = {"Registro", "CI", "Nombre", "Nacimiento (AAAA-MM-DD)", "Carrera",
                "Facultad", "Sexo", "Teléfono", "Dirección"};
        String[] v = Formularios.pedirConSeleccion(this, "Registrar estudiante", etiquetas,
                new String[]{"", "", "", "", "", "", "Masculino", "", ""},
                6, new String[]{"Masculino", "Femenino"});
        if (v == null) return;
        servicio.agregar(new Estudiante(v[0], v[1], v[2], Formularios.fecha(v[3]), v[4], v[5], v[6], v[7], v[8])); guardar(servicio);
    }
    @Override protected void editar() {
        Estudiante estudiante = servicio.estudiante(valorSeleccionado(0).toString());
        String[] v = Formularios.pedirConSelecciones(this, "Editar estudiante",
                new String[]{"CI", "Nombre", "Nacimiento (AAAA-MM-DD)", "Carrera", "Facultad",
                        "Sexo", "Teléfono", "Dirección", "Activo", "Sancionado"},
                new String[]{estudiante.getCi(), estudiante.getNombre(), estudiante.getFechaNacimiento().toString(),
                        estudiante.getCarrera(), estudiante.getFacultad(), estudiante.getSexo(),
                        estudiante.getTelefono(), estudiante.getDireccion(),
                        estudiante.tieneEstado(Estudiante.ACTIVO) ? "Sí" : "No",
                        estudiante.tieneEstado(Estudiante.SANCIONADO) ? "Sí" : "No"},
                new int[]{5, 8, 9},
                new String[][]{{"Masculino", "Femenino"}, {"Sí", "No"}, {"No", "Sí"}});
        if (v == null) return;
        servicio.actualizarEstudiante(estudiante.getRegistro(), v[0], v[1], Formularios.fecha(v[2]),
                v[3], v[4], v[5], v[6], v[7]);
        servicio.estadoEstudiante(estudiante.getRegistro(), Estudiante.ACTIVO, v[8].equals("Sí"));
        servicio.estadoEstudiante(estudiante.getRegistro(), Estudiante.SANCIONADO, v[9].equals("Sí"));
        guardar(servicio);
    }
    @Override protected void eliminar() {
        String registro = valorSeleccionado(0).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar al estudiante " + registro + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { servicio.eliminarEstudiante(registro); guardar(servicio); }
    }
}

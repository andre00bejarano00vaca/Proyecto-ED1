package Vista;

import Negocio.BibliotecaService;
import Negocio.Prestatario;
import java.util.List;
import javax.swing.JOptionPane;

public class PrestatariosFrame extends VentanaTabla {
    private final BibliotecaService servicio;
    public PrestatariosFrame(BibliotecaService servicio) {
        super("Prestatarios", "Código", "Nombre", "CI", "Nacimiento", "Sexo", "Teléfono", "Estado"); this.servicio = servicio; actualizar();
    }
    @Override protected List<Object[]> filas() {
        return servicio.buscarPrestatarios(consultaBusqueda()).stream().map(p -> new Object[]{p.getCodigo(), p.getNombre(), p.getCi(), p.getFechaNacimiento(), p.getSexo(), p.getTelefono(), p.estaActivo() ? "ACTIVO" : "INACTIVO"}).toList();
    }
    @Override protected void registrar() {
        String[] v = Formularios.pedirConSeleccion(this, "Registrar prestatario",
                new String[]{"Código", "Nombre", "CI", "Nacimiento (AAAA-MM-DD)", "Sexo", "Teléfono"},
                new String[]{"", "", "", "", "Masculino", ""},
                4, new String[]{"Masculino", "Femenino"});
        if (v == null) return;
        servicio.agregar(new Prestatario(v[0], v[1], v[2], Formularios.fecha(v[3]), v[4], v[5])); guardar(servicio);
    }
    @Override protected void editar() {
        Prestatario prestatario = servicio.prestatario(valorSeleccionado(0).toString());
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
        if (v == null) return;
        servicio.actualizarPrestatario(prestatario.getCodigo(), v[0], v[1],
                Formularios.fecha(v[2]), v[3], v[4]);
        servicio.estadoPrestatario(prestatario.getCodigo(), v[5].equals("Sí"));
        guardar(servicio);
    }
    @Override protected void eliminar() {
        String codigo = valorSeleccionado(0).toString();
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar al prestatario " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) { servicio.eliminarPrestatario(codigo); guardar(servicio); }
    }
}

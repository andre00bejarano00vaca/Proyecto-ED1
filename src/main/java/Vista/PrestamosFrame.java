package Vista;

import Negocio.BibliotecaService;
import Negocio.Prestamo;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;

public class PrestamosFrame extends VentanaTabla {
    private final BibliotecaService servicio;
    public PrestamosFrame(BibliotecaService servicio) {
        super(false, false, "Préstamos y devoluciones", "N.º", "Libro", "Estudiante", "Prestatario",
                "Fecha", "Hora", "Devolución prevista", "Devolución real", "Estado", "Observación");
        this.servicio = servicio; actualizar();
        javax.swing.JButton devolver = new javax.swing.JButton("Registrar devolución");
        devolver.addActionListener(e -> ejecutar(this::devolverSeleccionado));
        ((javax.swing.JPanel)getContentPane().getComponent(0)).add(devolver);
    }
    @Override protected List<Object[]> filas() {
        return servicio.prestamos().stream().map(p -> new Object[]{p.getCodigo(), p.getCodigoLibro(),
                p.getRegistroEstudiante(), p.getCodigoPrestatario(), p.getFechaPrestamo(),
                p.getHoraPrestamo().withNano(0), p.getFechaDevolucionPrevista(),
                p.getFechaDevolucionReal() == null ? "" : p.getFechaDevolucionReal(),
                p.estaDevuelto() ? "DEVUELTO" : "PENDIENTE", p.getObservacion()}).toList();
    }
    @Override protected void registrar() {
        String[] v = Formularios.pedir(this, "Registrar préstamo", "Código del libro", "Registro del estudiante", "Código del prestatario", "Devolución prevista (AAAA-MM-DD)", "Observación");
        if (v == null) return;
        Prestamo p = servicio.prestar(v[0], v[1], v[2], Formularios.fecha(v[3]), v[4]);
        guardar(servicio);
        JOptionPane.showMessageDialog(this, "Préstamo registrado con número " + p.getCodigo());
    }
    private void devolverSeleccionado() {
        Object codigo = valorSeleccionado(0);
        String observacion = JOptionPane.showInputDialog(this, "Observación de devolución:", "Devolución", JOptionPane.PLAIN_MESSAGE);
        if (observacion == null) return;
        servicio.devolver(Long.parseLong(codigo.toString()), observacion); guardar(servicio);
    }
    @Override protected void eliminar() { throw new UnsupportedOperationException("Los préstamos se cierran mediante devolución"); }
}

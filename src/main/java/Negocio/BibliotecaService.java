package Negocio;
import java.io.IOException;
import java.time.*;
import java.util.*;

public class BibliotecaService {
 private final SistemaDatos d; private final Persistencia p;
 public BibliotecaService(SistemaDatos d, Persistencia p){this.d=d;this.p=p;}
 public void guardar() throws IOException{p.guardar(d);}
 public List<Libro> libros(){return List.copyOf(d.getLibros());}
 public List<Estudiante> estudiantes(){return List.copyOf(d.getEstudiantes());}
 public List<Prestatario> prestatarios(){return List.copyOf(d.getPrestatarios());}
 public List<Prestamo> prestamos(){return List.copyOf(d.getPrestamos());}
 public Libro libro(String c){return d.getLibros().stream().filter(x->x.getCodigo().equalsIgnoreCase(c)).findFirst().orElseThrow(()->new IllegalArgumentException("Libro inexistente"));}
 public Estudiante estudiante(String c){return d.getEstudiantes().stream().filter(x->x.getRegistro().equalsIgnoreCase(c)).findFirst().orElseThrow(()->new IllegalArgumentException("Estudiante inexistente"));}
 public Prestatario prestatario(String c){return d.getPrestatarios().stream().filter(x->x.getCodigo().equalsIgnoreCase(c)).findFirst().orElseThrow(()->new IllegalArgumentException("Prestatario inexistente"));}
 public void agregar(Libro x){if(d.getLibros().stream().anyMatch(y->y.getCodigo().equalsIgnoreCase(x.getCodigo())))throw new IllegalArgumentException("Código de libro duplicado");d.getLibros().add(x);}
 public void agregar(Estudiante x){if(d.getEstudiantes().stream().anyMatch(y->y.getRegistro().equalsIgnoreCase(x.getRegistro())||y.getCi().equalsIgnoreCase(x.getCi())))throw new IllegalArgumentException("Registro o CI duplicado");d.getEstudiantes().add(x);}
 public void agregar(Prestatario x){if(d.getPrestatarios().stream().anyMatch(y->y.getCodigo().equalsIgnoreCase(x.getCodigo())||y.getCi().equalsIgnoreCase(x.getCi())))throw new IllegalArgumentException("Código o CI duplicado");d.getPrestatarios().add(x);}
 public void actualizarLibro(String codigo,String titulo,String autor,String edicion,int paginas,int anio,int tomo,String editorial){
  Libro actual=libro(codigo);
  Libro validado=new Libro(codigo,titulo,autor,edicion,paginas,anio,tomo,editorial);
  actual.setTitulo(validado.getTitulo());actual.setAutor(validado.getAutor());actual.setEdicion(validado.getEdicion());
  actual.setPaginas(validado.getPaginas());actual.setAnio(validado.getAnio());actual.setTomo(validado.getTomo());actual.setEditorial(validado.getEditorial());
 }
 public void actualizarEstudiante(String registro,String ci,String nombre,LocalDate fechaNacimiento,String carrera,String facultad,String sexo,String telefono,String direccion){
  Estudiante actual=estudiante(registro);
  if(d.getEstudiantes().stream().anyMatch(x->x!=actual&&x.getCi().equalsIgnoreCase(ci)))throw new IllegalArgumentException("CI duplicado");
  Estudiante validado=new Estudiante(registro,ci,nombre,fechaNacimiento,carrera,facultad,sexo,telefono,direccion);
  actual.actualizar(validado.getCi(),validado.getNombre(),validado.getFechaNacimiento(),validado.getCarrera(),validado.getFacultad(),validado.getSexo(),validado.getTelefono(),validado.getDireccion());
 }
 public void actualizarPrestatario(String codigo,String nombre,String ci,LocalDate fechaNacimiento,String sexo,String telefono){
  Prestatario actual=prestatario(codigo);
  if(d.getPrestatarios().stream().anyMatch(x->x!=actual&&x.getCi().equalsIgnoreCase(ci)))throw new IllegalArgumentException("CI duplicado");
  Prestatario validado=new Prestatario(codigo,nombre,ci,fechaNacimiento,sexo,telefono);
  actual.actualizar(validado.getNombre(),validado.getCi(),validado.getFechaNacimiento(),validado.getSexo(),validado.getTelefono());
 }
 public List<Libro> buscarLibros(String q){q=q.toLowerCase();final String c=q;return d.getLibros().stream().filter(x->x.getCodigo().toLowerCase().contains(c)||x.getTitulo().toLowerCase().contains(c)||x.getAutor().toLowerCase().contains(c)).toList();}
 public List<Estudiante> buscarEstudiantes(String q){q=q.toLowerCase();final String c=q;return d.getEstudiantes().stream().filter(x->x.getRegistro().toLowerCase().contains(c)||x.getCi().toLowerCase().contains(c)||x.getNombre().toLowerCase().contains(c)).toList();}
 public List<Prestatario> buscarPrestatarios(String q){q=q.toLowerCase();final String c=q;return d.getPrestatarios().stream().filter(x->x.getCodigo().toLowerCase().contains(c)||x.getCi().toLowerCase().contains(c)||x.getNombre().toLowerCase().contains(c)).toList();}
 public void eliminarLibro(String c){Libro x=libro(c);if(d.getPrestamos().stream().anyMatch(p->p.getCodigoLibro().equalsIgnoreCase(c)))throw new IllegalStateException("Tiene historial de préstamos");d.getLibros().remove(x);}
 public void eliminarEstudiante(String c){Estudiante x=estudiante(c);if(d.getPrestamos().stream().anyMatch(p->p.getRegistroEstudiante().equalsIgnoreCase(c)))throw new IllegalStateException("Tiene historial de préstamos");d.getEstudiantes().remove(x);}
 public void eliminarPrestatario(String c){Prestatario x=prestatario(c);if(d.getPrestamos().stream().anyMatch(p->p.getCodigoPrestatario().equalsIgnoreCase(c)))throw new IllegalStateException("Tiene historial de préstamos");d.getPrestatarios().remove(x);}
 public void estadoLibro(String c,int b,boolean a){Libro x=libro(c);if(b==Libro.PRESTADO)throw new IllegalArgumentException("PRESTADO sólo cambia mediante transacciones");if(b==Libro.DISPONIBLE&&x.tieneEstado(Libro.PRESTADO))throw new IllegalStateException("El libro está prestado");if(a)x.activarEstado(b);else x.desactivarEstado(b);}
 public void estadoEstudiante(String c,int b,boolean a){Estudiante x=estudiante(c);if(a)x.activarEstado(b);else x.desactivarEstado(b);}
 public void configurarEstadoLibro(String c,boolean danado,boolean reservado){
  Libro x=libro(c);
  if(x.tieneEstado(Libro.PRESTADO))throw new IllegalStateException("El estado PRESTADO sólo cambia mediante devolución");
  x.desactivarEstado(Libro.DISPONIBLE|Libro.DANADO|Libro.RESERVADO);
  if(danado)x.activarEstado(Libro.DANADO);else x.activarEstado(Libro.DISPONIBLE);
  if(reservado)x.activarEstado(Libro.RESERVADO);
 }
 public void estadoPrestatario(String c,boolean activo){prestatario(c).setActivo(activo);}
 public Prestamo prestar(String lc,String er,String pc,LocalDate f,String o){
  Libro l=libro(lc);Estudiante e=estudiante(er);Prestatario r=prestatario(pc);
  if(!l.tieneEstado(Libro.DISPONIBLE)||l.tieneEstado(Libro.PRESTADO|Libro.DANADO))throw new IllegalStateException("Libro no disponible");
  if(!e.tieneEstado(Estudiante.ACTIVO)||e.tieneEstado(Estudiante.SANCIONADO))throw new IllegalStateException("Estudiante inactivo o sancionado");
  if(!r.estaActivo())throw new IllegalStateException("Prestatario inactivo");
  LocalDate hoy=LocalDate.now();
  if(f==null)throw new IllegalArgumentException("La fecha de devolución es obligatoria");
  if(f.isBefore(hoy))throw new IllegalArgumentException("Fecha de devolución pasada");
  Prestamo x=new Prestamo(d.nuevoCodigoPrestamo(),l.getCodigo(),e.getRegistro(),r.getCodigo(),hoy,f,LocalTime.now(),o);d.getPrestamos().add(x);l.desactivarEstado(Libro.DISPONIBLE|Libro.RESERVADO);l.activarEstado(Libro.PRESTADO);return x;
 }
 public void devolver(long c,String o){Prestamo x=d.getPrestamos().stream().filter(y->y.getCodigo()==c).findFirst().orElseThrow(()->new IllegalArgumentException("Préstamo inexistente"));if(x.estaDevuelto())throw new IllegalStateException("Ya fue devuelto");Libro l=libro(x.getCodigoLibro());x.devolver(LocalDate.now(),o);l.desactivarEstado(Libro.PRESTADO);if(!l.tieneEstado(Libro.DANADO))l.activarEstado(Libro.DISPONIBLE);}
 public List<Prestamo> activos(){return d.getPrestamos().stream().filter(x->!x.estaDevuelto()).sorted(Comparator.comparing(Prestamo::getFechaDevolucionPrevista)).toList();}
 public List<Estudiante> estudiantesConPrestamos(){return d.getEstudiantes().stream().filter(e->d.getPrestamos().stream().anyMatch(x->x.getRegistroEstudiante().equalsIgnoreCase(e.getRegistro()))).toList();}
 public List<String> librosPrestadosPorPrestatario(){
  return d.getPrestamos().stream()
   .sorted(Comparator.comparing(Prestamo::getCodigoPrestatario,String.CASE_INSENSITIVE_ORDER).thenComparing(Prestamo::getFechaPrestamo))
   .map(x->{Prestatario r=prestatario(x.getCodigoPrestatario());Libro l=libro(x.getCodigoLibro());
    return "%s - %s | %s - %s | %s | %s".formatted(r.getCodigo(),r.getNombre(),l.getCodigo(),l.getTitulo(),x.getFechaPrestamo(),x.estaDevuelto()?"DEVUELTO":"PENDIENTE");})
   .toList();
 }
 public List<Prestamo> porPrestatario(String c){prestatario(c);return d.getPrestamos().stream().filter(x->x.getCodigoPrestatario().equalsIgnoreCase(c)).toList();}
}

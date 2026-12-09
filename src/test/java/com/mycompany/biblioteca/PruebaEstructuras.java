package com.mycompany.biblioteca;

import Negocio.BibliotecaService;
import Negocio.Bitwise;
import Negocio.Estudiante;
import Negocio.Libro;
import Negocio.ListaG;
import Negocio.Persistencia;
import Negocio.Prestamo;
import Negocio.Prestatario;
import Negocio.SistemaDatos;
import Negocio.VectorNbits;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

/** Pruebas sin dependencias externas; se ejecutan con java -ea. */
public class PruebaEstructuras {
    public static void main(String[] args) throws Exception {
        probarVectorNbits();
        probarBitwise();
        probarListaGenerica();
        probarBibliotecaYPersistencia();
        probarCodigosCoincidentes();
        probarActualizaciones();
        probarSexoConBits();
        probarBusquedasEstadosYReportes();
        System.out.println("Todas las pruebas pasaron correctamente.");
    }

    private static void probarBitwise() {
        Bitwise bits = new Bitwise();
        bits.setBit1(1);
        bits.Setbit1(32);
        verificar(bits.getBit(1) == 1 && bits.Getbit(32) == 1, "No se encendieron los bits");
        bits.setBit0(1);
        verificar(bits.getBit(1) == 0 && bits.getBit(32) == 1, "No se apagó el bit indicado");
        bits.activarMascara(Libro.DANADO | Libro.RESERVADO);
        verificar(bits.tieneTodos(Libro.DANADO | Libro.RESERVADO), "Falló la máscara combinada");
    }

    private static void probarVectorNbits() {
        VectorNbits vector = new VectorNbits(5, 20);
        int[] valores = {1, 1_048_575, 700_001, 2026, 17};
        for (int i = 0; i < valores.length; i++) vector.insertar(valores[i], i + 1);
        for (int i = 0; i < valores.length; i++) verificar(vector.sacar(i + 1) == valores[i], "VectorNbits perdió un valor");
        vector.insertar(42, 2);
        verificar(vector.sacar(2) == 42 && vector.sacar(3) == 700_001, "La sobrescritura alteró posiciones vecinas");
    }

    private static void probarListaGenerica() {
        ListaG<String> lista = new ListaG<>();
        lista.insertar("Zeta");
        lista.insertar("Alfa");
        lista.insertar("Medio");
        verificar(lista.size() == 3, "Cantidad incorrecta");
        verificar(lista.get(0).equals("Alfa") && lista.get(2).equals("Zeta"), "La lista no quedó ordenada");
        verificar(!lista.add("Alfa"), "La lista aceptó un duplicado");
        verificar(lista.remove("Medio") && lista.size() == 2, "No se eliminó el nodo");
    }

    private static void probarBibliotecaYPersistencia() throws Exception {
        Path archivo = Files.createTempDirectory("biblioteca-estructuras-").resolve("datos.dat");
        Persistencia persistencia = new Persistencia(archivo);
        SistemaDatos datos = new SistemaDatos();
        BibliotecaService servicio = new BibliotecaService(datos, persistencia);
        servicio.agregar(new Libro("L20", "Algoritmos", "Autor", "2", 550, 2026, 1, "Editorial"));
        servicio.agregar(new Estudiante("R20", "CI20", "Ana", LocalDate.of(2000, 1, 1),
                "Informática", "FCCT", "F", "700", "Santa Cruz"));
        servicio.agregar(new Prestatario("P20", "Mario", "CI30", LocalDate.of(1990, 1, 1), "M", "701"));
        Prestamo prestamo = servicio.prestar("L20", "R20", "P20", LocalDate.now().plusDays(7), "Prueba");
        servicio.devolver(prestamo.getCodigo(), "Correcto");
        servicio.guardar();

        SistemaDatos recuperado = persistencia.cargar();
        verificar(recuperado.getLibros() instanceof ListaG<?>, "Los libros no se reconstruyeron como ListaG");
        verificar(recuperado.getLibros().get(0).getPaginas() == 550, "VectorNbits no sobrevivió a la serialización");
        verificar(recuperado.getLibros().get(0).getEstadoBits() != null
                && recuperado.getLibros().get(0).tieneEstado(Libro.DISPONIBLE), "Bitwise no sobrevivió a la serialización");
        verificar(recuperado.getPrestatarios().get(0).getSexo().equals("Masculino"),
                "El sexo del prestatario no sobrevivió a la serialización");
        verificar(recuperado.getPrestamos().size() == 1 && recuperado.getPrestamos().get(0).estaDevuelto(),
                "La transacción no se reconstruyó");
    }

    private static void probarCodigosCoincidentes() {
        SistemaDatos datos = new SistemaDatos();
        BibliotecaService servicio = new BibliotecaService(datos,
                new Persistencia(Path.of(System.getProperty("java.io.tmpdir"), "biblioteca-regresion.dat")));
        servicio.agregar(new Libro("L1", "Libro prestado", "Autor", "1", 100, 2026, 1, "Editorial"));
        servicio.agregar(new Libro("E1", "Libro sin préstamo", "Autor", "1", 100, 2026, 1, "Editorial"));
        servicio.agregar(new Estudiante("E1", "CI1", "Ana", LocalDate.of(2000, 1, 1),
                "Informática", "FCCT", "F", "700", "Santa Cruz"));
        servicio.agregar(new Prestatario("P1", "Mario", "CI2", LocalDate.of(1990, 1, 1), "M", "701"));
        servicio.prestar("L1", "E1", "P1", LocalDate.now().plusDays(1), "");

        servicio.eliminarLibro("E1");
        verificar(servicio.libros().size() == 1,
                "Un código coincidente con otro tipo bloqueó una eliminación válida");
    }

    private static void probarActualizaciones() {
        BibliotecaService servicio = new BibliotecaService(new SistemaDatos(),
                new Persistencia(Path.of(System.getProperty("java.io.tmpdir"), "biblioteca-update.dat")));
        servicio.agregar(new Libro("L1", "Anterior", "Autor", "1", 100, 2025, 1, "Editorial"));
        servicio.agregar(new Estudiante("E1", "CI1", "Ana", LocalDate.of(2000, 1, 1),
                "Informática", "FCCT", "F", "700", "Dirección 1"));
        servicio.agregar(new Prestatario("P1", "Mario", "CI2", LocalDate.of(1990, 1, 1), "M", "701"));

        servicio.actualizarLibro("L1", "Nuevo título", "Nueva autora", "2", 250, 2026, 3, "Nueva editorial");
        servicio.actualizarEstudiante("E1", "CI10", "Ana María", LocalDate.of(2000, 2, 2),
                "Sistemas", "Tecnología", "F", "710", "Dirección 2");
        servicio.actualizarPrestatario("P1", "Mario Pérez", "CI20", LocalDate.of(1990, 3, 3), "M", "711");

        verificar(servicio.libro("L1").getTitulo().equals("Nuevo título")
                && servicio.libro("L1").getPaginas() == 250, "No se actualizó el libro");
        verificar(servicio.estudiante("E1").getCi().equals("CI10")
                && servicio.estudiante("E1").getDireccion().equals("Dirección 2"), "No se actualizó el estudiante");
        verificar(servicio.prestatario("P1").getNombre().equals("Mario Pérez")
                && servicio.prestatario("P1").getTelefono().equals("711"), "No se actualizó el prestatario");
    }

    private static void probarSexoConBits() {
        Estudiante masculino = new Estudiante("M1", "CI-M", "Juan", LocalDate.of(2000, 1, 1),
                "Sistemas", "FCCT", "Masculino", "700", "Dirección");
        Estudiante femenino = new Estudiante("F1", "CI-F", "Ana", LocalDate.of(2000, 1, 1),
                "Sistemas", "FCCT", "Femenino", "701", "Dirección");
        verificar(masculino.getSexoBit() == 0 && masculino.getSexo().equals("Masculino"),
                "El sexo masculino no se almacenó con el bit 0");
        verificar(femenino.getSexoBit() == 1 && femenino.getSexo().equals("Femenino"),
                "El sexo femenino no se almacenó con el bit 1");

        LocalDate nacimiento = LocalDate.of(2000, 1, 1);
        Prestatario prestatario = new Prestatario("PRE-1", "Alex", "CI-1", nacimiento, "m", "0700");
        verificar(prestatario.getSexo().equals("Masculino"), "No se interpretó el sexo masculino");
        prestatario.actualizar("Alex", "CI-1", nacimiento, "F", "0700");
        verificar(prestatario.getSexo().equals("Femenino"), "No se actualizó el sexo femenino");
        prestatario.actualizar("Alex", "CI-1", nacimiento, "Sin especificar", "0700");
        verificar(prestatario.getSexo().equals("Sin especificar"),
                "Se perdió un valor de sexo fuera de las dos opciones compactadas");
    }

    private static void probarBusquedasEstadosYReportes() {
        BibliotecaService servicio = new BibliotecaService(new SistemaDatos(),
                new Persistencia(Path.of(System.getProperty("java.io.tmpdir"), "biblioteca-requisitos.dat")));
        servicio.agregar(new Libro("LIB-1", "Estructuras de datos", "Autor", "1", 300, 2026, 1, "Editorial"));
        servicio.agregar(new Estudiante("EST-1", "CI-1", "Laura", LocalDate.of(2001, 1, 1),
                "Informática", "FCCT", "Femenino", "700", "Dirección"));
        servicio.agregar(new Prestatario("PRE-1", "Responsable", "CI-2",
                LocalDate.of(1990, 1, 1), "Masculino", "701"));

        verificar(servicio.buscarLibros("estructuras").size() == 1
                && servicio.buscarEstudiantes("laura").size() == 1
                && servicio.buscarPrestatarios("responsable").size() == 1,
                "Las búsquedas exigidas no devolvieron los registros");

        servicio.configurarEstadoLibro("LIB-1", true, false);
        verificar(servicio.libro("LIB-1").tieneEstado(Libro.DANADO)
                && !servicio.libro("LIB-1").tieneEstado(Libro.DISPONIBLE),
                "No se actualizó el estado dañado del libro");
        servicio.configurarEstadoLibro("LIB-1", false, true);
        verificar(servicio.libro("LIB-1").tieneEstado(Libro.RESERVADO)
                && servicio.libro("LIB-1").tieneEstado(Libro.DISPONIBLE),
                "No se actualizó el estado reservado del libro");
        servicio.configurarEstadoLibro("LIB-1", false, false);

        servicio.estadoEstudiante("EST-1", Estudiante.SANCIONADO, true);
        servicio.estadoPrestatario("PRE-1", false);
        verificar(servicio.estudiante("EST-1").tieneEstado(Estudiante.SANCIONADO)
                && !servicio.prestatario("PRE-1").estaActivo(), "No se actualizaron los estados");
        servicio.estadoEstudiante("EST-1", Estudiante.SANCIONADO, false);
        servicio.estadoPrestatario("PRE-1", true);

        servicio.prestar("LIB-1", "EST-1", "PRE-1", LocalDate.now().plusDays(2), "Reporte");
        verificar(servicio.librosPrestadosPorPrestatario().size() == 1
                && servicio.librosPrestadosPorPrestatario().get(0).contains("Estructuras de datos"),
                "El reporte global por prestatario no incluye el libro");
    }

    private static void verificar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}

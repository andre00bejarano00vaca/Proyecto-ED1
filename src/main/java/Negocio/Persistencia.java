package Negocio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Persistencia {
    private final Path archivo;

    public Persistencia(Path archivo) { this.archivo = archivo; }

    public SistemaDatos cargar() throws IOException {
        if (!Files.exists(archivo)) return new SistemaDatos();
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(archivo))) {
            Object objeto = entrada.readObject();
            if (!(objeto instanceof SistemaDatos datos)) throw new IOException("Formato de archivo no reconocido");
            datos.normalizarEstructuras();
            return datos;
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IOException("No se pudo reconstruir la información guardada", e);
        }
    }

    public void guardar(SistemaDatos datos) throws IOException {
        Path absoluto = archivo.toAbsolutePath();
        Path directorio = absoluto.getParent();
        if (directorio != null) Files.createDirectories(directorio);
        Path temporal = absoluto.resolveSibling(absoluto.getFileName() + ".tmp");
        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(temporal))) {
            salida.writeObject(datos);
        }
        try {
            Files.move(temporal, absoluto, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException noAtomico) {
            Files.move(temporal, absoluto, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public Path getArchivo() { return archivo.toAbsolutePath(); }
}

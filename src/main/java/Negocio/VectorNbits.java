package Negocio;

import java.io.Serializable;
import java.util.Arrays;

/**
 * Vector de enteros compactados con N bits por posición, basado en el TDA del
 * manual.
 */
public class VectorNbits implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int[] vector;
    private final int cantidad;
    private final int cantidadBits;

    public VectorNbits(int numeroElementos, int bitsPorElemento) {
        if (numeroElementos <= 0) {
            throw new IllegalArgumentException("La cantidad de elementos debe ser positiva");
        }
        if (bitsPorElemento <= 0 || bitsPorElemento > 31) {
            throw new IllegalArgumentException("Los bits por elemento deben estar entre 1 y 31");
        }
        cantidad = numeroElementos;
        cantidadBits = bitsPorElemento;
        vector = new int[(numeroElementos * bitsPorElemento + 31) / 32];
    }

    /**
     * Las posiciones son 1..cantidad, como en la implementación del documento.
     */
    public void insertar(int elemento, int posicion) {
        validarPosicion(posicion);
        long maximo = (1L << cantidadBits) - 1;
        if (elemento < 0 || elemento > maximo) {
            throw new IllegalArgumentException("El valor " + elemento + " no cabe en " + cantidadBits + " bits");
        }
        int inicio = (posicion - 1) * cantidadBits;
        for (int bit = 0; bit < cantidadBits; bit++) {
            int indice = inicio + bit;
            int entero = indice / 32;
            int desplazamiento = indice % 32;
            int mascara = 1 << desplazamiento;
            if (((elemento >>> bit) & 1) == 1) {
                vector[entero] |= mascara;
            } else {
                vector[entero] &= ~mascara;
            }
        }
    }

    public int sacar(int posicion) {
        validarPosicion(posicion);
        int inicio = (posicion - 1) * cantidadBits;
        int resultado = 0;
        for (int bit = 0; bit < cantidadBits; bit++) {
            int indice = inicio + bit;
            int valorBit = (vector[indice / 32] >>> (indice % 32)) & 1;
            resultado |= valorBit << bit;
        }
        return resultado;
    }

    private void validarPosicion(int posicion) {
        if (posicion < 1 || posicion > cantidad) {
            throw new IndexOutOfBoundsException("Posición fuera de rango");
        }
    }

    public int cantidad() {
        return cantidad;
    }

    public int bitsPorElemento() {
        return cantidadBits;
    }

    @Override
    public String toString() {
        int[] valores = new int[cantidad];
        for (int i = 1; i <= cantidad; i++) {
            valores[i - 1] = sacar(i);
        }
        return Arrays.toString(valores);
    }
}

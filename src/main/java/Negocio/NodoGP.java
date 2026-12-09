package Negocio;

import java.io.Serializable;

/**
 * Nodo genérico simplemente enlazado, basado en el TDA NodoGP del manual.
 */
public class NodoGP<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private T dato;
    private NodoGP<T> enlace;

    public NodoGP(T dato) {
        this.dato = dato;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public NodoGP<T> getEnlace() {
        return enlace;
    }

    public void setEnlace(NodoGP<T> enlace) {
        this.enlace = enlace;
    }
}

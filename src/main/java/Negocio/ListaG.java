package Negocio;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista genérica simplemente enlazada y ordenada.
 * Adapta ListaG/NodoGP del manual a las convenciones de Collection de Java.
 */
public class ListaG<T extends Comparable<? super T>> extends AbstractList<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private NodoGP<T> cabeza;
    private int cantidad;

    public int cantidad() { return cantidad; }

    @Override
    public int size() { return cantidad; }

    @Override
    public boolean add(T dato) {
        if (dato == null) throw new IllegalArgumentException("La lista no admite datos nulos");
        NodoGP<T> anterior = null;
        NodoGP<T> actual = cabeza;
        while (actual != null && actual.getDato().compareTo(dato) < 0) {
            anterior = actual;
            actual = actual.getEnlace();
        }
        if (actual != null && actual.getDato().compareTo(dato) == 0) return false;

        NodoGP<T> nuevo = new NodoGP<>(dato);
        nuevo.setEnlace(actual);
        if (anterior == null) cabeza = nuevo;
        else anterior.setEnlace(nuevo);
        cantidad++;
        return true;
    }

    public void insertar(T dato) { add(dato); }

    public T getDato(int posicion) {
        if (posicion < 0 || posicion >= cantidad) throw new IndexOutOfBoundsException("Posición fuera de rango");
        NodoGP<T> actual = cabeza;
        for (int i = 0; i < posicion; i++) actual = actual.getEnlace();
        return actual.getDato();
    }

    @Override
    public T get(int posicion) { return getDato(posicion); }

    @Override
    public boolean contains(Object buscado) {
        for (T dato : this) if (dato.equals(buscado)) return true;
        return false;
    }

    @Override
    public boolean remove(Object buscado) {
        NodoGP<T> anterior = null;
        NodoGP<T> actual = cabeza;
        while (actual != null && !actual.getDato().equals(buscado)) {
            anterior = actual;
            actual = actual.getEnlace();
        }
        if (actual == null) return false;
        if (anterior == null) cabeza = actual.getEnlace();
        else anterior.setEnlace(actual.getEnlace());
        cantidad--;
        return true;
    }

    @Override
    public void clear() {
        cabeza = null;
        cantidad = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private NodoGP<T> actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T dato = actual.getDato();
                actual = actual.getEnlace();
                return dato;
            }
        };
    }
}

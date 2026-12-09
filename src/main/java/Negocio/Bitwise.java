package Negocio;

import java.io.Serializable;

/** TDA para manipular un entero a nivel de bits, basado en la clase Bitwise del manual. */
public class Bitwise implements Serializable {
    private static final long serialVersionUID = 1L;

    private int valor;

    public Bitwise() { this(0); }

    public Bitwise(int valorInicial) { valor = valorInicial; }

    public void setBit1(int posicion) {
        validarPosicion(posicion);
        valor |= 1 << (posicion - 1);
    }

    public void setBit0(int posicion) {
        validarPosicion(posicion);
        valor &= ~(1 << (posicion - 1));
    }

    public int getBit(int posicion) {
        validarPosicion(posicion);
        return (valor >>> (posicion - 1)) & 1;
    }

    // Nombres presentes en el PDF, conservados para reconocer el TDA original.
    public void Setbit1(int posicion) { setBit1(posicion); }
    public void Setbit0(int posicion) { setBit0(posicion); }
    public int Getbit(int posicion) { return getBit(posicion); }

    public void activarMascara(int mascara) { valor |= mascara; }
    public void desactivarMascara(int mascara) { valor &= ~mascara; }
    public boolean tieneAlguno(int mascara) { return (valor & mascara) != 0; }
    public boolean tieneTodos(int mascara) { return (valor & mascara) == mascara; }
    public int getValor() { return valor; }

    private void validarPosicion(int posicion) {
        if (posicion < 1 || posicion > 32)
            throw new IllegalArgumentException("La posición del bit debe estar entre 1 y 32");
    }

    @Override
    public String toString() {
        StringBuilder resultado = new StringBuilder(32);
        for (int posicion = 32; posicion >= 1; posicion--) resultado.append(getBit(posicion));
        return resultado.toString();
    }
}

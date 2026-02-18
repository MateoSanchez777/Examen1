package logica;

public abstract class Pieza implements Interfaz {

    protected int fila;
    protected int columna;

    public Pieza(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    protected boolean esPosicionValida(int fila, int columna) {

        if (fila < 1) {
            return false;
        }

        if (fila > 8) {
            return false;
        }

        if (columna < 1) {
            return false;
        }

        if (columna > 8) {
            return false;
        }

        return true;
    }
}

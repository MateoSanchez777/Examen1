package logica;

public class Torre extends Pieza {

    public Torre(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public int calcularMovimientos(int fila, int columna) {

        int movimientos = 0;

        
        movimientos += 8 - fila;

        
        movimientos += fila - 1;

        
        movimientos += 8 - columna;

        
        movimientos += columna - 1;

        return movimientos;
    }
}

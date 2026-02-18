package logica;

public class Alfil extends Pieza {

    public Alfil(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public int calcularMovimientos(int fila, int columna) {

        int movimientos = 0;

        
        movimientos += Math.min(8 - fila, 8 - columna);

        
        movimientos += Math.min(8 - fila, columna - 1);

        
        movimientos += Math.min(fila - 1, 8 - columna);

        
        movimientos += Math.min(fila - 1, columna - 1);

        return movimientos;
    }
}

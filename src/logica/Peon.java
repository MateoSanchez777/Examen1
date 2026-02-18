package logica;

public class Peon extends Pieza {

    public Peon(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public int calcularMovimientos(int fila, int columna) {

        int movimientos = 0;

        
        if (fila < 8) {
            movimientos++;
        }

        
        if (fila == 2) {
            movimientos++;
        }

        return movimientos;
    }
}


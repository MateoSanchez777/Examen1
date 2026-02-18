package logica;

public class Rey extends Pieza {

    public Rey(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public int calcularMovimientos(int fila, int columna) {

        int movimientos = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                if (i == 0 && j == 0) {
                    continue;
                }

                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;

                if (esPosicionValida(nuevaFila, nuevaColumna)) {
                    movimientos++;
                }
            }
        }

        return movimientos;
    }
}

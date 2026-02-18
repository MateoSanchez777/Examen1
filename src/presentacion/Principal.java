package presentacion;

import logica.Torre;
import logica.Alfil;
import logica.Rey;
import logica.Peon;

public class Principal {

    public Principal() {
        probarPiezas();
    }

    public void probarPiezas() {

        Torre torre = new Torre(4, 4);
        Alfil alfil = new Alfil(4, 4);
        Rey rey = new Rey(4, 4);
        Peon peon = new Peon(2, 4);

        System.out.println("Movimientos Torre: " + torre.calcularMovimientos(4, 4));
        System.out.println("Movimientos Alfil: " + alfil.calcularMovimientos(4, 4));
        System.out.println("Movimientos Rey: " + rey.calcularMovimientos(4, 4));
        System.out.println("Movimientos Peon: " + peon.calcularMovimientos(2, 4));
    }

    public static void main(String[] args) {

        new Principal();
    }
}

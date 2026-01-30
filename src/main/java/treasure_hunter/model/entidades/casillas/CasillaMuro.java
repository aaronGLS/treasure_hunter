package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.entidades.Personaje;

/**
 * Clase que representa una casilla muro, que bloquea el avance del jugador.
 */
public class CasillaMuro extends Casilla {

    /**
     * Constructor para una casilla muro.
     * 
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     */
    public CasillaMuro(int fila, int columna) {
        super(fila, columna, "muro");
    }

    /**
     * Aplica el efecto de muro, indicando que el movimiento es bloqueado.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        // aqui no se hace nada. porqué? porque si... es un muro XD
    }

    /**
     * Devuelve la representación en consola de una casilla muro.
     * 
     * @return "M" que indica muro.
     */
    @Override
    public String mostrar() {
        return "M";
    }
}

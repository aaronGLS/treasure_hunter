package treasure_hunter.model.persistencia;

import treasure_hunter.model.entidades.Mapa;

/**
 * Clase que encapsula el estado de un mapa para su posterior restauración.
 * Guarda una "foto" del estado del Mapa.
 */
public class MementoMapa {
    private Mapa mapa;

    /**
     * Constructor para crear un memento con el estado actual del mapa.
     * 
     * @param mapa Estado actual del mapa.
     */
    public MementoMapa(Mapa mapa) {
        this.mapa = mapa;
    }

    /**
     * Obtiene el estado del mapa.
     * 
     * @return Objeto Mapa.
     */
    public Mapa getMapa() {
        return mapa;
    }
}

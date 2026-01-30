package treasure_hunter.model.persistencia;

import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.Personaje;

/**
 * Clase que encapsula el estado completo del juego para su posterior
 * restauración.
 * Guarda una "foto" del estado del Personaje y del Mapa.
 */
public class MementoJuego {
    private Personaje personaje;
    private Mapa mapa;

    /**
     * Constructor para crear un memento con el estado actual del juego.
     * 
     * @param personaje Estado actual del jugador.
     * @param mapa      Estado actual del mapa.
     */
    public MementoJuego(Personaje personaje, Mapa mapa) {
        this.personaje = personaje;
        this.mapa = mapa;
    }

    /**
     * Obtiene el estado del jugador.
     * 
     * @return Objeto Personaje.
     */
    public Personaje getPersonaje() {
        return personaje;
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

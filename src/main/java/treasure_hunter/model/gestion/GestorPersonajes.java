package treasure_hunter.model.gestion;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.persistencia.GestorPersistencia;

/**
 * Gestor encargado de la creación y manejo de personajes del juego.
 */
public class GestorPersonajes {
    private GestorPersistencia gestorPersistencia;

    /**
     * Constructor del gestor de personajes
     */
    public GestorPersonajes(GestorPersistencia gestorPersistencia) {
        this.gestorPersistencia = gestorPersistencia;
    }

    /**
     * Crea un nuevo personaje con los atributos especificados
     */
    public Personaje crearPersonaje(String nombre) {
        return new Personaje(nombre);
    }

    /**
     * Actualiza la posición del personaje
     */
    public void actualizarPosicion(Personaje personaje, int fila, int columna) {
        personaje.setPosFila(fila);
        personaje.setPosColumna(columna);
    }

    /**
     * Registra el personaje en el historial de partidas
     */
    public void registrarEnHistorial(Personaje personaje) {
        gestorPersistencia.registrarPersonajeEnHistorial(personaje);
    }

    /**
     * Verifica si el personaje ha ganado o perdido la partida
     * 
     * @return true si el juego debe terminar (por victoria o derrota)
     */
    public boolean verificarEstado(Personaje personaje) {
        return personaje.getHaEncontradoTesoro() || personaje.getHp() <= 0;
    }

    /**
     * Obtiene los personajes históricos para reportes
     */
    public Personaje[] obtenerPersonajesHistoricos() {
        return gestorPersistencia.obtenerPersonajesHistorial();
    }
}

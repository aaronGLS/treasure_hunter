package treasure_hunter.model.gestion;

import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.persistencia.GestorPersistencia;
import treasure_hunter.model.persistencia.MementoJuego;

/**
 * Gestor encargado del manejo de partidas: iniciar, guardar, cargar.
 */
public class GestorPartidas {
    private GestorPersistencia gestorPersistencia;
    private String nombrePartidaActual;
    private boolean partidaIniciada;
    private boolean partidaTerminada;
    private boolean victoriaLograda;

    /**
     * Constructor del gestor de partidas
     */
    public GestorPartidas(GestorPersistencia gestorPersistencia) {
        this.gestorPersistencia = gestorPersistencia;
        this.partidaIniciada = false;
        this.partidaTerminada = false;
        this.victoriaLograda = false;
        this.nombrePartidaActual = null;
    }

    /**
     * Verifica si ya existe una partida con el nombre especificado
     */
    public boolean existePartidaConNombre(String nombrePartida) {
        return gestorPersistencia.existePartidaGuardada(nombrePartida);
    }

    /**
     * Verifica si ya existe un personaje con el nombre especificado en alguna
     * partida guardada.
     * 
     * @param nombrePersonaje Nombre del personaje a verificar
     * @return true si ya existe un personaje con ese nombre, false en caso
     *         contrario
     */
    public boolean existePersonajeConNombre(String nombrePersonaje) {
        return gestorPersistencia.existePersonajeConNombre(nombrePersonaje);
    }

    /**
     * Inicia una nueva partida
     */
    public boolean iniciarPartida(String nombrePartida, Personaje personaje, Mapa mapa) {
        try {
            partidaIniciada = true;
            partidaTerminada = false;
            victoriaLograda = false;
            nombrePartidaActual = nombrePartida;
            gestorPersistencia.setArchivoPartidaActual(nombrePartida);
            System.out.println("Partida '" + nombrePartida + "' iniciada con éxito.");
            Casilla casilla = mapa.getMatrizCasillas()[personaje.getPosFila()][personaje.getPosColumna()];
            casilla.aplicarEfecto(personaje);
            return true;
        } catch (Exception e) {
            System.out.println("Error al iniciar la partida: " + e.getMessage());
            return false;
        }
    }

    /**
     * Guarda la partida actual
     */
    public boolean guardarPartida(Personaje personaje, Mapa mapa) {
        if (personaje == null || mapa == null) {
            System.out.println("Error: No hay una partida activa para guardar.");
            return false;
        }

        if (nombrePartidaActual == null || nombrePartidaActual.isEmpty()) {
            System.out.println("Error: No se ha establecido un nombre para la partida.");
            return false;
        }

        try {
            MementoJuego memento = new MementoJuego(personaje, mapa);
            gestorPersistencia.setArchivoPartidaActual(nombrePartidaActual);
            return gestorPersistencia.guardarPartida(memento);
        } catch (Exception e) {
            System.out.println("Error al guardar la partida: " + e.getMessage());
            return false;
        }
    }

    /**
     * Guarda la partida con un nuevo nombre
     */
    public boolean guardarPartidaComo(String nuevoNombre, Personaje personaje, Mapa mapa) {
        if (nuevoNombre == null || nuevoNombre.isEmpty()) {
            System.out.println("Error: El nombre de la partida no puede estar vacío.");
            return false;
        }

        if (!nuevoNombre.equals(nombrePartidaActual) &&
                gestorPersistencia.existePartidaGuardada(nuevoNombre)) {
            System.out.println("Ya existe una partida con el nombre: " + nuevoNombre);
            return false;
        }

        nombrePartidaActual = nuevoNombre;
        gestorPersistencia.setArchivoPartidaActual(nuevoNombre);

        return guardarPartida(personaje, mapa);
    }

    /**
     * Carga una partida guardada
     */
    public MementoJuego cargarPartida(String nombrePartida) {
        try {
            MementoJuego memento = gestorPersistencia.cargarPartida(nombrePartida);
            if (memento != null) {
                this.nombrePartidaActual = nombrePartida;
                partidaIniciada = true;
                partidaTerminada = memento.getPersonaje().getHaEncontradoTesoro();
                victoriaLograda = memento.getPersonaje().getHaEncontradoTesoro();
                System.out.println(
                        "Partida '" + nombrePartida + "' cargada. Bienvenido de nuevo, "
                                + memento.getPersonaje().getNombre());
                return memento;
            } else {
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error al cargar la partida: " + e.getMessage());
            return null;
        }
    }

    /**
     * Obtiene la lista de partidas guardadas
     */
    public String[] listarPartidasGuardadas() {
        return gestorPersistencia.listarPartidasGuardadas();
    }

    /**
     * Actualiza el estado de la partida
     */
    public void actualizarEstado(Personaje personaje, boolean encontroTesoro) {
        if (encontroTesoro & personaje.getHaEncontradoTesoro()) {
            partidaTerminada = true;
            victoriaLograda = true;
            System.out.println("¡Felicidades! Has encontrado el tesoro y ganado el juego.");
            gestorPersistencia.registrarPersonajeEnHistorial(personaje);
        }

        if (personaje.getHp() <= 0) {
            partidaTerminada = true;
            victoriaLograda = false;
            System.out.println("Te has quedado sin puntos de vida. Fin del juego.");
            gestorPersistencia.registrarPersonajeEnHistorial(personaje);
        }
    }

    /**
     * Finaliza la partida actual
     */
    public void finalizarPartida() {
        partidaIniciada = false;
        partidaTerminada = false;
        victoriaLograda = false;
        nombrePartidaActual = null;
    }

    public boolean isPartidaIniciada() {
        return partidaIniciada;
    }

    public boolean isPartidaTerminada() {
        return partidaTerminada;
    }

    public boolean isVictoriaLograda() {
        return victoriaLograda;
    }

    public String getNombrePartidaActual() {
        return nombrePartidaActual;
    }
}

package treasure_hunter.controller.comandos;

import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.view.VistaConsultaPistas;

/**
 * Comando que se encarga de mostrar las pistas obtenidas por el jugador.
 * Implementa el patrón Command para estandarizar su ejecución.
 */
public class VerPistaCommand implements AbstractCommand {

    /**
     * Enumeración de los tipos de pistas que se pueden mostrar
     */
    public enum TipoPista {
        ULTIMA_PISTA,
        TODAS_PISTAS,
    }

    private GestorJuego juego;
    private VistaConsultaPistas vista;
    private TipoPista tipoPista;

    /**
     * Constructor que inicializa el comando con el tipo de pista CONSEJOS por
     * defecto.
     */
    public VerPistaCommand() {
    }

    /**
     * Constructor que inicializa el comando especificando el tipo de pista a
     * mostrar.
     * 
     * @param tipoPista El tipo de pista a mostrar
     */
    public VerPistaCommand(TipoPista tipoPista) {
        this.juego = GestorJuego.getInstancia();
        this.vista = new VistaConsultaPistas();
        this.tipoPista = tipoPista;
    }

    /**
     * Ejecuta la acción de mostrar las pistas según el tipo seleccionado.
     * 
     * @return true si se mostraron las pistas correctamente, false si no hay pistas
     *         disponibles.
     */
    @Override
    public boolean ejecutar() {
        try {
            if (!juego.isPartidaIniciada()) {
                vista.mostrarError("No hay una partida en curso actualmente.");
                return false;
            }

            Personaje personaje = juego.getPersonaje();
            if (personaje == null) {
                vista.mostrarError("No hay personaje en el juego.");
                return false;
            }

            String ultimaPista = personaje.getUltimaPista();
            String[] todasPistas = personaje.getPistas();

            switch (tipoPista) {
                case ULTIMA_PISTA:
                    vista.mostrarTituloUltimaPista();
                    vista.mostrarUltimaPista(ultimaPista);
                    break;

                case TODAS_PISTAS:
                    vista.mostrarTituloHistorialPistas();
                    vista.mostrarHistorialPistas(todasPistas);
                    break;
            }

            return true;

        } catch (Exception e) {
            vista.mostrarError("Error al mostrar las pistas: " + e.getMessage());
            return false;
        }
    }
}

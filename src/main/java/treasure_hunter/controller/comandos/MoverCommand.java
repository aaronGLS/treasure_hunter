package treasure_hunter.controller.comandos;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Comando concreto que encapsula la acción de mover al jugador.
 * Implementa el patrón Command para la operación de movimiento.
 */
public class MoverCommand implements AbstractCommand {

    private String direccion;
    private GestorJuego juego;

    /**
     * Constructor que recibe la dirección del movimiento.
     * 
     * @param direccion Dirección a la que se moverá el personaje ("arriba", "abajo",
     *                  "derecha", "izquierda").
     */
    public MoverCommand(String direccion) {
        this.direccion = direccion;
        this.juego = GestorJuego.getInstancia();
    }

    /**
     * Ejecuta el comando de movimiento traduciendo la dirección a coordenadas
     * y llamando a GestorJuego para actualizar la posición.
     * 
     * @return true si el movimiento fue exitoso, false si fue inválido.
     */
    @Override
    public boolean ejecutar() {
        if (!juego.isPartidaIniciada() || juego.isPartidaTerminada()) {
            DiseñoConsola.printHeader("MOVIMIENTO");
            DiseñoConsola.printWarning("No hay una partida activa o la partida ha terminado.");
            DiseñoConsola.printFooter();
            return false;
        }

        Personaje personaje = juego.getPersonaje();
        if (personaje == null) {
            DiseñoConsola.printHeader("ERROR");
            DiseñoConsola.printError("No hay un personaje en el juego.");
            DiseñoConsola.printFooter();
            return false;
        }

        boolean movimientoExitoso = juego.procesarMovimientoPorDireccion(direccion.toLowerCase());

        if (movimientoExitoso) {
            if (juego.isPartidaTerminada()) {
                if (juego.isVictoriaLograda()) {
                } else {
                    DiseñoConsola.printHeader("DERROTA");
                    DiseñoConsola.printError("Has sido derrotado.");
                    DiseñoConsola.printFooter();
                }
            }
        } else {
            DiseñoConsola.printHeader("MOVIMIENTO INVÁLIDO");
            DiseñoConsola.printError("No puedes moverte hacia " + direccion);
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        }

        return movimientoExitoso;
    }
}

package treasure_hunter.controller.comandos;

import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.view.menus.MenuCargarPartida;

/**
 * Comando que encapsula la acción de cargar una partida guardada.
 * Implementa el patrón Command para la operación de restauración del estado.
 */
public class CargarPartidaCommand implements AbstractCommand {

    private GestorJuego juego;
    private MenuCargarPartida menu;
    private String nombrePartidaSeleccionada;

    /**
     * Constructor por defecto que obtiene la instancia de GestorJuego.
     */
    public CargarPartidaCommand() {
        this.juego = GestorJuego.getInstancia();
        this.menu = new MenuCargarPartida();
    }

    /**
     * Constructor que permite especificar una partida a cargar sin mostrar menú.
     * 
     * @param nombrePartida Nombre de la partida a cargar
     */
    public CargarPartidaCommand(String nombrePartida) {
        this.juego = GestorJuego.getInstancia();
        this.menu = new MenuCargarPartida();
        this.nombrePartidaSeleccionada = nombrePartida;
    }

    /**
     * Ejecuta la acción de cargar una partida previamente guardada.
     * 
     * @return true si la partida se cargó correctamente, false si hubo un error.
     */
    @Override
    public boolean ejecutar() {
        try {
            if (juego.isPartidaIniciada() && !juego.isPartidaTerminada() && nombrePartidaSeleccionada == null) {
                if (!menu.confirmarSobrescribirPartida()) {
                    return false;
                }
            }

            if (nombrePartidaSeleccionada == null) {
                String[] partidas = juego.listarPartidasGuardadas();
                int seleccion = menu.mostrarMenu(partidas);

                if (seleccion == 0) {
                    return false;
                }

                nombrePartidaSeleccionada = partidas[seleccion - 1];
            }

            boolean resultado = juego.cargarPartida(nombrePartidaSeleccionada);

            if (resultado) {
                menu.mostrarMensajeExitoDetallado(
                        nombrePartidaSeleccionada,
                        juego.getPersonaje().getNombre(),
                        juego.getPersonaje().getHp(),
                        juego.getPersonaje().getPosFila(),
                        juego.getPersonaje().getPosColumna());
            } else {
                menu.mostrarMensajeError(nombrePartidaSeleccionada);
            }

            return resultado;

        } catch (Exception e) {
            VistaConsola.mostrarMensajeLinea("Error inesperado al cargar la partida: " + e.getMessage());
            VistaConsola.pausar();
            return false;
        }
    }

    /**
     * Permite establecer externamente el nombre de la partida a cargar.
     * 
     * @param nombrePartida Nombre de la partida a cargar
     */
    public void setNombrePartida(String nombrePartida) {
        this.nombrePartidaSeleccionada = nombrePartida;
    }
}

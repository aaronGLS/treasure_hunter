package treasure_hunter.controller.comandos;

import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.view.menus.MenuGuardarPartida;

/**
 * Comando que encapsula la acción de guardar una partida en curso.
 * Implementa el patrón Command para la operación de guardar partida.
 */
public class GuardarPartidaCommand implements AbstractCommand {

    private GestorJuego juego;
    private MenuGuardarPartida menu;

    /**
     * Constructor por defecto que obtiene la instancia de GestorJuego.
     */
    public GuardarPartidaCommand() {
        this.juego = GestorJuego.getInstancia();
        this.menu = new MenuGuardarPartida();
    }

    /**
     * Verifica si una partida con el nombre indicado ya existe.
     * 
     * @param nombrePartida Nombre de la partida a verificar
     * @return true si la partida existe, false en caso contrario
     */
    private boolean existePartidaGuardada(String nombrePartida) {
        String[] partidas = juego.listarPartidasGuardadas();
        for (String partida : partidas) {
            if (partida.equals(nombrePartida)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Ejecuta la acción de guardar el estado actual del juego.
     * Permite al usuario elegir entre sobrescribir la partida actual o guardar con
     * un nuevo nombre.
     * 
     * @return true si la partida se guardó correctamente, false si hubo un error.
     */
    @Override
    public boolean ejecutar() {
        if (!juego.isPartidaIniciada() || !juego.tienePersonajeCreado() || !juego.tieneMapaCreado()) {
            menu.mostrarMensajeError("No hay una partida activa para guardar");
            return false;
        }

        String nombreActual = juego.getNombrePartidaActual();
        int opcion = menu.mostrarMenu(nombreActual);

        switch (opcion) {
            case 0:
                menu.mostrarMensajeCancelado();
                return false;

            case 1:
                boolean resultado = juego.guardarPartida();
                if (resultado) {
                    menu.mostrarMensajeExito(nombreActual);
                } else {
                    menu.mostrarMensajeError("No se pudo guardar como: " + nombreActual);
                }
                return resultado;

            case 2:
                return guardarComoNuevo();

            default:
                return false;
        }
    }

    /**
     * Proceso para guardar la partida con un nuevo nombre.
     * 
     * @return true si se guardó correctamente, false en caso de error o
     *         cancelación.
     */
    private boolean guardarComoNuevo() {
        String[] partidasGuardadas = juego.listarPartidasGuardadas();
        String nuevoNombre = menu.solicitarNombrePartida(partidasGuardadas);

        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            menu.mostrarMensajeError("Nombre de partida inválido");
            return false;
        }

        if (existePartidaGuardada(nuevoNombre)) {
            boolean confirma = menu.confirmarSobrescritura(nuevoNombre);
            if (!confirma) {
                menu.mostrarMensajeCancelado();
                return false;
            }
        }

        boolean resultado = juego.guardarPartidaComo(nuevoNombre);
        if (resultado) {
            menu.mostrarMensajeExito(nuevoNombre);
        } else {
            menu.mostrarMensajeError("No se pudo guardar como: " + nuevoNombre);
        }
        return resultado;
    }
}

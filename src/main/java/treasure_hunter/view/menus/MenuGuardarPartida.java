package treasure_hunter.view.menus;

import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Menú para guardar partidas.
 * Ofrece opciones para guardar una partida en curso y muestra las partidas
 * existentes.
 */
public class MenuGuardarPartida {

    /**
     * Muestra el menú principal de guardar partida.
     * 
     * @param nombrePartidaActual Nombre de la partida en curso
     * @return int la opción seleccionada (1: Sobrescribir partida actual, 2:
     *         Guardar con nuevo nombre, 0: Cancelar)
     */
    public int mostrarMenu(String nombrePartidaActual) {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("GUARDAR PARTIDA");

        if (nombrePartidaActual != null && !nombrePartidaActual.isEmpty()) {
            DiseñoConsola.printMessage("La partida actual se está jugando como: " + nombrePartidaActual);
            DiseñoConsola.printOption(1, "Sobrescribir partida actual");
            DiseñoConsola.printOption(2, "Guardar con nombre diferente");
            DiseñoConsola.printOption(0, "Cancelar");
        } else {
            return 2;
        }

        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 0, 2);
    }

    /**
     * Muestra las partidas guardadas disponibles y solicita un nombre para guardar
     * la nueva partida.
     * 
     * @param partidasGuardadas Array con los nombres de las partidas guardadas
     * @return String con el nombre elegido para la partida
     */
    public String solicitarNombrePartida(String[] partidasGuardadas) {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("GUARDAR PARTIDA - NUEVO NOMBRE");

        if (partidasGuardadas.length > 0) {
            DiseñoConsola.printMessage("Partidas guardadas existentes:");
            for (String partida : partidasGuardadas) {
                DiseñoConsola.printBullet(partida);
            }
        } else {
            VistaConsola.mostrarMensajeLinea("No hay partidas guardadas.");
        }

        VistaConsola.mostrarMensajeLinea("\nIntroduzca un nombre para guardar la partida:");
        DiseñoConsola.printFooter();

        return VistaConsola.leerCadena();
    }

    /**
     * Solicita confirmación para sobrescribir una partida existente.
     * 
     * @param nombrePartida Nombre de la partida a sobrescribir
     * @return boolean true si el usuario confirma la sobrescritura
     */
    public boolean confirmarSobrescritura(String nombrePartida) {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("CONFIRMAR SOBRESCRITURA");
        DiseñoConsola.printWarning("Ya existe una partida con el nombre: " + nombrePartida);
        DiseñoConsola.printMessage("¿Desea sobrescribirla? (S/N)");
        DiseñoConsola.printFooter();

        String respuesta = VistaConsola.leerCadena().toUpperCase();
        return respuesta.equals("S");
    }

    /**
     * Muestra un mensaje de éxito al guardar una partida.
     * 
     * @param nombrePartida Nombre de la partida guardada
     */
    public void mostrarMensajeExito(String nombrePartida) {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("PARTIDA GUARDADA");
        DiseñoConsola.printSuccess("La partida ha sido guardada exitosamente como: " + nombrePartida);
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra un mensaje de error al intentar guardar una partida.
     * 
     * @param mensaje Mensaje de error a mostrar
     */
    public void mostrarMensajeError(String mensaje) {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("ERROR AL GUARDAR");
        DiseñoConsola.printError(mensaje);
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra un mensaje indicando que la operación ha sido cancelada.
     */
    public void mostrarMensajeCancelado() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("OPERACIÓN CANCELADA");
        DiseñoConsola.printMessage("Se ha cancelado el guardado de la partida.");
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }
}

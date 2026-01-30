package treasure_hunter.view.menus;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Menú para cargar partidas guardadas.
 * Se encarga solo de la interfaz de usuario para la selección de partidas.
 */
public class MenuCargarPartida {

    /**
     * Constructor que inicializa los componentes necesarios.
     */
    public MenuCargarPartida() {
    }

    /**
     * Muestra el menú de carga de partidas con una interfaz mejorada.
     * 
     * @param partidas Lista de nombres de partidas disponibles para cargar
     * @return El índice de la partida seleccionada (0 para cancelar)
     */
    public int mostrarMenu(String[] partidas) {
        DiseñoConsola.clearScreen();
        DiseñoConsola.setWidth(60);
        DiseñoConsola.printHeader("CARGAR PARTIDA");

        if (partidas == null || partidas.length == 0) {
            DiseñoConsola.printWarning("No hay partidas guardadas disponibles.");
            DiseñoConsola.printFooter();
            DiseñoConsola.pause();
            return 0;
        }

        DiseñoConsola.printSubHeader("PARTIDAS DISPONIBLES");

        for (int i = 0; i < partidas.length; i++) {
            DiseñoConsola.printOption(i + 1, partidas[i]);
        }

        DiseñoConsola.printFooter();

        int opcion = VistaConsola.leerEnteroEnRango("Ingrese el numero de la partida a cargar (o 0 para cancelar):", 0,
                partidas.length);
        return opcion;
    }

    /**
     * Confirma con el usuario si desea continuar cuando hay una partida en curso.
     * 
     * @return true si el usuario confirma, false en caso contrario
     */
    public boolean confirmarSobrescribirPartida() {
        DiseñoConsola.printWarning("Hay una partida en curso. Cargar otra partida descartara el progreso no guardado.");
        DiseñoConsola.printMessage("¿Desea continuar? (S/N)");
        String respuesta = VistaConsola.leerCadena().toUpperCase();

        if (!respuesta.equals("S")) {
            DiseñoConsola.printMessage("Operacion cancelada.");
            return false;
        }
        return true;
    }

    /**
     * Muestra un mensaje de éxito tras cargar la partida y muestra información
     * básica.
     * 
     * @param nombrePartida   Nombre de la partida cargada
     * @param nombrePersonaje Nombre del personaje
     * @param hp              Puntos de vida del personaje
     * @param posicionFila    Posición fila del personaje
     * @param posicionColumna Posición columna del personaje
     */
    public void mostrarMensajeExitoDetallado(String nombrePartida, String nombrePersonaje, int hp, int posicionFila,
            int posicionColumna) {
        DiseñoConsola.printSubHeader("\nCARGANDO PARTIDA");
        DiseñoConsola.printSuccess("Partida '" + nombrePartida + "' cargada exitosamente.");
        DiseñoConsola.printMessage("Jugador: " + nombrePersonaje);
        DiseñoConsola.printTwoColumnLine("Vida: " + hp, "Posicion: [" + posicionFila + ", " + posicionColumna + "]");
        DiseñoConsola.printFooter();
        DiseñoConsola.pause();
    }

    /**
     * Muestra un mensaje de éxito tras cargar la partida.
     */
    public void mostrarMensajeExito() {
        VistaConsola.mostrarMensajeLinea("Partida cargada con éxito.");
    }

    /**
     * Muestra un mensaje de error al cargar la partida.
     * 
     * @param nombrePartida Nombre de la partida que se intentó cargar
     */
    public void mostrarMensajeError(String nombrePartida) {
        DiseñoConsola.printSubHeader("ERROR");
        DiseñoConsola.printError("No se pudo cargar la partida '" + nombrePartida + "'.");
        DiseñoConsola.printMessage("Verifique que el archivo de partida exista y no esté corrupto.");
        DiseñoConsola.printFooter();
        DiseñoConsola.pause();
    }

    /**
     * Muestra un mensaje de error al cargar la partida.
     */
    public void mostrarMensajeError() {
        VistaConsola.mostrarMensajeLinea("Error al cargar la partida.");
        VistaConsola.pausar();
    }
}

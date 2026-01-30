package treasure_hunter.view.menus;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Menú para iniciar una partida con un mapa predefinido.
 */
public class MenuMapaPredefinido {

    /**
     * Constructor que inicializa los componentes necesarios.
     */
    public MenuMapaPredefinido() {
    }

    /**
     * Muestra el menú de selección de mapas predefinidos
     */
    public void mostrarMenu() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("NUEVA PARTIDA CON MAPA PREDEFINIDO");
    }

    /**
     * Muestra los mapas disponibles y permite al usuario seleccionar uno.
     * 
     * @param mapasDisponibles array con los nombres de los mapas disponibles
     * @return int con el índice del mapa seleccionado o -1 si no hay mapas
     *         disponibles
     */
    public int seleccionarMapa(String[] mapasDisponibles) {
        if (mapasDisponibles.length == 0) {
            DiseñoConsola.printError("No hay mapas predefinidos disponibles.");
            return -1;
        }

        DiseñoConsola.printSubHeader("Mapas disponibles");
        
        for (int i = 0; i < mapasDisponibles.length; i++) {
            DiseñoConsola.printOption(i + 1, mapasDisponibles[i]);
        }
        
        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Seleccione un mapa(0 para cancelar): ", 0, mapasDisponibles.length);
    }

    /**
     * Solicita y devuelve los datos del personaje.
     * 
     * @return String[] array con {nombre, hp, mp, ataque, defensa}
     */
    public String obtenerDatosPersonaje() {
        DiseñoConsola.printHeader("Creación de personaje");
        DiseñoConsola.printMessage("Ingrese los datos de su personaje:");
        DiseñoConsola.printFooter();
        
        VistaConsola.mostrarMensaje("Nombre del personaje: ");
        String nombre = VistaConsola.leerNombres();

        return nombre;
    }

    /**
     * Solicita y devuelve el nombre para guardar la partida.
     * 
     * @return String con el nombre de la partida
     */
    public String obtenerNombrePartida() {
        DiseñoConsola.printMessage("Nombre para guardar la partida:");
        VistaConsola.mostrarMensaje("> ");
        return VistaConsola.leerNombres();
    }

    /**
     * Muestra mensaje de éxito al iniciar partida.
     */
    public void mostrarMensajeExito() {
        DiseñoConsola.printSuccess("¡Partida iniciada con mapa predefinido! Buena suerte en tu búsqueda del tesoro.");
        DiseñoConsola.pause();
    }

    /**
     * Muestra mensaje de error al iniciar partida.
     */
    public void mostrarMensajeError() {
        DiseñoConsola.printError("No se pudo iniciar la partida. Intente con otro nombre.");
        DiseñoConsola.pause();
    }
}

package treasure_hunter.view.menus;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa el menú principal de opciones del juego.
 * Muestra en consola las opciones disponibles.
 */
public class MenuPrincipal {
    /**
     * Constructor vacío.
     */
    public MenuPrincipal() {
    }

    /**
     * Imprime en consola el menú principal con las opciones disponibles.
     */
    public int mostrarMenu() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("MENÚ PRINCIPAL");
        DiseñoConsola.printOption(1, "Nueva partida con mapa guardado");
        DiseñoConsola.printOption(2, "Cargar Partida");
        DiseñoConsola.printOption(3, "Ver Reportes");
        DiseñoConsola.printOption(4, "Diseñar Mapa");
        DiseñoConsola.printOption(5, "Editar Mapa");    
        DiseñoConsola.printOption(6, "Salir");
        DiseñoConsola.printFooter();

        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 1, 6);
    }
}

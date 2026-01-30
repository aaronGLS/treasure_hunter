package treasure_hunter.view.menus;

import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Menú para mostrar los diferentes tipos de reportes.
 */
public class MenuReportes {

    /**
     * Constructor que inicializa los componentes necesarios.
     */
    public MenuReportes() {
    }

    /**
     * Muestra el menú de reportes y devuelve la opción seleccionada.
     * 
     * @return int la opción seleccionada (1-4)
     */
    public int mostrarMenu() {
        DiseñoConsola.printHeader("Reportes");
        DiseñoConsola.printOption(1, "Reporte por movimientos");
        DiseñoConsola.printOption(2, "Reporte por batallas ganadas");
        DiseñoConsola.printOption(3, "Reporte de derrotas");
        DiseñoConsola.printOption(4, "Volver al menú principal", true);
        DiseñoConsola.printFooter();

        return VistaConsola.leerEnteroEnRango("Seleccione un reporte: ", 1, 4);
    }
}

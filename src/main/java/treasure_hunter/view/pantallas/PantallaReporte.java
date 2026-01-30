package treasure_hunter.view.pantallas;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase que se encarga de mostrar los reportes generados por el sistema.
 * Presenta en consola la información organizada siguiendo el patrón de diseño
 * visual del resto del sistema, utilizando los componentes de DiseñoConsola.
 */
public class PantallaReporte {

    /**
     * Constructor de la clase PantallaReporte.
     */
    public PantallaReporte() {
    }

    /**
     * Muestra el encabezado del reporte con el título y descripción.
     * 
     * @param tituloReporte     Título principal del reporte.
     * @param descripcionReporte Descripción breve del criterio de ordenamiento.
     */
    public void mostrarEncabezadoReporte(String tituloReporte, String descripcionReporte) {
        VistaConsola.limpiarPantalla();
        DiseñoConsola.printHeader(tituloReporte);
        DiseñoConsola.printMessage(descripcionReporte, DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printDivider();
    }

    /**
     * Muestra el resumen estadístico al inicio del reporte.
     * 
     * @param totalPersonajes       Cantidad total de personajes en el reporte.
     * @param promedioMovimientos   Promedio de movimientos realizados.
     * @param totalBatallasGanadas  Total de batallas ganadas entre todos.
     * @param totalDerrotas         Total de batallas perdidas entre todos.
     */
    public void mostrarResumenEstadistico(int totalPersonajes, double promedioMovimientos,
            int totalBatallasGanadas, int totalDerrotas) {
        DiseñoConsola.printSubHeader("RESUMEN ESTADISTICO");
        DiseñoConsola.printTwoColumnLine(
                "Total personajes: " + totalPersonajes,
                "Prom. movimientos: " + String.format("%.1f", promedioMovimientos));
        DiseñoConsola.printTwoColumnLine(
                "Total victorias: " + totalBatallasGanadas,
                "Total derrotas: " + totalDerrotas);
        DiseñoConsola.printDivider();
    }

    /**
     * Muestra el encabezado de la sección de detalle de personajes.
     */
    public void mostrarEncabezadoDetalle() {
        DiseñoConsola.printSubHeader("DETALLE DE PERSONAJES");
    }

    /**
     * Muestra la información de un personaje en formato de ficha/tarjeta.
     * 
     * @param posicion  Posición del personaje en el ranking (1, 2, 3...).
     * @param personaje Personaje a mostrar.
     */
    public void mostrarFichaPersonaje(int posicion, Personaje personaje) {
        // Encabezado de la ficha con posición y nombre
        String nombreFormateado = "#" + posicion + " - " + personaje.getNombre();
        // Nota: NO incrustar secuencias ANSI dentro del texto. DiseñoConsola calcula
        // el padding usando text.length(), y los ANSI rompen el alineado de bordes.
        DiseñoConsola.printMessage(nombreFormateado, DiseñoConsola.ANSI_DORADO);

        // Fila 1: Movimientos y Combates
        DiseñoConsola.printTwoColumnLine(
                "Movimientos: " + personaje.getMovimientos(),
                "Combates: " + personaje.getCombatesRealizados());

        // Fila 2: Batallas ganadas y perdidas
        DiseñoConsola.printTwoColumnLine(
                "Victorias: " + personaje.getBatallasGanadas(),
                "Derrotas: " + personaje.getBatallasPerdidas());

        // Fila 3: Veces huido y tasa de victoria
        int combatesTotales = personaje.getCombatesRealizados();
        String tasaVictoria = (combatesTotales > 0)
                ? String.format("%.1f%%", (personaje.getBatallasGanadas() * 100.0 / combatesTotales))
                : "N/A";

        DiseñoConsola.printTwoColumnLine(
                "Veces huido: " + personaje.getVecesHuido(),
                "Tasa victoria: " + tasaVictoria);

        // Separador entre fichas
        DiseñoConsola.printDivider();
    }

    /**
     * Muestra un mensaje cuando no hay datos para mostrar en el reporte.
     * 
     * @param tipoReporte Tipo de reporte para personalizar el mensaje.
     */
    public void mostrarMensajeSinDatos(String tipoReporte) {
        DiseñoConsola.printWarning("No hay personajes para mostrar en este reporte.");
        
        if (tipoReporte.contains("MOVIMIENTOS") || tipoReporte.contains("BATALLAS GANADAS")) {
            DiseñoConsola.printMessage("Este reporte muestra solo personajes que han encontrado el tesoro.");
            DiseñoConsola.printMessage("Completa partidas encontrando el tesoro para ver datos aqui.");
        } else if (tipoReporte.contains("DERROTAS")) {
            DiseñoConsola.printMessage("Este reporte muestra personajes que no encontraron el tesoro.");
            DiseñoConsola.printMessage("Actualmente no hay personajes derrotados registrados.");
        }
        
        DiseñoConsola.printDivider();
    }

    /**
     * Muestra el pie del reporte.
     */
    public void mostrarPieReporte() {
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra información adicional sobre el criterio de ordenamiento.
     * 
     * @param criterio Descripción del criterio usado para ordenar.
     */
    public void mostrarCriterioOrdenamiento(String criterio) {
        // Evitar ANSI embebido para no desalinear el borde.
        DiseñoConsola.printMessage("Ordenado por: " + criterio, DiseñoConsola.TextAlign.CENTER);
    }

    /**
     * Método legacy para compatibilidad con el código existente.
     * Muestra el reporte recibido en forma estructurada.
     * 
     * @param reporte Cadena que contiene el reporte a mostrar.
     * @deprecated Usar los nuevos métodos modulares para mejor presentación.
     */
    @Deprecated
    public void mostrarReporte(String reporte) {
        VistaConsola.limpiarPantalla();

        DiseñoConsola.printHeader("REPORTE");
        DiseñoConsola.printMessage(reporte);
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra un mensaje de éxito al final del reporte.
     * 
     * @param mensaje Mensaje de éxito a mostrar.
     */
    public void mostrarMensajeExito(String mensaje) {
        DiseñoConsola.printSuccess(mensaje);
    }

    /**
     * Muestra un separador visual entre secciones.
     */
    public void mostrarSeparador() {
        DiseñoConsola.printDivider();
    }
}

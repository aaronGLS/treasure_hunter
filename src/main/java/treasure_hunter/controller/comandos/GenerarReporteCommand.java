package treasure_hunter.controller.comandos;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.reportes.ReporteJuego;
import treasure_hunter.view.pantallas.PantallaReporte;

/**
 * Comando que se encarga de generar y mostrar los distintos reportes del juego.
 * Implementa el patrón Command para estandarizar su ejecución.
 * Utiliza los componentes visuales mejorados de PantallaReporte para
 * presentar la información de manera consistente con el resto del sistema.
 */
public class GenerarReporteCommand implements AbstractCommand {

    /**
     * Enumeración de los tipos de reportes disponibles.
     */
    public enum TipoReporte {
        POR_MOVIMIENTOS,
        POR_BATALLAS_GANADAS,
        DE_DERROTAS
    }

    private TipoReporte tipoReporte;
    private ReporteJuego reporteJuego;
    private PantallaReporte pantallaReporte;

    /**
     * Constructor que inicializa el comando con el tipo de reporte a generar.
     * 
     * @param tipoReporte El tipo de reporte que se desea generar.
     */
    public GenerarReporteCommand(TipoReporte tipoReporte) {
        this.tipoReporte = tipoReporte;
        this.reporteJuego = new ReporteJuego();
        this.pantallaReporte = new PantallaReporte();
    }

    /**
     * Ejecuta la acción de generar y visualizar un reporte según el tipo
     * especificado.
     * Utiliza el nuevo diseño visual con componentes de DiseñoConsola.
     * 
     * @return true si el reporte se generó y mostró correctamente, false en caso
     *         contrario.
     */
    @Override
    public boolean ejecutar() {
        try {
            GestorJuego juego = GestorJuego.getInstancia();

            // Obtener todos los personajes históricos
            Personaje[] todosPersonajes = juego.obtenerPersonajesHistoricos();

            if (todosPersonajes == null) {
                todosPersonajes = new Personaje[0];
            }

            // Convertir el tipo de reporte al enum de ReporteJuego
            ReporteJuego.TipoReporte tipoReporteInterno = convertirTipoReporte(tipoReporte);

            // Obtener personajes filtrados y ordenados según el tipo de reporte
            Personaje[] personajesFiltrados = reporteJuego.obtenerPersonajesFiltradosOrdenados(
                    todosPersonajes, tipoReporteInterno);

            // Obtener título y descripción del reporte
            String titulo = reporteJuego.obtenerTituloReporte(tipoReporteInterno);
            String descripcion = reporteJuego.obtenerDescripcionReporte(tipoReporteInterno);

            // Mostrar encabezado del reporte
            pantallaReporte.mostrarEncabezadoReporte(titulo, descripcion);

            // Verificar si hay datos para mostrar
            if (personajesFiltrados.length == 0) {
                pantallaReporte.mostrarMensajeSinDatos(titulo);
                pantallaReporte.mostrarPieReporte();
                return true;
            }

            // Calcular estadísticas de resumen
            double promedioMovimientos = reporteJuego.calcularPromedioMovimientos(personajesFiltrados);
            int totalBatallasGanadas = reporteJuego.calcularTotalBatallasGanadas(personajesFiltrados);
            int totalDerrotas = reporteJuego.calcularTotalBatallasPerdidas(personajesFiltrados);

            // Mostrar resumen estadístico
            pantallaReporte.mostrarResumenEstadistico(
                    personajesFiltrados.length,
                    promedioMovimientos,
                    totalBatallasGanadas,
                    totalDerrotas);

            // Mostrar encabezado de la sección de detalle
            pantallaReporte.mostrarEncabezadoDetalle();

            // Mostrar cada personaje en formato de ficha
            for (int i = 0; i < personajesFiltrados.length; i++) {
                pantallaReporte.mostrarFichaPersonaje(i + 1, personajesFiltrados[i]);
            }

            // Mostrar pie del reporte
            pantallaReporte.mostrarPieReporte();

            return true;

        } catch (Exception e) {
            System.out.println("Error al generar el reporte: " + e.getMessage());
            return false;
        }
    }

    /**
     * Convierte el tipo de reporte del comando al tipo de reporte interno de
     * ReporteJuego.
     * 
     * @param tipo Tipo de reporte del comando.
     * @return Tipo de reporte equivalente en ReporteJuego.
     */
    private ReporteJuego.TipoReporte convertirTipoReporte(TipoReporte tipo) {
        switch (tipo) {
            case POR_MOVIMIENTOS:
                return ReporteJuego.TipoReporte.POR_MOVIMIENTOS;
            case POR_BATALLAS_GANADAS:
                return ReporteJuego.TipoReporte.POR_BATALLAS_GANADAS;
            case DE_DERROTAS:
                return ReporteJuego.TipoReporte.DE_DERROTAS;
            default:
                return ReporteJuego.TipoReporte.POR_MOVIMIENTOS;
        }
    }
}

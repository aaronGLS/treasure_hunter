package treasure_hunter.model.gestion;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.reportes.ReporteJuego;

/**
 * Gestor encargado de la generación de reportes del juego.
 */
public class GestorReportes {
    private ReporteJuego reporteJuego;
    
    /**
     * Constructor del gestor de reportes
     */
    public GestorReportes() {
        this.reporteJuego = new ReporteJuego();
    }
    
    /**
     * Genera el reporte de personajes ordenados por movimientos
     */
    public String generarReportePorMovimientos(Personaje[] personajes) {
        return reporteJuego.generarReportePorMovimientos(personajes);
    }
    
    /**
     * Genera el reporte de personajes ordenados por batallas ganadas
     */
    public String generarReportePorBatallasGanadas(Personaje[] personajes) {
        return reporteJuego.generarReportePorBatallasGanadas(personajes);
    }
    
    /**
     * Genera el reporte de personajes que han perdido
     */
    public String generarReporteDeDerrotas(Personaje[] personajes) {
        return reporteJuego.generarReporteDeDerrotas(personajes);
    }
    
    /**
     * Obtiene la referencia al generador de reportes
     */
    public ReporteJuego getReporteJuego() {
        return reporteJuego;
    }
}

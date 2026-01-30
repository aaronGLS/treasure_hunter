package treasure_hunter.model.fabrica;

import treasure_hunter.model.entidades.casillas.*;
import treasure_hunter.model.util.VistaConsola;

/**
 * Implementación de la fábrica de casillas optimizada para persistencia.
 * Crea casillas utilizando datos proporcionados sin solicitar entrada al
 * usuario.
 * Esta clase está diseñada específicamente para ser utilizada durante
 * los procesos de deserialización de mapas.
 */
public class FabricaCasillaPersistencia implements IFabricaCasilla {

    /**
     * Crea una casilla a partir del tipo especificado sin solicitar entrada al
     * usuario.
     *
     * @param tipo    Tipo de casilla
     * @param fila    Fila en el mapa
     * @param columna Columna en el mapa
     * @return Instancia de Casilla configurada según el tipo
     */
    @Override
    public Casilla crearCasilla(String tipo, int fila, int columna) {
        if (tipo == null) {
            VistaConsola.mostrarMensajeLinea("Error: El tipo de casilla no puede ser nulo durante la deserialización.");
            return new CasillaNormal(fila, columna);
        }

        switch (tipo.toLowerCase()) {
            case "normal":
                return crearCasillaNormal(fila, columna);
            case "trampa":
                return new CasillaTrampa(fila, columna, 0, "Hp");
            case "pista":
                return new CasillaPista(fila, columna, CasillaPista.TipoPista.DISTANCIA, "");
            case "teletransporte":
                return new CasillaTeletransporte(fila, columna, false, 0, 0);
            case "muro":
                return crearCasillaMuro(fila, columna);
            case "energia":
                return new CasillaEnergia(fila, columna, 0, "Hp");
            case "enemigos":
                return new CasillaEnemigos(fila, columna, true, 0, 0);
            case "tesoro":
                return crearCasillaTesoro(fila, columna);
            default:
                VistaConsola.mostrarMensajeLinea("Error: Tipo de casilla '" + tipo + "' no reconocido durante la deserialización.");
                return new CasillaNormal(fila, columna);
        }
    }

    /**
     * Crea una casilla normal.
     */
    @Override
    public Casilla crearCasillaNormal(int fila, int columna) {
        return new CasillaNormal(fila, columna);
    }

    /**
     * Crea una casilla de tipo muro.
     */
    @Override
    public Casilla crearCasillaMuro(int fila, int columna) {
        return new CasillaMuro(fila, columna);
    }

    /**
     * Crea una casilla de tipo tesoro.
     */
    @Override
    public Casilla crearCasillaTesoro(int fila, int columna) {
        return new CasillaTesoro(fila, columna);
    }

    /**
     * Crea una casilla de tipo trampa con valores específicos.
     */
    public CasillaTrampa crearCasillaTrampa(int fila, int columna, int daño, String tipoPenalizacion) {
        return new CasillaTrampa(fila, columna, daño, tipoPenalizacion);
    }

    /**
     * Crea una casilla de tipo pista con un mensaje específico.
     * Mantiene compatibilidad con la versión anterior.
     */
    public CasillaPista crearCasillaPista(int fila, int columna, String mensaje) {
        return new CasillaPista(fila, columna, CasillaPista.TipoPista.DISTANCIA, mensaje);
    }
    
    /**
     * Crea una casilla de tipo pista con tipo y valor específicos.
     * 
     * @param fila       Fila en el mapa.
     * @param columna    Columna en el mapa.
     * @param tipoPista  Tipo de pista (DISTANCIA o DIRECCION).
     * @param valorPista Valor específico de la pista.
     * @return Nueva instancia de CasillaPista.
     */
    public CasillaPista crearCasillaPista(int fila, int columna, CasillaPista.TipoPista tipoPista, String valorPista) {
        return new CasillaPista(fila, columna, tipoPista, valorPista);
    }

    /**
     * Crea una casilla de tipo energía con valores específicos.
     */
    public CasillaEnergia crearCasillaEnergia(int fila, int columna, int cantidadRecuperacion, String tipoEnergia) {
        return new CasillaEnergia(fila, columna, cantidadRecuperacion, tipoEnergia);
    }

    /**
     * Crea una casilla de tipo enemigos con reubicación.
     */
    public CasillaEnemigos crearCasillaEnemigosReubicacion(int fila, int columna, boolean permiteHuida,
            int destinoFila, int destinoColumna) {
        return new CasillaEnemigos(fila, columna, permiteHuida, destinoFila, destinoColumna);
    }

    /**
     * Crea una casilla de tipo enemigos con penalización.
     */
    public CasillaEnemigos crearCasillaEnemigosPenalizacion(int fila, int columna, boolean permiteHuida,
            int penalizacion, String tipoPenalizacion, boolean esPorcentaje) {
        return new CasillaEnemigos(fila, columna, permiteHuida, penalizacion, tipoPenalizacion, esPorcentaje);
    }

    /**
     * Crea una casilla de tipo teletransporte.
     */
    public CasillaTeletransporte crearCasillaTeletransporte(int fila, int columna, boolean aleatorio,
            int destinoFila, int destinoColumna) {
        return new CasillaTeletransporte(fila, columna, aleatorio, destinoFila, destinoColumna);
    }
}

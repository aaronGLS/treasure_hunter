package treasure_hunter.model.gestion;

import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.util.ConstantesJuego;

/**
 * Gestor encargado de procesar los movimientos del jugador en el mapa.
 */
public class GestorMovimientos {

    /**
     * Constructor del gestor de movimientos
     */
    public GestorMovimientos() {
    }

    /**
     * Procesa el movimiento del jugador en base a una dirección textual
     * 
     * @param mapa      Mapa del juego
     * @param personaje Personaje a mover
     * @param direccion Dirección textual
     * @return true si el movimiento se realizó con éxito
     */
    public boolean procesarMovimientoPorDireccion(Mapa mapa, Personaje personaje, String direccion) {
        String entrada = direccion.toLowerCase();

        int filaActual = personaje.getPosFila();
        int columnaActual = personaje.getPosColumna();
        int nuevaFila = filaActual;
        int nuevaColumna = columnaActual;

        switch (entrada) {
            case ConstantesJuego.DIRECCION_ARRIBA:
                nuevaFila--;
                break;
            case ConstantesJuego.DIRECCION_ABAJO:
                nuevaFila++;
                break;
            case ConstantesJuego.DIRECCION_DERECHA:
                nuevaColumna++;
                break;
            case ConstantesJuego.DIRECCION_IZQUIERDA:
                nuevaColumna--;
                break;
            default:
                return false;
        }

        return procesarMovimiento(mapa, personaje, nuevaFila, nuevaColumna);
    }

    /**
     * Procesa el movimiento del jugador hacia una posición destino
     */
    public boolean procesarMovimiento(Mapa mapa, Personaje personaje, int nuevaFila, int nuevaColumna) {
        boolean movimientoValido = mapa.moverJugador(personaje, nuevaFila, nuevaColumna);

        if (movimientoValido) {
            Casilla casilla = mapa.getMatrizCasillas()[nuevaFila][nuevaColumna];
            casilla.aplicarEfecto(personaje);

            if (nuevaFila == mapa.getTesoroFila() && nuevaColumna == mapa.getTesoroColumna()) {
                personaje.setHaEncontradoTesoro(true);
            }
        }

        return movimientoValido;
    }

    /**
     * Obtiene el símbolo gráfico correspondiente a una dirección.
     * 
     * @param direccion Dirección como texto
     * @return Emoji de flecha correspondiente
     */
    public String obtenerSimboloDireccion(String direccion) {
        switch (direccion.toLowerCase()) {
            case ConstantesJuego.DIRECCION_ARRIBA:
                return ConstantesJuego.FLECHA_ARRIBA;
            case ConstantesJuego.DIRECCION_ABAJO:
                return ConstantesJuego.FLECHA_ABAJO;
            case ConstantesJuego.DIRECCION_DERECHA:
                return ConstantesJuego.FLECHA_DERECHA;
            case ConstantesJuego.DIRECCION_IZQUIERDA:
                return ConstantesJuego.FLECHA_IZQUIERDA;
            default:
                return ConstantesJuego.FLECHA_DESCONOCIDA;
        }
    }

    /**
     * Verifica si el personaje se encuentra en la posición del tesoro
     */
    public boolean verificarTesoro(Mapa mapa, Personaje personaje) {
        boolean encontroTesoro = personaje.getPosFila() == mapa.getTesoroFila() &&
                personaje.getPosColumna() == mapa.getTesoroColumna();

        return encontroTesoro || personaje.getHaEncontradoTesoro();
    }
}

package treasure_hunter.model.util;

/**
 * Clase que centraliza las constantes utilizadas en el juego.
 * Esto permite tener un único punto de verdad para valores clave.
 */
public class ConstantesJuego {
    
    // Direcciones de movimiento
    public static final String DIRECCION_ARRIBA = "arriba";
    public static final String DIRECCION_ABAJO = "abajo";
    public static final String DIRECCION_DERECHA = "derecha";
    public static final String DIRECCION_IZQUIERDA = "izquierda";
    
    // Símbolos para representar direcciones
    public static final String FLECHA_ARRIBA = "⬆️";
    public static final String FLECHA_ABAJO = "⬇️";
    public static final String FLECHA_DERECHA = "➡️";
    public static final String FLECHA_IZQUIERDA = "⬅️";
    public static final String FLECHA_DESCONOCIDA = "❓";
    
    // Tipos de casillas
    public static final String CASILLA_NORMAL = "normal";
    public static final String CASILLA_MURO = "muro";
    public static final String CASILLA_TRAMPA = "trampa";
    public static final String CASILLA_PORTAL = "teletransporte";
    public static final String CASILLA_INICIO = "enemigos";
    public static final String CASILLA_FINAL = "energia";
    public static final String CASILLA_VACIA = "pista";
    public static final String CASILLA_TESORO = "tesoro";
    
    private ConstantesJuego() {
    }
}

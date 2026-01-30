package treasure_hunter.model.entidades;

import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.entidades.casillas.CasillaMuro;
import treasure_hunter.model.entidades.casillas.CasillaPista;
import treasure_hunter.model.fabrica.FabricaCasilla;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase que representa el tablero de juego.
 * Contiene una matriz de casillas, dimensiones y posiciones clave (inicio del
 * jugador y tesoro).
 */
public class Mapa {
    private int filas;
    private int columnas;
    private Casilla[][] matrizCasillas;
    private int posInicialFila;
    private int posInicialColumna;
    private int tesoroFila;
    private int tesoroColumna;

    /**
     * Constructor para crear un mapa con dimensiones y posiciones definidas.
     * Se añaden validaciones para garantizar que las dimensiones sean válidas y que
     * las posiciones del jugador y del tesoro estén dentro de los límites.
     *
     * @param filas             Número de filas (debe ser mayor que cero).
     * @param columnas          Número de columnas (debe ser mayor que cero).
     * @param posInicialFila    Fila inicial del jugador (dentro del rango de
     *                          filas).
     * @param posInicialColumna Columna inicial del jugador (dentro del rango de
     *                          columnas).
     * @param tesoroFila        Fila donde se ubica el tesoro (dentro del rango de
     *                          filas).
     * @param tesoroColumna     Columna donde se ubica el tesoro (dentro del rango
     *                          de columnas).
     */
    public Mapa(int filas, int columnas, int posInicialFila, int posInicialColumna, int tesoroFila, int tesoroColumna) {
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("Las dimensiones del mapa deben ser mayores que cero.");
        }
        if (posInicialFila < 0 || posInicialFila >= filas || posInicialColumna < 0 || posInicialColumna >= columnas) {
            throw new IllegalArgumentException("La posición inicial del jugador está fuera de los límites del mapa.");
        }
        if (tesoroFila < 0 || tesoroFila >= filas || tesoroColumna < 0 || tesoroColumna >= columnas) {
            throw new IllegalArgumentException("La posición del tesoro está fuera de los límites del mapa.");
        }
        this.filas = filas;
        this.columnas = columnas;
        this.posInicialFila = posInicialFila;
        this.posInicialColumna = posInicialColumna;
        this.tesoroFila = tesoroFila;
        this.tesoroColumna = tesoroColumna;
        this.matrizCasillas = new Casilla[filas][columnas];
    }

    /**
     * Inicializa el mapa asignando casillas de un tipo por defecto.
     * 
     * @param tipoPorDefecto Tipo de casilla a asignar (por ejemplo, "normal").
     */
    public void inicializarMapa(String tipoPorDefecto) {
        FabricaCasilla factory = new FabricaCasilla();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matrizCasillas[i][j] = factory.crearCasilla(tipoPorDefecto, i, j);
            }
        }
    }

    /**
     * Asigna la referencia de este mapa a todas las casillas de tipo pista.
     * Debe llamarse después de inicializar el mapa y colocar todas las casillas.
     */
    public void asignarMapaACasillas() {
        if (matrizCasillas == null) {
            throw new IllegalStateException("El mapa no ha sido inicializado. Llamar a inicializarMapa primero.");
        }

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matrizCasillas[i][j] instanceof CasillaPista) {
                    ((CasillaPista) matrizCasillas[i][j]).setMapa(this);
                }
            }
        }
    }

    /**
     * Verifica si las coordenadas están dentro de los límites del mapa.
     * 
     * @param fila    Fila a verificar
     * @param columna Columna a verificar
     * @return true si está dentro de los límites, false en caso contrario
     */
    public boolean estaDentroLimites(int fila, int columna) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }

    /**
     * Verifica si la casilla en las coordenadas dadas es transitable (no es un
     * muro).
     * 
     * @param fila    Fila de la casilla
     * @param columna Columna de la casilla
     * @return true si la casilla es transitable, false si es un muro o está fuera
     *         de límites
     */
    public boolean esCasillaTransitable(int fila, int columna) {
        if (!estaDentroLimites(fila, columna)) {
            return false;
        }

        if (matrizCasillas[fila][columna] instanceof CasillaMuro) {
            DiseñoConsola.printHeader("MURO IMPENETRABLE");
            DiseñoConsola.printError("¡Has chocado contra un muro! No puedes avanzar en esa dirección.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
            return false;
        }

        return true;
    }

    /**
     * Valida si un movimiento a la casilla destino es válido.
     * Se verifica que las coordenadas estén dentro del mapa y que la casilla
     * destino no sea un muro.
     * 
     * @param nuevaFila    Fila destino.
     * @param nuevaColumna Columna destino.
     * @return true si el movimiento es válido, false de lo contrario.
     */
    public boolean esMovimientoValido(int nuevaFila, int nuevaColumna) {
        if (matrizCasillas == null) {
            throw new IllegalStateException("El mapa no ha sido inicializado. Llamar a inicializarMapa primero.");
        }

        return estaDentroLimites(nuevaFila, nuevaColumna) && esCasillaTransitable(nuevaFila, nuevaColumna);
    }

    /**
     * Actualiza la posición del jugador en el mapa si el movimiento es válido.
     * 
     * @param personaje    El jugador que se mueve.
     * @param nuevaFila    Fila destino.
     * @param nuevaColumna Columna destino.
     * @return true si se realizó el movimiento, false si fue inválido.
     */
    public boolean moverJugador(Personaje personaje, int nuevaFila, int nuevaColumna) {
        if (esMovimientoValido(nuevaFila, nuevaColumna)) {
            personaje.setPosFila(nuevaFila);
            personaje.setPosColumna(nuevaColumna);
            personaje.incrementarMovimientos();
            return true;
        }
        return false;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public Casilla[][] getMatrizCasillas() {
        return matrizCasillas;
    }

    public void setMatrizCasillas(Casilla[][] matrizCasillas) {
        this.matrizCasillas = matrizCasillas;
    }

    public int getPosInicialFila() {
        return posInicialFila;
    }

    public int getPosInicialColumna() {
        return posInicialColumna;
    }

    public int getTesoroFila() {
        return tesoroFila;
    }

    public int getTesoroColumna() {
        return tesoroColumna;
    }

    public void setTesoroFila(int nuevaFila) {
        this.tesoroFila = nuevaFila;
    }

    public void setPosInicialFila(int nuevaFila) {
        this.posInicialFila = nuevaFila;
    }

    public void setPosInicialColumna(int nuevaColumna) {
        this.posInicialColumna = nuevaColumna;
    }

    public void setTesoroColumna(int nuevaColumna) {
        this.tesoroColumna = nuevaColumna;
    }

}

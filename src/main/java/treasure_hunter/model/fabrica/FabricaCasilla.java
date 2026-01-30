package treasure_hunter.model.fabrica;

import treasure_hunter.model.entidades.casillas.*;
import treasure_hunter.view.FabricaCasillaVista;

/**
 * Clase que implementa el patrón Factory para crear instancias de casillas
 * según el tipo solicitado. Se utiliza la sobrecarga de métodos para garantizar
 * que se proporcionen los parámetros correctos en tiempo de compilación.
 * - Se delega en métodos específicos para cada tipo de casilla.
 * - Si el tipo es nulo, se solicita al usuario que ingrese un tipo válido.
 */
public class FabricaCasilla {

    private FabricaCasillaVista vista;

    /**
     * Constructor que inicializa la fábrica con su vista correspondiente
     */
    public FabricaCasilla() {
        this.vista = new FabricaCasillaVista();
    }

    /**
     * Constructor que permite inyectar una vista específica
     * 
     * @param vista Vista para la interacción con el usuario
     */
    public FabricaCasilla(FabricaCasillaVista vista) {
        this.vista = vista;
    }

    /**
     * Método principal que crea una casilla a partir del tipo especificado.
     * Se delega en métodos específicos para cada tipo de casilla.
     * - Si el tipo es nulo, se solicita al usuario que ingrese un tipo válido.
     * - Si el tipo no es reconocido, se solicita al usuario que ingrese un tipo
     * válido.
     * - Si el tipo es reconocido, se crea la casilla correspondiente.
     *
     * @param tipo    Tipo de casilla ("normal", "trampa", "pista",
     *                "teletransporte",
     *                "muro", "energia", "enemigos", "tesoro").
     * @param fila    Fila en el mapa donde se ubicará la casilla.
     * @param columna Columna en el mapa donde se ubicará la casilla.
     * @return Instancia de Casilla configurada según el tipo.
     */
    public Casilla crearCasilla(String tipo, int fila, int columna) {
        if (tipo == null) {
            vista.mostrarError("El tipo de casilla no puede ser nulo.");
            tipo = vista.solicitarTipoCasilla();
        }

        Casilla casilla;

        switch (tipo.toLowerCase()) {
            case "normal":
                casilla = crearCasillaNormal(fila, columna);
                break;
            case "trampa":
                casilla = crearCasillaTrampa(fila, columna);
                break;
            case "pista":
                casilla = crearCasillaPista(fila, columna);
                break;
            case "teletransporte":
                casilla = crearCasillaTeletransporte(fila, columna);
                break;
            case "muro":
                casilla = crearCasillaMuro(fila, columna);
                break;
            case "energia":
                casilla = crearCasillaEnergia(fila, columna);
                break;
            case "enemigos":
                casilla = crearCasillaEnemigos(fila, columna);
                break;
            case "tesoro":
                casilla = crearCasillaTesoro(fila, columna);
                break;
            default:
                vista.mostrarError("Tipo de casilla '" + tipo + "' no reconocido.");
                return crearCasilla(vista.solicitarTipoCasilla(), fila, columna);
        }

        if (!tipo.equals("normal")) {
            vista.mostrarInfoCasillaCreada(tipo, fila, columna);

        }
        return casilla;
    }

    /**
     * Crea una casilla de tipo normal.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaNormal.
     */
    public Casilla crearCasillaNormal(int fila, int columna) {
        return new CasillaNormal(fila, columna);
    }

    /**
     * Crea una casilla de tipo trampa, solicitando al usuario los parámetros
     * necesarios.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaTrampa.
     */
    public Casilla crearCasillaTrampa(int fila, int columna) {
        int cantidad = vista.solicitarCantidadDaño();
        String penalizacion = vista.solicitarTipoPenalizacionSimple();
        return new CasillaTrampa(fila, columna, cantidad, penalizacion);
    }

    /**
     * Crea una casilla de tipo pista, solicitando al usuario el tipo de pista
     * y su valor correspondiente.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaPista.
     */
    public Casilla crearCasillaPista(int fila, int columna) {
        CasillaPista.TipoPista tipoPista = vista.solicitarTipoPista();
        return new CasillaPista(fila, columna, tipoPista);
    }

    /**
     * Crea una casilla de tipo teletransporte. Si el teletransporte no es
     * aleatorio, solicita al usuario la posición de destino.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaTeletransporte.
     */
    public Casilla crearCasillaTeletransporte(int fila, int columna) {
        boolean aleatorio = vista.solicitarTeletransporteAleatorio();
        int destinoFila = 0;
        int destinoColumna = 0;

        if (!aleatorio) {
            int[] coordenadas = vista.solicitarCoordenadasDestino();
            destinoFila = coordenadas[0];
            destinoColumna = coordenadas[1];
        }

        return new CasillaTeletransporte(fila, columna, aleatorio, destinoFila, destinoColumna);
    }

    /**
     * Crea una casilla de tipo muro.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaMuro.
     */
    public Casilla crearCasillaMuro(int fila, int columna) {
        return new CasillaMuro(fila, columna);
    }

    /**
     * Crea una casilla de tipo energía, solicitando al usuario la cantidad de
     * recuperación y el tipo de energía.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaEnergia.
     */
    public Casilla crearCasillaEnergia(int fila, int columna) {
        int cantidadRecuperacion = vista.solicitarCantidadRecuperacion();
        String tipoEnergia = vista.solicitarTipoEnergia();
        return new CasillaEnergia(fila, columna, cantidadRecuperacion, tipoEnergia);
    }

    /**
     * Crea una casilla de tipo enemigos, solicitando al usuario los parámetros
     * necesarios.
     * Se pregunta si se desea que, en caso de derrota, se aplique una reubicación o
     * una penalización.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaEnemigos configurada según la opción
     *         elegida.
     */
    public Casilla crearCasillaEnemigos(int fila, int columna) {
        boolean permiteHuida = vista.solicitarPermiteHuida();
        String opcion = vista.solicitarOpcionDerrota();

        if (opcion.equals("reubicacion")) {
            return crearCasillaEnemigosReubicacion(fila, columna, permiteHuida);
        } else {
            return crearCasillaEnemigosPenalizacion(fila, columna, permiteHuida);
        }
    }

    /**
     * Crea una casilla de tipo enemigos con reubicación en caso de derrota.
     *
     * @param fila         Fila en el mapa.
     * @param columna      Columna en el mapa.
     * @param permiteHuida Indica si se permite huida.
     * @return Nueva instancia de CasillaEnemigos con reubicación.
     */
    private Casilla crearCasillaEnemigosReubicacion(int fila, int columna, boolean permiteHuida) {
        int[] coordenadas = vista.solicitarCoordenadasDestino();
        return new CasillaEnemigos(fila, columna, permiteHuida, coordenadas[0], coordenadas[1]);
    }

    /**
     * Crea una casilla de tipo enemigos con penalización en caso de derrota.
     * 
     * @param fila         Fila en el mapa.
     * @param columna      Columna en el mapa.
     * @param permiteHuida Indica si se permite huida.
     * @return Nueva instancia de CasillaEnemigos con penalización.
     */
    private Casilla crearCasillaEnemigosPenalizacion(int fila, int columna, boolean permiteHuida) {
        String tipoPenalizacion = vista.solicitarTipoPenalizacion();
        int penalizacion = vista.solicitarPenalizacion();
        boolean esPorcentaje = vista.solicitarEsPorcentual();
        return new CasillaEnemigos(fila, columna, permiteHuida, penalizacion, tipoPenalizacion, esPorcentaje);
    }

    /**
     * Crea una casilla de tipo tesoro.
     *
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @return Nueva instancia de CasillaTesoro.
     */
    public Casilla crearCasillaTesoro(int fila, int columna) {
        return new CasillaTesoro(fila, columna);
    }

    /**
     * Verifica si el tipo ingresado es uno de los tipos de casilla permitidos.
     *
     * @param tipo Tipo de casilla a verificar.
     * @return true si el tipo es válido; false en caso contrario.
     */
    public static boolean esTipoCasillaValido(String tipo) {
        return tipo.equals("normal") || tipo.equals("trampa") ||
                tipo.equals("pista") || tipo.equals("teletransporte") ||
                tipo.equals("muro") || tipo.equals("energia") ||
                tipo.equals("enemigos") || tipo.equals("tesoro");
    }
}
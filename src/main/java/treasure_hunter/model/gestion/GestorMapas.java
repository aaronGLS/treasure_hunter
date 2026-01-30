package treasure_hunter.model.gestion;

import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.entidades.casillas.CasillaMuro;
import treasure_hunter.model.entidades.casillas.CasillaPista;
import treasure_hunter.model.entidades.casillas.CasillaTesoro;
import treasure_hunter.model.fabrica.EditorCasilla;
import treasure_hunter.model.fabrica.FabricaCasilla;
import treasure_hunter.model.fabrica.FabricaCasillaPersistencia;
import treasure_hunter.model.persistencia.GestorPersistencia;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Gestor encargado de la creación y manejo de mapas del juego.
 */
public class GestorMapas {
    private FabricaCasilla fabricaCasilla;
    private GestorPersistencia gestorPersistencia;
    private boolean mapasBasicosVerificados = false;
    private EditorCasilla editorCasilla;
    private FabricaCasillaPersistencia fabrica;

    /**
     * Constructor del gestor de mapas
     */
    public GestorMapas(GestorPersistencia gestorPersistencia) {
        this.fabricaCasilla = new FabricaCasilla();
        this.gestorPersistencia = gestorPersistencia;
        this.editorCasilla = new EditorCasilla();
        this.fabrica = new FabricaCasillaPersistencia();

    }

    /**
     * Crea un nuevo mapa con las dimensiones y posiciones indicadas
     * - Si se proporciona un nombre de mapa base, se intenta cargar ese mapa
     * - Si no se encuentra el mapa base, se crea un mapa nuevo
     */
    public Mapa crearMapa(int filas, int columnas, int posInicialFila, int posInicialColumna,
            int tesoroFila, int tesoroColumna, String nombreMapaBase) {
        try {
            if (!mapasBasicosVerificados) {
                asegurarMapasBasicos();
                mapasBasicosVerificados = true;
            }

            if (nombreMapaBase != null && !nombreMapaBase.isEmpty()) {
                Mapa mapaBase = gestorPersistencia.cargarMapa(nombreMapaBase);
                if (mapaBase != null) {
                    System.out.println("Mapa base '" + nombreMapaBase + "' cargado con éxito para edición.");
                    return mapaBase;
                } else {
                    System.out.println("Error al cargar el mapa base. Creando mapa nuevo.");
                }
            }

            Mapa nuevoMapa = new Mapa(filas, columnas, posInicialFila, posInicialColumna, tesoroFila, tesoroColumna);
            nuevoMapa.inicializarMapa("normal");
            gestorPersistencia.setArchivoMapaActual(null);
            System.out.println("Mapa creado con éxito.");
            return nuevoMapa;
        } catch (Exception e) {
            System.out.println("Error al crear el mapa: " + e.getMessage());
            return null;
        }
    }

    /**
     * Sobrecarga del método crearMapa sin nombre de mapa base
     */
    public Mapa crearMapa(int filas, int columnas, int posInicialFila, int posInicialColumna,
            int tesoroFila, int tesoroColumna) {
        return crearMapa(filas, columnas, posInicialFila, posInicialColumna, tesoroFila, tesoroColumna, null);
    }

    /**
     * Configura una casilla específica en el mapa
     */
    public boolean configurarCasilla(Mapa mapa, String tipoCasilla, int fila, int columna) {
        if (mapa == null) {
            System.out.println("Error: No hay un mapa creado para configurar casillas.");
            return false;
        }

        try {
            Casilla casilla = fabricaCasilla.crearCasilla(tipoCasilla, fila, columna);
            mapa.getMatrizCasillas()[fila][columna] = casilla;
            return true;
        } catch (Exception e) {
            System.out.println("Error al configurar la casilla: " + e.getMessage());
            return false;
        }
    }

    /**
     * Guarda un mapa diseñado con un nombre personalizado
     */
    public boolean guardarMapa(String nombreMapa, Mapa mapa) {
        if (mapa == null || nombreMapa == null || nombreMapa.isEmpty()) {
            System.out.println("Error: No hay un mapa para guardar.");
            return false;
        }

        return gestorPersistencia.guardarMapa(nombreMapa, mapa);
    }

    /**
     * Carga un mapa guardado desde el sistema de persistencia
     * Asegura que los mapas básicos existan antes de cargar cualquier mapa
     */
    public Mapa cargarMapa(String nombreMapa) {
        if (!mapasBasicosVerificados) {
            asegurarMapasBasicos();
            mapasBasicosVerificados = true;
        }

        return gestorPersistencia.cargarMapa(nombreMapa);
    }

    /**
     * Obtiene la lista de mapas guardados disponibles
     */
    public String[] listarMapasGuardados() {
        return gestorPersistencia.listarMapasGuardados();
    }

    /**
     * Asegura que existen los mapas básicos del juego
     */
    public void asegurarMapasBasicos() {
        String[] mapasExistentes = gestorPersistencia.listarMapasGuardados();
        boolean existeMapa1 = false;
        boolean existeMapa2 = false;

        for (String mapa : mapasExistentes) {
            if ("mapa_basico_1".equals(mapa)) {
                existeMapa1 = true;
            } else if ("mapa_basico_2".equals(mapa)) {
                existeMapa2 = true;
            }
        }

        if (!existeMapa1) {
            crearMapaBasico1();
        }

        if (!existeMapa2) {
            crearMapaBasico2();
        }
    }

    /**
     * Crea y guarda el primer mapa básico del juego
     */
    private boolean crearMapaBasico1() {
        try {
            Mapa mapaBasico = new Mapa(8, 8, 0, 0, 7, 7);
            mapaBasico.inicializarMapa("normal");

            mapaBasico.getMatrizCasillas()[2][2] = fabrica.crearCasillaEnemigosPenalizacion(2, 2, false, 15, "ambos",
                    true);
            mapaBasico.getMatrizCasillas()[3][6] = fabrica.crearCasillaEnemigosReubicacion(3, 5, true, 0, 0);
            mapaBasico.getMatrizCasillas()[3][5] = fabrica.crearCasillaEnemigosReubicacion(3, 5, true, 0, 0);
            mapaBasico.getMatrizCasillas()[4][4] = fabrica.crearCasillaTrampa(4, 4, 10, "energia");
            mapaBasico.getMatrizCasillas()[5][3] = fabrica.crearCasillaPista(5, 3, CasillaPista.TipoPista.DISTANCIA,
                    "El tesoro está a 4 casillas de distancia.");
            mapaBasico.getMatrizCasillas()[6][6] = fabrica.crearCasillaMuro(6, 6);
            mapaBasico.getMatrizCasillas()[7][1] = fabrica.crearCasillaEnergia(7, 1, 20, "Hp");
            return gestorPersistencia.guardarMapa("mapa_basico_1", mapaBasico);
        } catch (Exception e) {
            System.out.println("Error al crear el mapa básico 1: " + e.getMessage());
            return false;
        }
    }

    /**
     * Crea y guarda el segundo mapa básico del juego
     */
    private boolean crearMapaBasico2() {
        try {
            Mapa mapaBasico = new Mapa(10, 10, 0, 0, 9, 9);
            mapaBasico.inicializarMapa("normal");

            mapaBasico.getMatrizCasillas()[1][5] = fabrica.crearCasillaEnergia(1, 5, 25, "Hp");
            mapaBasico.getMatrizCasillas()[3][3] = fabrica.crearCasillaEnemigosPenalizacion(3, 3, false, 20, "energia",
                    true);
            mapaBasico.getMatrizCasillas()[5][8] = fabrica.crearCasillaTrampa(5, 8, 15, "Hp");
            mapaBasico.getMatrizCasillas()[7][2] = fabrica.crearCasillaPista(7, 2, CasillaPista.TipoPista.DIRECCION,
                    "El tesoro está al sureste.");
            mapaBasico.getMatrizCasillas()[8][6] = fabrica.crearCasillaMuro(8, 6);

            return gestorPersistencia.guardarMapa("mapa_basico_2", mapaBasico);
        } catch (Exception e) {
            System.out.println("Error al crear el mapa básico 2: " + e.getMessage());
            return false;
        }
    }

    /**
     * Mueve la posición del tesoro a una nueva ubicación en el mapa
     * - No permite que la nueva posición coincida con la posición inicial
     * - No permite que la nueva posición esté fuera de los límites del mapa
     * - Actualiza la casilla de la posición anterior del tesoro a normal
     * - Actualiza la casilla de la nueva posición del tesoro a tesoro
     * 
     * @param mapa         Mapa donde se moverá el tesoro
     * @param nuevaFila    Nueva fila para el tesoro
     * @param nuevaColumna Nueva columna para el tesoro
     * @return true si el tesoro fue movido exitosamente
     */
    public boolean moverPosicionTesoro(Mapa mapa, int nuevaFila, int nuevaColumna) {
        if (mapa == null) {
            System.out.println("Error: No hay un mapa disponible para editar.");
            return false;
        }

        if (nuevaFila < 0 || nuevaFila >= mapa.getFilas() ||
                nuevaColumna < 0 || nuevaColumna >= mapa.getColumnas()) {
            System.out.println("Error: Las coordenadas están fuera de los límites del mapa.");
            return false;
        }

        if (nuevaFila == mapa.getPosInicialFila() && nuevaColumna == mapa.getPosInicialColumna()) {
            System.out.println("Error: La posición del tesoro no puede coincidir con la posición inicial.");
            return false;
        }

        try {
            Casilla casilla = mapa.getMatrizCasillas()[nuevaFila][nuevaColumna];
            int tesoroFilaAnterior = mapa.getTesoroFila();
            int tesoroColumnaAnterior = mapa.getTesoroColumna();
            Casilla casillaTesoro = mapa.getMatrizCasillas()[tesoroFilaAnterior][tesoroColumnaAnterior];

            mapa.getMatrizCasillas()[tesoroFilaAnterior][tesoroColumnaAnterior] = casilla;
            mapa.getMatrizCasillas()[nuevaFila][nuevaColumna] = casillaTesoro;
            mapa.setTesoroFila(nuevaFila);
            mapa.setTesoroColumna(nuevaColumna);

            return true;
        } catch (Exception e) {
            System.out.println("Error al mover la posición del tesoro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Mueve la posición inicial a una nueva ubicación en el mapa
     * - No permite que la nueva posición coincida con la posición del tesoro
     * - No permite que la nueva posición esté fuera de los límites del mapa
     * - Solo actualiza las coordenadas en el objeto Mapa, sin modificar las
     * casillas
     * 
     * @param mapa         Mapa donde se moverá la posición inicial
     * @param nuevaFila    Nueva fila para la posición inicial
     * @param nuevaColumna Nueva columna para la posición inicial
     * @return true si la posición inicial fue movida exitosamente
     */
    public boolean moverPosicionInicial(Mapa mapa, int nuevaFila, int nuevaColumna) {
        if (mapa == null) {
            System.out.println("Error: No hay un mapa disponible para editar.");
            return false;
        }

        if (nuevaFila < 0 || nuevaFila >= mapa.getFilas() ||
                nuevaColumna < 0 || nuevaColumna >= mapa.getColumnas()) {
            System.out.println("Error: Las coordenadas están fuera de los límites del mapa.");
            return false;
        }

        if (mapa.getMatrizCasillas()[nuevaFila][nuevaColumna].getClass().equals(CasillaTesoro.class)) {
            VistaConsola.mostrarMensajeLinea(
                    "Error: La posición inicial no puede coincidir con la posición del tesoro.",
                    DiseñoConsola.ANSI_RED);
            return false;
        }

        if (mapa.getMatrizCasillas()[nuevaFila][nuevaColumna].getClass().equals(CasillaMuro.class)) {
            VistaConsola.mostrarMensajeLinea("Error: La posición inicial no puede estar en una casilla de muro.",
                    DiseñoConsola.ANSI_RED);
            return false;

        }

        try {
            mapa.setPosInicialFila(nuevaFila);
            mapa.setPosInicialColumna(nuevaColumna);
            return true;
        } catch (Exception e) {
            System.out.println("Error al mover la posición inicial: " + e.getMessage());
            return false;
        }
    }

    /**
     * Modifica los atributos de una casilla específica sin cambiar su tipo
     * Verifica que la casilla no sea una posición especial (inicio o tesoro)
     * 
     * @param mapa    Mapa que contiene la casilla
     * @param fila    Fila de la casilla
     * @param columna Columna de la casilla
     * @return true si los atributos fueron modificados con éxito
     */
    public boolean modificarAtributosCasilla(Mapa mapa, int fila, int columna) {
        if (mapa == null) {
            System.out.println("Error: No hay un mapa disponible para editar.");
            return false;
        }

        if (fila < 0 || fila >= mapa.getFilas() ||
                columna < 0 || columna >= mapa.getColumnas()) {
            System.out.println("Error: Las coordenadas están fuera de los límites del mapa.");
            return false;
        }

        if ((fila == mapa.getPosInicialFila() && columna == mapa.getPosInicialColumna()) ||
                (fila == mapa.getTesoroFila() && columna == mapa.getTesoroColumna())) {
            System.out.println("Error: No se pueden modificar atributos de las casillas de inicio o tesoro.");
            return false;
        }

        try {
            Casilla casilla = mapa.getMatrizCasillas()[fila][columna];
            if (casilla == null) {
                System.out.println("Error: La casilla seleccionada no existe.");
                return false;
            }

            return editorCasilla.modificarCasilla(casilla);
        } catch (Exception e) {
            System.out.println("Error al modificar atributos de la casilla: " + e.getMessage());
            return false;
        }
    }

    /**
     * Verifica si una posición corresponde a una casilla especial (inicio o tesoro)
     * 
     * @param mapa    Mapa a verificar
     * @param fila    Fila a verificar
     * @param columna Columna a verificar
     * @return true si es una casilla especial protegida
     */
    public boolean esCasillaEspecial(Mapa mapa, int fila, int columna) {
        if (mapa == null) {
            return false;
        }

        return (fila == mapa.getPosInicialFila() && columna == mapa.getPosInicialColumna()) ||
                (fila == mapa.getTesoroFila() && columna == mapa.getTesoroColumna());
    }

    /**
     * Mueve una casilla a una nueva posición en el mapa
     * - No permite que la nueva posición esté fuera de los límites del mapa
     * - No permite que la nueva posición coincida con una casilla especial
     * - Actualiza las coordenadas de la casilla en el objeto Mapa
     * 
     * @param mapa         Mapa donde se moverá la casilla
     * @param fila         Fila actual de la casilla
     * @param columna      Columna actual de la casilla
     * @param nuevaFila    Nueva fila para la casilla
     * @param nuevaColumna Nueva columna para la casilla
     * @return true si la casilla fue movida exitosamente
     */
    public boolean moverCasilla(Mapa mapa, int fila, int columna, int nuevaFila, int nuevaColumna) {
        if (mapa == null) {
            System.out.println("Error: No hay un mapa disponible para editar.");
            return false;
        }

        if (fila < 0 || fila >= mapa.getFilas() || columna < 0 || columna >= mapa.getColumnas() ||
                nuevaFila < 0 || nuevaFila >= mapa.getFilas() || nuevaColumna < 0
                || nuevaColumna >= mapa.getColumnas()) {
            System.out.println("Error: Las coordenadas están fuera de los límites del mapa.");
            return false;
        }

        if (esCasillaEspecial(mapa, fila, columna) || esCasillaEspecial(mapa, nuevaFila, nuevaColumna)) {
            System.out.println("Error: No se pueden mover casillas especiales.");
            return false;
        }

        try {
            Casilla casilla = mapa.getMatrizCasillas()[fila][columna];
            Casilla casillaNueva = mapa.getMatrizCasillas()[nuevaFila][nuevaColumna];
            if (casilla == null) {
                System.out.println("Error: La casilla seleccionada no existe.");
                return false;
            }

            mapa.getMatrizCasillas()[fila][columna] = casillaNueva;
            mapa.getMatrizCasillas()[nuevaFila][nuevaColumna] = casilla;

            return true;
        } catch (Exception e) {
            System.out.println("Error al mover la casilla: " + e.getMessage());
            return false;
        }
    }
}

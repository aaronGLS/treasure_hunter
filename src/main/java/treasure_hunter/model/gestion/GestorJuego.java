package treasure_hunter.model.gestion;

import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.persistencia.GestorPersistencia;
import treasure_hunter.model.persistencia.MementoJuego;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que centraliza y coordina la lógica global del juego.
 * Implementa el patrón Facade para proporcionar una interfaz unificada al
 * sistema del modelo.
 * También usa el patrón Singleton para garantizar una única instancia en la
 * aplicación.
 */
public class GestorJuego {
    private static GestorJuego instancia;
    private Personaje personaje;
    private Mapa mapa;
    private GestorPersonajes gestorPersonajes;
    private GestorMapas gestorMapas;
    private GestorMovimientos gestorMovimientos;
    private GestorPartidas gestorPartidas;
    private GestorReportes gestorReportes;
    private GestorPersistencia gestorPersistencia;

    /**
     * Constructor privado para el patrón Singleton.
     * Inicializa los subsistemas necesarios.
     */
    private GestorJuego() {
        gestorPersistencia = GestorPersistencia.getInstancia();
        gestorPersonajes = new GestorPersonajes(gestorPersistencia);
        gestorMapas = new GestorMapas(gestorPersistencia);
        gestorMapas.asegurarMapasBasicos();
        gestorMovimientos = new GestorMovimientos();
        gestorPartidas = new GestorPartidas(gestorPersistencia);
        gestorReportes = new GestorReportes();
    }

    /**
     * Retorna la instancia única de GestorJuego.
     * 
     * @return Instancia de GestorJuego.
     */
    public static GestorJuego getInstancia() {
        if (instancia == null) {
            instancia = new GestorJuego();
        }
        return instancia;
    }

    /**
     * Inicializa una nueva partida usando un mapa prediseñado.
     */
    public boolean iniciarJuegoConMapa(String nombre,
            String nombreMapa, String nombrePartida) {
        try {
            if (gestorPartidas.existePartidaConNombre(nombrePartida)) {
                System.out.println("Ya existe una partida con el nombre: " + nombrePartida);
                return false;
            }

            if (existePersonajeConNombre(nombre)) {
                System.out.println("Ya existe un personaje con el nombre: " + nombre);
                return false;
            }

            personaje = gestorPersonajes.crearPersonaje(nombre);
            mapa = gestorMapas.cargarMapa(nombreMapa);

            if (mapa == null) {
                System.out.println("Error al cargar el mapa prediseñado");
                return false;
            }

            personaje.setPosFila(mapa.getPosInicialFila());
            personaje.setPosColumna(mapa.getPosInicialColumna());

            return gestorPartidas.iniciarPartida(nombrePartida, personaje, mapa);
        } catch (Exception e) {
            System.out.println("Error al iniciar la partida con mapa prediseñado: " + e.getMessage());
            return false;
        }
    }

    /**
     * Crea un nuevo mapa con las dimensiones y posiciones indicadas.
     */
    public boolean crearMapa(int filas, int columnas, int posInicialFila, int posInicialColumna,
            int tesoroFila, int tesoroColumna, String nombreMapaBase) {

        mapa = gestorMapas.crearMapa(filas, columnas, posInicialFila, posInicialColumna,
                tesoroFila, tesoroColumna, nombreMapaBase);
        if (mapa == null) {
            DiseñoConsola.printError("Error al crear el mapa");
            return false;
        }

        if (personaje != null) {
            gestorPersonajes.actualizarPosicion(personaje, posInicialFila, posInicialColumna);
        }
        return true;
    }

    /**
     * Sobrecarga del método crearMapa sin nombre de mapa base.
     */
    public boolean crearMapa(int filas, int columnas, int posInicialFila, int posInicialColumna,
            int tesoroFila, int tesoroColumna) {
        return crearMapa(filas, columnas, posInicialFila, posInicialColumna, tesoroFila, tesoroColumna, null);
    }

    /**
     * Configura una casilla específica en el mapa.
     */
    public boolean configurarCasilla(String tipoCasilla, int fila, int columna) {
        return gestorMapas.configurarCasilla(mapa, tipoCasilla, fila, columna);
    }

    /**
     * Procesa el movimiento del jugador por dirección.
     * 
     * @param direccion Dirección ("arriba", "abajo", "derecha", "izquierda")
     * @return true si el movimiento fue exitoso
     */
    public boolean procesarMovimientoPorDireccion(String direccion) {
        if (!gestorPartidas.isPartidaIniciada() || gestorPartidas.isPartidaTerminada()) {
            System.out.println("No hay una partida activa para procesar movimientos.");
            return false;
        }

        boolean movimientoRealizado = gestorMovimientos.procesarMovimientoPorDireccion(mapa, personaje, direccion);

        if (movimientoRealizado) {
            boolean encontroTesoro = gestorMovimientos.verificarTesoro(mapa, personaje);
            gestorPartidas.actualizarEstado(personaje, encontroTesoro);
        }

        return movimientoRealizado;
    }

    /**
     * Guarda el estado actual de la partida usando el archivo establecido.
     */
    public boolean guardarPartida() {
        return gestorPartidas.guardarPartida(personaje, mapa);
    }

    /**
     * Guarda la partida actual con un nuevo nombre.
     */
    public boolean guardarPartidaComo(String nuevoNombre) {
        return gestorPartidas.guardarPartidaComo(nuevoNombre, personaje, mapa);
    }

    /**
     * Carga una partida guardada y actualiza el estado del juego.
     */
    public boolean cargarPartida(String nombrePartida) {
        MementoJuego memento = gestorPartidas.cargarPartida(nombrePartida);
        if (memento != null) {
            this.personaje = memento.getPersonaje();
            this.mapa = memento.getMapa();
            return true;
        } else {
            return false;
        }
    }

    /**
     * Guarda un mapa diseñado con un nombre personalizado.
     */
    public boolean guardarMapaDiseñado(String nombreMapa) {
        return gestorMapas.guardarMapa(nombreMapa, mapa);
    }

    /**
     * Carga un mapa guardado desde el sistema de persistencia.
     */
    public Mapa cargarMapaGuardado(String nombreMapa) {
        return gestorMapas.cargarMapa(nombreMapa);
    }

    /**
     * Obtiene la lista de mapas guardados disponibles.
     */
    public String[] listarMapasGuardados() {
        return gestorMapas.listarMapasGuardados();
    }

    /**
     * Obtiene la lista de partidas guardadas disponibles.
     */
    public String[] listarPartidasGuardadas() {
        return gestorPartidas.listarPartidasGuardadas();
    }

    /**
     * Genera el reporte de personajes ordenados por movimientos.
     */
    public String generarReportePorMovimientos() {
        Personaje[] personajes = gestorPersonajes.obtenerPersonajesHistoricos();
        return gestorReportes.generarReportePorMovimientos(personajes);
    }

    /**
     * Genera el reporte de personajes ordenados por batallas ganadas.
     */
    public String generarReportePorBatallasGanadas() {
        Personaje[] personajes = gestorPersonajes.obtenerPersonajesHistoricos();
        return gestorReportes.generarReportePorBatallasGanadas(personajes);
    }

    /**
     * Genera el reporte de personajes que han perdido.
     */
    public String generarReporteDeDerrotas() {
        Personaje[] personajes = gestorPersonajes.obtenerPersonajesHistoricos();
        return gestorReportes.generarReporteDeDerrotas(personajes);
    }

    /**
     * Obtiene los personajes históricos para generar reportes.
     * 
     * @return Arreglo de personajes que han completado partidas.
     */
    public Personaje[] obtenerPersonajesHistoricos() {
        return gestorPersonajes.obtenerPersonajesHistoricos();
    }

    /**
     * Mueve la posición del tesoro a una nueva ubicación en el mapa actual
     * 
     * @param nuevaFila    Nueva fila para el tesoro
     * @param nuevaColumna Nueva columna para el tesoro
     * @return true si el tesoro fue movido exitosamente
     */
    public boolean moverTesoroMapa(int nuevaFila, int nuevaColumna) {
        if (!tieneMapaCreado()) {
            DiseñoConsola.printError("No hay un mapa disponible para editar.");
            return false;
        }

        return gestorMapas.moverPosicionTesoro(mapa, nuevaFila, nuevaColumna);
    }

    /**
     * Mueve la posición inicial a una nueva ubicación en el mapa actual
     * 
     * @param nuevaFila    Nueva fila para la posición inicial
     * @param nuevaColumna Nueva columna para la posición inicial
     * @return true si la posición inicial fue movida exitosamente
     */
    public boolean moverPosicionInicialMapa(int nuevaFila, int nuevaColumna) {
        if (!tieneMapaCreado()) {
            DiseñoConsola.printError("No hay un mapa disponible para editar.");
            return false;
        }

        return gestorMapas.moverPosicionInicial(mapa, nuevaFila, nuevaColumna);
    }

    /**
     * Obtiene la referencia al personaje del jugador.
     */
    public Personaje getPersonaje() {
        return personaje;
    }

    /**
     * Obtiene la referencia al mapa del juego.
     */
    public Mapa getMapa() {
        return mapa;
    }

    /**
     * Obtiene la referencia al gestor de persistencia.
     */
    public GestorPersistencia getGestorPersistencia() {
        return gestorPersistencia;
    }

    /**
     * Verifica si hay un personaje creado en la partida actual.
     */
    public boolean tienePersonajeCreado() {
        return personaje != null;
    }

    /**
     * Verifica si hay un mapa creado en la partida actual.
     */
    public boolean tieneMapaCreado() {
        return mapa != null;
    }

    /**
     * Verifica si la partida ha sido iniciada.
     */
    public boolean isPartidaIniciada() {
        return gestorPartidas.isPartidaIniciada();
    }

    /**
     * Verifica si la partida ha terminado (victoria o derrota).
     */
    public boolean isPartidaTerminada() {
        return gestorPartidas.isPartidaTerminada();
    }

    /**
     * Verifica si el jugador ha logrado la victoria.
     */
    public boolean isVictoriaLograda() {
        return gestorPartidas.isVictoriaLograda();
    }

    /**
     * Obtiene el nombre del mapa actual.
     * 
     * @return Nombre del mapa actual o null si no hay mapa cargado
     */
    public String getNombreMapaActual() {
        return gestorPersistencia.getArchivoMapaActual();
    }

    /**
     * Obtiene el nombre de la partida actual.
     */
    public String getNombrePartidaActual() {
        return gestorPartidas.getNombrePartidaActual();
    }

    public void finalizarPartida() {
        gestorPartidas.finalizarPartida();
    }

    /**
     * Obtiene la referencia al gestor de movimientos.
     * Permite acceder a métodos específicos para procesamiento de movimientos.
     * 
     * @return Instancia del gestor de movimientos
     */
    public GestorMovimientos getGestorMovimientos() {
        return gestorMovimientos;
    }

    /**
     * Obtiene la referencia al gestor de partidas.
     * Permite acceder a métodos específicos para gestión de partidas.
     * 
     * @return Instancia del gestor de partidas
     */
    public GestorPartidas getGestorPartidas() {
        return gestorPartidas;
    }

    /**
     * Verifica si es posible editar un mapa actualmente
     * No se puede editar un mapa mientras hay una partida en curso
     * 
     * @return true si es posible editar un mapa
     */
    public boolean puedeEditarMapa() {
        return !gestorPartidas.isPartidaIniciada() || gestorPartidas.isPartidaTerminada();
    }

    /**
     * Modifica los atributos de una casilla específica sin cambiar su tipo
     * 
     * @param fila    Fila de la casilla
     * @param columna Columna de la casilla
     * @return true si los atributos fueron modificados con éxito
     */
    public boolean modificarAtributosCasilla(int fila, int columna) {
        if (!tieneMapaCreado()) {
            DiseñoConsola.printError("No hay un mapa disponible para editar.");
            return false;
        }

        if (!puedeEditarMapa()) {
            DiseñoConsola.printError("No se puede editar el mapa mientras hay una partida en curso.");
            return false;
        }

        return gestorMapas.modificarAtributosCasilla(mapa, fila, columna);
    }

    /**
     * Mueve una casilla a una nueva posición en el mapa
     * 
     * @param fila         Fila de la casilla a mover
     * @param columna      Columna de la casilla a mover
     * @param nuevaFila    Nueva fila para la casilla
     * @param nuevaColumna Nueva columna para la casilla
     * @return true si la casilla fue movida con éxito
     */
    public boolean moverCasilla(int fila, int columna, int nuevaFila, int nuevaColumna) {
        if (!tieneMapaCreado()) {
            DiseñoConsola.printError("No hay un mapa disponible para editar.");
            return false;
        }

        if (!puedeEditarMapa()) {
            DiseñoConsola.printError("No se puede editar el mapa mientras hay una partida en curso.");
            return false;
        }

        return gestorMapas.moverCasilla(mapa, fila, columna, nuevaFila, nuevaColumna);
    }

    /**
     * Verifica si una casilla es especial (inicio o tesoro) y no debe modificarse
     * 
     * @param fila    Fila a verificar
     * @param columna Columna a verificar
     * @return true si la casilla es especial
     */
    public boolean esCasillaEspecial(int fila, int columna) {
        if (!tieneMapaCreado()) {
            return false;
        }

        return gestorMapas.esCasillaEspecial(mapa, fila, columna);
    }

    /**
     * Establece un mapa seleccionado como el mapa activo para edición
     * 
     * @param nombreMapa Nombre del mapa a cargar
     * @return true si el mapa se cargó correctamente
     */
    public boolean seleccionarMapaParaEditar(String nombreMapa) {
        if (!puedeEditarMapa()) {
            DiseñoConsola.printError("No se puede editar un mapa mientras hay una partida en curso.");
            return false;
        }

        Mapa mapaSeleccionado = gestorMapas.cargarMapa(nombreMapa);

        if (mapaSeleccionado == null) {
            return false;
        }

        boolean exito = crearMapa(
                mapaSeleccionado.getFilas(),
                mapaSeleccionado.getColumnas(),
                mapaSeleccionado.getPosInicialFila(),
                mapaSeleccionado.getPosInicialColumna(),
                mapaSeleccionado.getTesoroFila(),
                mapaSeleccionado.getTesoroColumna(),
                nombreMapa);

        return exito;
    }

    /**
     * Verifica si ya existe un personaje con el nombre especificado en alguna
     * partida guardada.
     * 
     * @param nombrePersonaje Nombre del personaje a verificar
     * @return true si ya existe un personaje con ese nombre, false en caso
     *         contrario
     */
    public boolean existePersonajeConNombre(String nombrePersonaje) {
        return gestorPartidas.existePersonajeConNombre(nombrePersonaje);
    }

    /**
     * Verifica si ya existe una partida con el nombre especificado.
     * 
     * @param nombrePartida Nombre de la partida a verificar
     * @return true si ya existe una partida con ese nombre, false en caso contrario
     */
    public boolean existePartidaConNombre(String nombrePartida) {
        return gestorPartidas.existePartidaConNombre(nombrePartida);
    }
}
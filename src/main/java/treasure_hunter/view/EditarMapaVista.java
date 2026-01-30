package treasure_hunter.view;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Vista para la operación de edición de un mapa existente.
 * Proporciona la interfaz de usuario para todas las operaciones relacionadas
 * con la modificación de mapas ya creados.
 */
public class EditarMapaVista {

    private VisualizadorMapa visualizador;

    /**
     * Constructor que inicializa las dependencias necesarias.
     */
    public EditarMapaVista() {
        this.visualizador = new VisualizadorMapa();
    }

    /**
     * Muestra el título del proceso de edición de mapa.
     */
    public void mostrarTituloEditarMapa() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("EDITAR MAPA EXISTENTE");
    }

    /**
     * Muestra la información básica del mapa que se está editando.
     * 
     * @param nombreMapa Nombre del mapa en edición
     * @param filas      Número de filas del mapa
     * @param columnas   Número de columnas del mapa
     */
    public void mostrarInformacionMapa(String nombreMapa, int filas, int columnas) {
        DiseñoConsola.printHeader("INFORMACIÓN DEL MAPA");
        DiseñoConsola.printMessage("Mapa en edición: " + nombreMapa);
        DiseñoConsola.printMessage("Dimensiones: " + filas + " filas x " + columnas + " columnas");
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra el estado actual del mapa en la consola usando VisualizadorMapa.
     * 
     * @param matriz            Matriz de casillas que forman el mapa
     * @param filas             Número de filas del mapa
     * @param columnas          Número de columnas del mapa
     * @param posInicialFila    Fila de la posición inicial
     * @param posInicialColumna Columna de la posición inicial
     * @param tesoroFila        Fila donde se encuentra el tesoro
     * @param tesoroColumna     Columna donde se encuentra el tesoro
     */
    public void mostrarMapaActual(Personaje jugador, Casilla[][] matriz, int filas, int columnas,
            int posInicialFila, int posInicialColumna,
            int tesoroFila, int tesoroColumna) {

        DiseñoConsola.printHeader("ESTADO ACTUAL DEL MAPA");
        DiseñoConsola.printBullet("Posición inicial: [" + posInicialFila + "," + posInicialColumna + "]");
        DiseñoConsola.printBullet("Tesoro: [" + tesoroFila + "," + tesoroColumna + "]");
        DiseñoConsola.printFooter();
        visualizador.mostrarMapa(matriz, filas, columnas, jugador);
    }

    /**
     * Muestra el menú de opciones para editar el mapa.
     * 
     * @return La opción seleccionada por el usuario
     */
    public int mostrarOpcionesEdicionMapa() {
        VistaConsola.limpiarPantalla();
        DiseñoConsola.printHeader("OPCIONES DE EDICIÓN");

        DiseñoConsola.printOption(1, "Cambiar tipo de casilla");
        DiseñoConsola.printOption(2, "Modificar atributos de casilla");
        DiseñoConsola.printOption(3, "Modificar posición de una casilla");
        DiseñoConsola.printOption(4, "Modificar posición del tesoro");
        DiseñoConsola.printOption(5, "Modificar posición inicial");
        DiseñoConsola.printOption(6, "Ver mapa actual");
        DiseñoConsola.printOption(7, "Guardar cambios");
        DiseñoConsola.printOption(8, "Salir del editor");
        DiseñoConsola.printFooter();

        return VistaConsola.leerEnteroEnRango("Selecciona una opción: ", 1, 8);
    }

    /**
     * Muestra las opciones para seleccionar un tipo de casilla.
     */
    public void mostrarOpcionesTipoCasilla() {
        DiseñoConsola.printHeader("TIPOS DE CASILLAS DISPONIBLES");

        DiseñoConsola.printOption(1, "Normal - Casilla sin efectos especiales");
        DiseñoConsola.printOption(2, "Trampa - Reduce la energía del personaje");
        DiseñoConsola.printOption(3, "Pista - Proporciona información al jugador");
        DiseñoConsola.printOption(4, "Teletransporte - Teletransporta al personaje");
        DiseñoConsola.printOption(5, "Muro - Impide el paso al jugador");
        DiseñoConsola.printOption(6, "Energía - Recupera la energía del personaje");
        DiseñoConsola.printOption(7, "Enemigos - Presenta una batalla contra enemigos");
        DiseñoConsola.printOption(8, "Cancelar", true);
        DiseñoConsola.printFooter();
    }

    /**
     * Solicita el tipo de casilla a colocar.
     * 
     * @return El tipo de casilla seleccionado
     */
    public String solicitarTipoCasilla() {
        mostrarOpcionesTipoCasilla();

        int opcion = VistaConsola.leerEnteroEnRango("Selecciona el tipo de casilla (1-8): ", 1, 8);

        switch (opcion) {
            case 1:
                return "normal";
            case 2:
                return "trampa";
            case 3:
                return "pista";
            case 4:
                return "teletransporte";
            case 5:
                return "muro";
            case 6:
                return "energia";
            case 7:
                return "enemigos";
            case 8:
                return "";
            default:
                return "normal";
        }
    }

    /**
     * Solicita coordenadas para una operación específica.
     * 
     * @param mensaje       Mensaje a mostrar al solicitar coordenadas
     * @param limiteFila    Límite máximo para la fila
     * @param limiteColumna Límite máximo para la columna
     * @return Array con las coordenadas [fila, columna]
     */
    public int[] solicitarCoordenadas(String mensaje, int limiteFila, int limiteColumna) {
        DiseñoConsola.printHeader("SELECCIÓN DE COORDENADAS");
        DiseñoConsola.printMessage(mensaje);
        DiseñoConsola.printFooter();

        int fila = VistaConsola.leerEnteroEnRango("Fila (0-" + (limiteFila - 1) + "): ", 0, limiteFila - 1);
        int columna = VistaConsola.leerEnteroEnRango("Columna (0-" + (limiteColumna - 1) + "): ", 0, limiteColumna - 1);

        DiseñoConsola.printMessage("Coordenadas seleccionadas: [" + fila + "," + columna + "]");
        return new int[] { fila, columna };
    }

    /**
     * Muestra mensaje de éxito al modificar una casilla.
     * 
     * @param fila    Fila de la casilla modificada
     * @param columna Columna de la casilla modificada
     * @param tipo    Tipo de casilla colocada
     */
    public void mostrarExitoCasillaModificada(int fila, int columna, String tipo) {
        DiseñoConsola
                .printSuccess("Casilla [" + fila + "," + columna + "] modificada con éxito a tipo '" + tipo + "'.");
    }

    /**
     * Muestra mensaje de error al modificar una casilla.
     * 
     * @param fila    Fila de la casilla que se intentó modificar
     * @param columna Columna de la casilla que se intentó modificar
     * @param mensaje Mensaje de error
     */
    public void mostrarErrorCasillaModificada(int fila, int columna, String mensaje) {
        DiseñoConsola.printError("Error al modificar casilla [" + fila + "," + columna + "]: " + mensaje);
    }

    /**
     * Muestra mensaje de error por coordenadas protegidas (inicio o tesoro).
     * 
     * @param mensaje Mensaje descriptivo del error
     */
    public void mostrarErrorCoordenadaProtegida(String mensaje) {
        DiseñoConsola.printError(mensaje);
        DiseñoConsola.printMessage("Las posiciones de inicio y tesoro tienen un tratamiento especial.");
    }

    /**
     * Muestra mensaje de éxito al modificar la posición del tesoro.
     * 
     * @param filaAnterior    Fila anterior del tesoro
     * @param columnaAnterior Columna anterior del tesoro
     * @param filaNueva       Nueva fila del tesoro
     * @param columnaNueva    Nueva columna del tesoro
     */
    public void mostrarExitoModificarTesoro(int filaAnterior, int columnaAnterior,
            int filaNueva, int columnaNueva) {
        DiseñoConsola.printSuccess("Posición del tesoro actualizada con éxito:");
        DiseñoConsola.printBullet("Anterior: [" + filaAnterior + "," + columnaAnterior + "]");
        DiseñoConsola.printBullet("Nueva: [" + filaNueva + "," + columnaNueva + "]");
    }

    /**
     * Muestra mensaje de éxito al modificar la posición inicial.
     * 
     * @param filaAnterior    Fila anterior de la posición inicial
     * @param columnaAnterior Columna anterior de la posición inicial
     * @param filaNueva       Nueva fila de la posición inicial
     * @param columnaNueva    Nueva columna de la posición inicial
     */
    public void mostrarExitoModificarInicio(int filaAnterior, int columnaAnterior,
            int filaNueva, int columnaNueva) {
        DiseñoConsola.printSuccess("Posición inicial actualizada con éxito:");
        DiseñoConsola.printBullet("Anterior: [" + filaAnterior + "," + columnaAnterior + "]");
        DiseñoConsola.printBullet("Nueva: [" + filaNueva + "," + columnaNueva + "]");
    }

    /**
     * Muestra mensaje de éxito general durante la edición.
     * 
     * @param mensaje Mensaje descriptivo de la operación exitosa
     */
    public void mostrarExito(String mensaje) {
        DiseñoConsola.printSuccess(mensaje);
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje de error general durante la edición.
     * 
     * @param mensaje Mensaje descriptivo del error
     */
    public void mostrarError(String mensaje) {
        DiseñoConsola.printError(mensaje);
        VistaConsola.pausar();
    }

    /**
     * Confirma si el usuario desea guardar los cambios antes de salir.
     * 
     * @return true si el usuario quiere guardar, false en caso contrario
     */
    public boolean confirmarGuardarCambios() {
        DiseñoConsola.printWarning("Hay cambios sin guardar.");
        String[] opciones = { "S", "N" };
        String respuesta = VistaConsola.leerOpcion("¿Deseas guardar antes de salir? (S/N): ", opciones);
        return respuesta.equalsIgnoreCase("S");
    }

    /**
     * Muestra mensaje de éxito al modificar atributos de una casilla.
     * 
     * @param fila    Fila de la casilla modificada
     * @param columna Columna de la casilla modificada
     * @param tipo    Tipo de casilla
     */
    public void mostrarExitoAtributosModificados(int fila, int columna, String tipo) {
        DiseñoConsola.printSuccess("Atributos de la casilla [" + fila + "," + columna + "] de tipo '" + tipo
                + "' modificados exitosamente.");
    }

    /**
     * Muestra mensaje de error al modificar atributos de una casilla.
     * 
     * @param fila    Fila de la casilla que se intentó modificar
     * @param columna Columna de la casilla que se intentó modificar
     * @param mensaje Mensaje de error
     */
    public void mostrarErrorAtributosModificados(int fila, int columna, String mensaje) {
        DiseñoConsola.printError("Error al modificar atributos de casilla [" + fila + "," + columna + "]: " + mensaje);
    }

    /**
     * Muestra opciones para un mapa actualmente cargado y solicita al usuario
     * que elija entre editarlo o seleccionar otro.
     * 
     * @param nombreMapaActual Nombre del mapa actualmente cargado
     * @return 1 para editar el mapa actual, 2 para seleccionar otro
     */
    public int consultarEdicionMapaActual(String nombreMapaActual) {
        DiseñoConsola.printSubHeader("MAPA ACTUALMENTE CARGADO");
        DiseñoConsola.printMessage("Actualmente tienes cargado el mapa: " + nombreMapaActual);
        DiseñoConsola.printMessage("¿Qué deseas hacer?");

        DiseñoConsola.printOption(1, "Editar el mapa actual (" + nombreMapaActual + ")");
        DiseñoConsola.printOption(2, "Seleccionar otro mapa");
        DiseñoConsola.printOption(3, "Cancelar");
        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Selecciona una opción: ", 1, 3);
    }

    /**
     * Muestra la lista de mapas disponibles y solicita al usuario que seleccione
     * uno.
     * 
     * @param mapasGuardados Array con los nombres de los mapas disponibles
     * @return El índice del mapa seleccionado (0-based), o -1 si se cancela
     */
    public int mostrarYSeleccionarMapas(String[] mapasGuardados) {
        if (mapasGuardados == null || mapasGuardados.length == 0) {
            mostrarError("No hay mapas guardados disponibles para editar.");
            return -1;
        }

        DiseñoConsola.printSubHeader("MAPAS DISPONIBLES PARA EDITAR");
        DiseñoConsola.printDivider();

        for (int i = 0; i < mapasGuardados.length; i++) {
            DiseñoConsola.printOption(i + 1, mapasGuardados[i]);
        }

        DiseñoConsola.printOption(0, "Cancelar");
        DiseñoConsola.printFooter();
        int seleccion = VistaConsola.leerEnteroEnRango(
                "Seleccione un mapa para editar (0 para cancelar): ",
                0, mapasGuardados.length);

        return seleccion - 1;
    }

    /**
     * Muestra un mensaje de mapa cargado con éxito
     * 
     * @param nombreMapa Nombre del mapa cargado
     */
    public void mostrarMapaCargadoExito(String nombreMapa) {
        DiseñoConsola.printSuccess("Mapa '" + nombreMapa + "' cargado correctamente para edición.");
        DiseñoConsola.pause();
    }

    /**
     * Muestra un mensaje de operación cancelada
     */
    public void mostrarOperacionCancelada() {
        DiseñoConsola.printMessage("Operación cancelada.");
        VistaConsola.pausar();
    }

    /**
     * Muestra un mensaje de éxito al guardar los cambios
     */
    public void mostrarExitoPosicionModificada(int fila, int columna, int nuevaFila, int nuevaColumna) {
        DiseñoConsola.printSuccess("Posición [" + fila + "," + columna + "] modificada con éxito a [" + nuevaFila + ","
                + nuevaColumna + "].");

    }

    /**
     * Muestra un mensaje de error al modificar una posición
     */
    public void mostrarErrorPosicionModificada(int fila, int columna, String string) {
        DiseñoConsola.printError("Error al modificar la posición [" + fila + "," + columna + "]: " + string);
    }

    public boolean confirmarSobreescribirMapa(String nombreMapa) {
        DiseñoConsola.printWarning("Ya existe un mapa con el nombre '" + nombreMapa + "'.");
        String[] opciones = { "S", "N" };
        String respuesta = VistaConsola.leerOpcion("¿Deseas sobreescribirlo? (S/N): ", opciones);
        return respuesta.equalsIgnoreCase("S");
    }
}

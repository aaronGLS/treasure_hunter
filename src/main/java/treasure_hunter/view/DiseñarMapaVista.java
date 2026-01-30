package treasure_hunter.view;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase encargada de manejar la interacción con el usuario para el diseño de
 * mapas.
 * Proporciona métodos para solicitar información y mostrar el estado del mapa.
 */
public class DiseñarMapaVista {

    private VisualizadorMapa visualizadorMapa;

    /**
     * Constructor de la clase que inicializa el visualizador del mapa.
     */
    public DiseñarMapaVista() {
        this.visualizadorMapa = new VisualizadorMapa();
    }

    /**
     * Muestra el título de la sección de diseño de mapa.
     */
    public void mostrarTituloDiseñoMapa() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("DISEÑO DE MAPA");
        DiseñoConsola.printMessage(
                "Bienvenido al asistente de diseño de mapas. A continuación, configura las dimensiones y elementos de tu mapa.",
                DiseñoConsola.ANSI_CYAN);
    }

    /**
     * Solicita al usuario que ingrese el número de filas del mapa.
     * 
     * @return El número de filas ingresado por el usuario.
     */
    public int solicitarFilas() {
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("CONFIGURACIÓN DE DIMENSIONES");
        DiseñoConsola.printBullet("Las filas determinan la altura vertical del mapa");
        return VistaConsola.leerEnteroEnRango("Introduzca el número de filas del mapa (3-20): ", 3, 20);
    }

    /**
     * Solicita al usuario que ingrese el número de columnas del mapa.
     * 
     * @return El número de columnas ingresado por el usuario.
     */
    public int solicitarColumnas() {
        DiseñoConsola.printBullet("Las columnas determinan la anchura horizontal del mapa");
        return VistaConsola.leerEnteroEnRango("Introduzca el número de columnas del mapa (3-20): ", 3, 20);
    }

    /**
     * Muestra un mensaje para definir la posición inicial del jugador.
     */
    public void mostrarSolicitudPosicionInicial() {
        DiseñoConsola.printSubHeader("POSICIÓN INICIAL DEL JUGADOR");
        DiseñoConsola.printMessage("Define dónde iniciará el jugador la aventura.", DiseñoConsola.ANSI_YELLOW);
        DiseñoConsola.printBullet("Esta casilla será el punto de partida y no podrá contener elementos especiales");
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra un mensaje para definir la posición del tesoro.
     */
    public void mostrarSolicitudPosicionTesoro() {
        DiseñoConsola.printSubHeader("POSICIÓN DEL TESORO");
        DiseñoConsola.printMessage("Define dónde se esconderá el tesoro que el jugador debe encontrar.",
                DiseñoConsola.ANSI_YELLOW);
        DiseñoConsola.printBullet("Esta casilla será el objetivo final del juego");
        DiseñoConsola.printFooter();
    }

    /**
     * Solicita al usuario una coordenada válida dentro de un rango.
     * 
     * @param tipo   El tipo de coordenada (fila o columna).
     * @param maximo El valor máximo permitido.
     * @return La coordenada ingresada por el usuario.
     */
    public int solicitarCoordenada(String tipo, int maximo) {
        return VistaConsola.leerEnteroEnRango("Introduzca " + tipo + " (0-" + (maximo - 1) + "): ", 0, maximo - 1);
    }

    /**
     * Muestra un mensaje de éxito al diseñar el mapa.
     */
    public void mostrarMensajeExito() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("MAPA DISEÑADO CON ÉXITO");
        DiseñoConsola.printSuccess("¡El mapa ha sido creado correctamente!");
        DiseñoConsola.printMessage("Tu mapa está listo para ser jugado.");
        DiseñoConsola.printFooter();
        DiseñoConsola.pause();
    }

    /**
     * Muestra un menú de opciones para la edición del mapa.
     * 
     * @return La opción seleccionada por el usuario.
     */
    public int mostrarOpcionesEdicionMapa() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("EDICIÓN DEL MAPA");

        DiseñoConsola.printOption(1, "Colocar casilla especial");
        DiseñoConsola.printOption(2, "Ver mapa actual");
        DiseñoConsola.printOption(3, "Finalizar edición");
        DiseñoConsola.printFooter();

        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 1, 3);
    }

    /**
     * Muestra el título para la sección de colocar casilla especial.
     */
    public void mostrarTituloCasillaEspecial() {
        DiseñoConsola.printHeader("COLOCAR CASILLA ESPECIAL");
        DiseñoConsola.printMessage("Las casillas especiales añaden elementos interesantes al juego:",
                DiseñoConsola.ANSI_CYAN);

        DiseñoConsola.printBullet("Trampa: Reduce la energía del personaje");
        DiseñoConsola.printBullet("Pista: Proporciona información útil al jugador");
        DiseñoConsola.printBullet("Teletransporte: Mueve al jugador a otra posición");
        DiseñoConsola.printBullet("Muro: Bloquea el paso del jugador");
        DiseñoConsola.printBullet("Energía: Recupera la energía del personaje");
        DiseñoConsola.printBullet("Enemigos: Presenta una batalla contra enemigos");

        DiseñoConsola.printDivider();
    }

    /**
     * Solicita al usuario que ingrese el tipo de casilla especial.
     * Valida que el tipo ingresado sea uno de los permitidos.
     * 
     * @return El tipo de casilla especial ingresado por el usuario.
     */
    public String solicitarTipoCasilla() {
        String[] opciones = { "trampa", "pista", "teletransporte", "muro", "energia", "enemigos" };
        DiseñoConsola.printMessage("Seleccione el tipo de casilla que desea colocar:", DiseñoConsola.ANSI_YELLOW);

        for (int i = 0; i < opciones.length; i++) {
            DiseñoConsola.printOption(i + 1, opciones[i]);
        }

        DiseñoConsola.printOption(0, "Cancelar", true);
        DiseñoConsola.printFooter();
        int seleccion = VistaConsola.leerEnteroEnRango("Seleccione el tipo (1-6): ", 0, 6);

        if (seleccion == 0) {
            return "";
        }

        return opciones[seleccion - 1];
    }

    /**
     * Muestra un mensaje para introducir las coordenadas de una casilla.
     */
    public void mostrarSolicitudCoordenadas() {
        DiseñoConsola.printSubHeader("COORDENADAS DE LA CASILLA");
        DiseñoConsola.printMessage("Indique la posición donde desea colocar la casilla especial:",
                DiseñoConsola.ANSI_CYAN);
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra un mensaje de error al tratar de modificar una casilla protegida.
     */
    public void mostrarErrorCasillaProtegida() {
        DiseñoConsola.printError("No se puede modificar la casilla inicial o de tesoro.");
        DiseñoConsola.printMessage("Estas posiciones son especiales y deben mantener su función original.");
    }

    /**
     * Muestra un mensaje de error cuando el tipo de casilla no es válido.
     */
    public void mostrarErrorTipoCasilla() {
        DiseñoConsola.printError("Tipo de casilla no válido.");
        DiseñoConsola.printMessage("Por favor, seleccione uno de los tipos disponibles.");
    }

    /**
     * Muestra un mensaje de éxito al colocar una casilla especial.
     * 
     * @param fila    La fila donde se colocó la casilla.
     * @param columna La columna donde se colocó la casilla.
     */
    public void mostrarExitoCasillaColocada(int fila, int columna) {
        DiseñoConsola.printSuccess("Casilla colocada con éxito en la posición [" + fila + "," + columna + "]");
        VistaConsola.pausar();
    }

    /**
     * Muestra un mensaje de error al colocar una casilla especial.
     * 
     * @param fila    La fila donde se intentó colocar la casilla.
     * @param columna La columna donde se intentó colocar la casilla.
     */
    public void mostrarErrorCasillaColocada(int fila, int columna) {
        DiseñoConsola.printError("Error al colocar la casilla en la posición [" + fila + "," + columna + "]");
        DiseñoConsola.printMessage(
                "Verifique que las coordenadas sean válidas y que no haya conflictos con otros elementos del mapa.");
    }

    /**
     * Muestra una representación visual del mapa actual.
     * 
     * @param matriz   La matriz de casillas que representa el mapa.
     * @param filas    El número de filas del mapa.
     * @param columnas El número de columnas del mapa.
     */
    public void mostrarMapaActual(Casilla[][] matriz, int filas, int columnas, Personaje jugador) {
        DiseñoConsola.printHeader("VISUALIZACIÓN DEL MAPA");
        DiseñoConsola.printMessage("A continuación se muestra el estado actual del mapa:", DiseñoConsola.ANSI_CYAN);
        DiseñoConsola.printFooter();
        visualizadorMapa.mostrarMapa(matriz, filas, columnas, jugador);
    }

    /**
     * Muestra un mensaje de error genérico durante el diseño del mapa.
     * 
     * @param mensaje El mensaje de error a mostrar.
     */
    public void mostrarErrorDiseño(String mensaje) {
        DiseñoConsola.printError("Error al diseñar el mapa: " + mensaje);
        DiseñoConsola.printMessage("Intente de nuevo o contacte al administrador del sistema si el problema persiste.");
    }

    /**
     * Pregunta al usuario si desea continuar intentando guardar el mapa.
     * 
     * @return true si desea continuar, false si desea cancelar
     */
    public boolean preguntarSiContinuarGuardando() {
        DiseñoConsola.printWarning("El guardado no se completó correctamente.");
        String[] opciones = { "S", "N" };
        String respuesta = VistaConsola.leerOpcion("¿Desea intentar guardar de nuevo? (S/N): ", opciones);
        return respuesta.equalsIgnoreCase("S");
    }
}

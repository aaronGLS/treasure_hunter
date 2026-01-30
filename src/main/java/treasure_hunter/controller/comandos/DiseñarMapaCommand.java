package treasure_hunter.controller.comandos;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.fabrica.FabricaCasilla;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.view.DiseñarMapaVista;
import treasure_hunter.view.GuardarMapaVista;

/**
 * Comando que encapsula la acción de diseñar o editar un mapa de juego.
 * Implementa el patrón Command para la operación de diseño del mapa.
 */
public class DiseñarMapaCommand implements AbstractCommand {

    private GestorJuego juego;
    private DiseñarMapaVista vista;
    private GuardarMapaVista vistaGuardar;

    /**
     * Constructor que inicializa las dependencias necesarias.
     */
    public DiseñarMapaCommand() {
        this.juego = GestorJuego.getInstancia();
        this.vista = new DiseñarMapaVista();
        this.vistaGuardar = new GuardarMapaVista();
    }

    /**
     * Ejecuta la acción de diseño del mapa, permitiendo al usuario
     * configurar las dimensiones y casillas del mapa de juego.
     * 
     * @return true si el mapa se diseñó correctamente, false en caso contrario.
     */
    @Override
    public boolean ejecutar() {
        try {
            vista.mostrarTituloDiseñoMapa();
            int filas = vista.solicitarFilas();
            int columnas = vista.solicitarColumnas();

            vista.mostrarSolicitudPosicionInicial();
            int posInicialFila = vista.solicitarCoordenada("fila", filas);
            int posInicialColumna = vista.solicitarCoordenada("columna", columnas);

            vista.mostrarSolicitudPosicionTesoro();
            int tesoroFila = vista.solicitarCoordenada("fila", filas);
            int tesoroColumna = vista.solicitarCoordenada("columna", columnas);

            juego.crearMapa(filas, columnas, posInicialFila, posInicialColumna, tesoroFila, tesoroColumna);

            boolean mapaGuardado = configurarCasillas();

            if (mapaGuardado) {
                vista.mostrarMensajeExito();
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            vista.mostrarErrorDiseño(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Solicita al usuario configurar las casillas del mapa.
     * 
     * @return true si el mapa se guardó correctamente, false en caso contrario
     */
    private boolean configurarCasillas() {
        int filas = juego.getMapa().getFilas();
        int columnas = juego.getMapa().getColumnas();
        int posInicialFila = juego.getMapa().getPosInicialFila();
        int posInicialColumna = juego.getMapa().getPosInicialColumna();
        int tesoroFila = juego.getMapa().getTesoroFila();
        int tesoroColumna = juego.getMapa().getTesoroColumna();
        Casilla[][] matriz = juego.getMapa().getMatrizCasillas();
        Personaje jugador = new Personaje();

        juego.getMapa().inicializarMapa("normal");
        juego.configurarCasilla("tesoro", tesoroFila, tesoroColumna);

        boolean seguirEditando = true;
        boolean mapaGuardado = false;

        while (seguirEditando) {
            int opcion = vista.mostrarOpcionesEdicionMapa();
            switch (opcion) {
                case 1:
                    colocarCasillaEspecial(jugador, matriz, filas, columnas, posInicialFila, posInicialColumna,
                            tesoroFila,
                            tesoroColumna);
                    break;
                case 2:
                    vista.mostrarMapaActual(matriz, filas, columnas, jugador);
                    break;
                case 3:
                    seguirEditando = false;
                    mapaGuardado = preguntarGuardarMapa();
                    break;
                default:
                    VistaConsola.mostrarMensajeLinea("Opción no válida.");
            }
        }

        return mapaGuardado;
    }

    /**
     * Permite al usuario colocar una casilla especial en el mapa.
     */
    private void colocarCasillaEspecial(Personaje jugador, Casilla[][] matriz, int filas, int columnas,
            int posInicialFila, int posInicialColumna,
            int tesoroFila, int tesoroColumna) {

        vista.mostrarTituloCasillaEspecial();
        String tipo = vista.solicitarTipoCasilla();

        if (tipo == null || tipo.trim().isEmpty()) {
            return;
        }

        if (!FabricaCasilla.esTipoCasillaValido(tipo)) {
            vista.mostrarErrorTipoCasilla();
            return;
        }

        vista.mostrarMapaActual(matriz, filas, columnas, jugador);
        vista.mostrarSolicitudCoordenadas();
        int fila = vista.solicitarCoordenada("fila", filas);
        int columna = vista.solicitarCoordenada("columna", columnas);

        if ((fila == posInicialFila && columna == posInicialColumna) ||
                (fila == tesoroFila && columna == tesoroColumna)) {
            vista.mostrarErrorCasillaProtegida();
            return;
        }

        boolean exito = juego.configurarCasilla(tipo, fila, columna);
        if (exito) {
            vista.mostrarExitoCasillaColocada(fila, columna);
        } else {
            vista.mostrarErrorCasillaColocada(fila, columna);
        }
    }

    /**
     * Ejecuta la operación de guardado del mapa después de diseñarlo.
     * El guardado es obligatorio para conservar el trabajo realizado.
     * 
     * @return true si el mapa se guardó correctamente, false en caso contrario
     */
    private boolean preguntarGuardarMapa() {
        VistaConsola.mostrarMensajeLinea("\nPara finalizar el diseño, debe guardar el mapa:");
        VistaConsola.pausar();

        boolean guardadoExitoso = false;
        boolean continuarIntentando = true;
        int intentos = 0;
        final int MAX_INTENTOS = 3;

        while (!guardadoExitoso && continuarIntentando && intentos < MAX_INTENTOS) {
            guardadoExitoso = guardarMapaDiseñado();

            if (!guardadoExitoso) {
                continuarIntentando = vista.preguntarSiContinuarGuardando();
                if (!continuarIntentando) {
                    VistaConsola.mostrarMensajeLinea("Proceso de guardado cancelado. Volviendo al menú principal...");
                    VistaConsola.pausar();
                    break;
                }
            }
            intentos++;
        }

        if (!guardadoExitoso && intentos >= MAX_INTENTOS) {
            VistaConsola.mostrarMensajeLinea("Número máximo de intentos alcanzado. Volviendo al menú principal...");
            VistaConsola.pausar();
        }

        return guardadoExitoso;
    }

    /**
     * Guarda el mapa diseñado por el usuario en un archivo.
     * 
     * @return true si el guardado fue exitoso, false en caso contrario
     */
    private boolean guardarMapaDiseñado() {
        vistaGuardar.mostrarTituloGuardarMapa();
        String nombreMapa = vistaGuardar.solicitarNombreMapa();

        if (nombreMapa == null || nombreMapa.trim().isEmpty()) {
            vistaGuardar.mostrarErrorGuardado("El nombre del mapa no puede estar vacío.");
            return false;
        }

        if (existeMapaGuardado(nombreMapa)) {
            boolean sobrescribir = vistaGuardar.confirmarSobrescritura(nombreMapa);
            if (!sobrescribir) {
                VistaConsola.mostrarMensajeLinea("Operación de guardado cancelada.");
                return false;
            }
        }

        boolean guardadoExitoso = juego.guardarMapaDiseñado(nombreMapa);

        if (guardadoExitoso) {
            vistaGuardar.mostrarExitoGuardado(nombreMapa);
            return true;
        } else {
            vistaGuardar.mostrarErrorGuardado("Error al guardar el mapa. Por favor, inténtelo de nuevo.");
            return false;
        }
    }

    /**
     * Verifica si un mapa con el nombre indicado ya existe.
     * 
     * @param nombreMapa Nombre del mapa a verificar
     * @return true si el mapa existe, false en caso contrario
     */
    private boolean existeMapaGuardado(String nombreMapa) {
        String[] mapasGuardados = juego.listarMapasGuardados();
        if (mapasGuardados != null) {
            for (String mapa : mapasGuardados) {
                if (mapa.equalsIgnoreCase(nombreMapa)) {
                    return true;
                }
            }
        }
        return false;
    }
}

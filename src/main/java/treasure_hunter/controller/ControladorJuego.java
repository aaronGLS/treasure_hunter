package treasure_hunter.controller;

import treasure_hunter.controller.comandos.*;
import treasure_hunter.controller.comandos.GenerarReporteCommand.TipoReporte;
import treasure_hunter.controller.comandos.VerPistaCommand.TipoPista;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.view.VisualizadorMapa;
import treasure_hunter.view.menus.*;

/**
 * Controlador principal del juego que coordina todas las operaciones.
 * - Actúa como punto de entrada y controla el flujo general del juego.
 * - Se encarga de mostrar los menús y delegar las acciones a los comandos.
 * - También se encarga de manejar la salida del juego.
 */
public class ControladorJuego {
    private GestorJuego gestorJuego;
    private MenuPrincipal menuPrincipal;
    private MenuJuego menuJuego;
    private MenuMapaPredefinido menuMapaPredefinido;
    private MenuReportes menuReportes;
    private VisualizadorMapa visualizadorMapa;
    private boolean salir;

    /**
     * Constructor del controlador del juego.
     * - Inicializa los componentes necesarios para el funcionamiento del juego.
     * - Se encarga de crear las instancias de los menús y el gestor del juego.
     * - También inicializa el visualizador de mapas y establece la bandera de
     * salida.
     */
    public ControladorJuego() {
        gestorJuego = GestorJuego.getInstancia();
        menuPrincipal = new MenuPrincipal();
        menuJuego = new MenuJuego();
        menuMapaPredefinido = new MenuMapaPredefinido();
        menuReportes = new MenuReportes();
        visualizadorMapa = new VisualizadorMapa();
        salir = false;
    }

    /**
     * Inicia el juego y maneja el bucle principal.
     * Muestra el menú principal y el menú de juego según sea necesario.
     */
    public void iniciarJuego() {
        VistaConsola.mostrarMensajeLinea("¡Bienvenido a Treasure Hunter!");

        while (!salir) {
            if (!gestorJuego.isPartidaIniciada()) {
                manejarMenuPrincipal();
            } else {
                if (gestorJuego.isPartidaTerminada()) {
                    mostrarResultadoPartida();
                    gestorJuego.finalizarPartida();
                    continue;
                }
                manejarMenuJuego();
            }
        }

        VistaConsola.cerrarScanner();
    }

    /**
     * Maneja las opciones del menú principal.
     */
    private void manejarMenuPrincipal() {
        int opcion = menuPrincipal.mostrarMenu();

        switch (opcion) {
            case 1:
                iniciarPartidaConMapaPredefinido();
                break;
            case 2:
                cargarPartida();
                break;
            case 3:
                mostrarMenuReportes();
                break;
            case 4:
                diseñarMapa();
                break;
            case 5:
                editarMapa();
                break;
            case 6:
                VistaConsola.mostrarMensajeLinea("¡Gracias por jugar Treasure Hunter! Hasta la vista Beibi.");
                salir = true;
                break;
        }
    }

    /**
     * Maneja las opciones del menú de juego.
     */
    private void manejarMenuJuego() {
        VistaConsola.limpiarPantalla();
        mostrarMapaSinTitulo();
        int opcion = menuJuego.mostrarMenu();

        switch (opcion) {
            case 1:
                moverPersonaje();
                break;
            case 2:
                verEstadoPersonaje();
                break;
            case 3:
                verUltimaPista();
                break;
            case 4:
                verTodasLasPistas();
                break;
            case 5:
                guardarPartida();
                break;
            case 6:
                cargarPartida();
                break;
            case 7:
                mostrarMapa();
                break;
            case 8:
                VistaConsola.mostrarMensaje("¿Está seguro de que desea abandonar la partida actual? (s/n): ");
                String respuesta = VistaConsola.leerCadena().toLowerCase();
                if (respuesta.equals("s")) {
                    gestorJuego.finalizarPartida();
                    return;
                }
                break;
        }
    }

    /**
     * Inicia una partida con un mapa predefinido.
     * Implementa bucles de validación para mejorar la experiencia de usuario.
     */
    private void iniciarPartidaConMapaPredefinido() {
        String[] mapasDisponibles = gestorJuego.listarMapasGuardados();
        menuMapaPredefinido.mostrarMenu();
        int seleccion = menuMapaPredefinido.seleccionarMapa(mapasDisponibles);

        if (seleccion == 0) {
            return;
        }

        String nombreMapa = mapasDisponibles[seleccion - 1];
        String nombre = "";
        boolean nombrePersonajeValido = false;

        while (!nombrePersonajeValido) {
            nombre = menuMapaPredefinido.obtenerDatosPersonaje();

            if (gestorJuego.existePersonajeConNombre(nombre)) {
                DiseñoConsola.printError("Ya existe un personaje con el nombre: " + nombre);
                DiseñoConsola.printMessage("Por favor, intente con otro nombre de personaje.");
                VistaConsola.pausar();
                continue;
            }

            nombrePersonajeValido = true;
            boolean nombrePartidaValido = false;
            String nombrePartida = "";

            while (!nombrePartidaValido) {
                nombrePartida = menuMapaPredefinido.obtenerNombrePartida();

                if (gestorJuego.existePartidaConNombre(nombrePartida)) {
                    DiseñoConsola.printError("Ya existe una partida con el nombre: " + nombrePartida);
                    DiseñoConsola.printMessage("Por favor, intente con otro nombre para la partida.");
                    VistaConsola.pausar();
                } else {
                    nombrePartidaValido = true;
                }
            }

            boolean exito = gestorJuego.iniciarJuegoConMapa(
                    nombre,
                    nombreMapa,
                    nombrePartida);

            if (exito) {
                menuMapaPredefinido.mostrarMensajeExito();
            } else {
                menuMapaPredefinido.mostrarMensajeError();
                nombrePersonajeValido = false;
            }
        }

    }

    /**
     * Carga una partida guardada.
     * Delega toda la responsabilidad al CargarPartidaCommand.
     */
    private void cargarPartida() {
        AbstractCommand cargarCmd = new CargarPartidaCommand();
        cargarCmd.ejecutar();
    }

    /**
     * Muestra los reportes disponibles y maneja la selección.
     */
    private void mostrarMenuReportes() {
        int opcion = menuReportes.mostrarMenu();

        if (opcion >= 1 && opcion <= 3) {
            TipoReporte tipo = null;
            switch (opcion) {
                case 1:
                    tipo = TipoReporte.POR_MOVIMIENTOS;
                    break;
                case 2:
                    tipo = TipoReporte.POR_BATALLAS_GANADAS;
                    break;
                case 3:
                    tipo = TipoReporte.DE_DERROTAS;
                    break;
            }

            if (tipo != null) {
                AbstractCommand reporteCmd = new GenerarReporteCommand(tipo);
                reporteCmd.ejecutar();
                VistaConsola.pausar();
            }
        }
    }

    /**
     * Inicia el proceso de diseño de mapa.
     */
    private void diseñarMapa() {
        AbstractCommand diseñarMapaCmd = new DiseñarMapaCommand();
        diseñarMapaCmd.ejecutar();
    }

    /**
     * Inicia el proceso de edición de mapa.
     */
    private void editarMapa() {
        AbstractCommand editarMapaCmd = new EditarMapaCommand();
        editarMapaCmd.ejecutar();
    }

    /**
     * Maneja la acción de mover al personaje.
     */
    private void moverPersonaje() {
        String direccion = menuJuego.seleccionarDireccion();
        if (direccion == null) {
            return;
        }

        AbstractCommand moverCmd = new MoverCommand(direccion);
        moverCmd.ejecutar();
    }

    /**
     * Muestra el estado del personaje.
     */
    private void verEstadoPersonaje() {
        AbstractCommand estadoCmd = new VerEstadoCommand();
        estadoCmd.ejecutar();
        VistaConsola.pausar();
    }

    /**
     * Muestra solo la última pista obtenida por el jugador.
     */
    private void verUltimaPista() {
        AbstractCommand pistaCmd = new VerPistaCommand(TipoPista.ULTIMA_PISTA);
        pistaCmd.ejecutar();
        VistaConsola.pausar();
    }

    /**
     * Muestra todas las pistas acumuladas por el jugador.
     */
    private void verTodasLasPistas() {
        AbstractCommand pistaCmd = new VerPistaCommand(TipoPista.TODAS_PISTAS);
        pistaCmd.ejecutar();
        VistaConsola.pausar();
    }

    /**
     * Guarda la partida actual.
     */
    private void guardarPartida() {
        AbstractCommand guardarCmd = new GuardarPartidaCommand();
        guardarCmd.ejecutar();
    }

    /**
     * Muestra el mapa del juego.
     */
    private void mostrarMapa() {
        if (gestorJuego.getMapa() == null || !gestorJuego.isPartidaIniciada()) {
            VistaConsola.mostrarMensajeLinea("No hay un mapa disponible para mostrar.");
            return;
        }

        Personaje personaje = gestorJuego.getPersonaje();
        visualizadorMapa.mostrarMapa(
                gestorJuego.getMapa().getMatrizCasillas(),
                gestorJuego.getMapa().getFilas(),
                gestorJuego.getMapa().getColumnas(), personaje);
    }

    /**
     * Muestra el mapa del juego sin título.
     */
    private void mostrarMapaSinTitulo() {
        if (gestorJuego.getMapa() == null || !gestorJuego.isPartidaIniciada()) {
            VistaConsola.mostrarMensajeLinea("No hay un mapa disponible para mostrar.");
            return;
        }

        Personaje personaje = gestorJuego.getPersonaje();
        visualizadorMapa.mostrarMapaSinTitulo(
                gestorJuego.getMapa().getMatrizCasillas(),
                gestorJuego.getMapa().getFilas(),
                gestorJuego.getMapa().getColumnas(), personaje);
    }

    /**
     * Muestra el resultado de la partida.
     */
    private void mostrarResultadoPartida() {
        menuJuego.mostrarResultadoPartida();
    }
}
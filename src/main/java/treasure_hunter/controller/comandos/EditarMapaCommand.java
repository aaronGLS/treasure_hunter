package treasure_hunter.controller.comandos;

import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.entidades.casillas.CasillaNormal;
import treasure_hunter.model.fabrica.FabricaCasilla;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.view.EditarMapaVista;

/**
 * Comando que encapsula la acción de editar un mapa existente.
 * Permite modificar las casillas, la posición del tesoro y la posición inicial
 * de un mapa previamente creado o cargado.
 * Implementa el patrón Command para la operación de edición del mapa.
 */
public class EditarMapaCommand implements AbstractCommand {

    private GestorJuego juego;
    private EditarMapaVista vista;
    private boolean hayModificaciones;

    /**
     * Constructor que inicializa las dependencias necesarias.
     * - Obtiene la instancia del gestor del juego.
     * - Crea una instancia de la vista de edición de mapas.
     * - Establece la bandera de modificación a falso.
     */
    public EditarMapaCommand() {
        this.juego = GestorJuego.getInstancia();
        this.vista = new EditarMapaVista();
        this.hayModificaciones = false;
    }

    /**
     * Ejecuta la acción de edición del mapa, permitiendo al usuario
     * modificar las casillas y posiciones especiales del mapa actual.
     * 
     * @return true si la edición se completó correctamente, false en caso
     *         contrario.
     */
    @Override
    public boolean ejecutar() {
        try {
            vista.mostrarTituloEditarMapa();

            if (!seleccionarMapaParaEditar()) {
                VistaConsola.pausar();
                return false;
            }

            Mapa mapa = juego.getMapa();
            if (mapa == null) {
                vista.mostrarError("No se pudo obtener el mapa para editar.");
                return false;
            }

            if (!juego.puedeEditarMapa()) {
                vista.mostrarError("No se puede editar el mapa mientras hay una partida en curso.");
                return false;
            }

            String nombreMapa = juego.getNombreMapaActual() != null ? juego.getNombreMapaActual() : "Sin nombre";

            boolean seguirEditando = true;
            while (seguirEditando) {
                vista.mostrarInformacionMapa(nombreMapa, mapa.getFilas(), mapa.getColumnas());

                int opcion = vista.mostrarOpcionesEdicionMapa();

                switch (opcion) {
                    case 1:
                        cambiarTipoCasilla(mapa);
                        break;
                    case 2:
                        modificarAtributosCasilla(mapa);
                        break;
                    case 3:
                        modificarPosicionCasilla(mapa);
                        break;
                    case 4:
                        modificarPosicionTesoro(mapa);
                        break;
                    case 5:
                        modificarPosicionInicial(mapa);
                        break;
                    case 6:
                        visualizarMapa(mapa);
                        break;
                    case 7:
                        guardarCambios();
                        break;
                    case 8:
                        seguirEditando = !salirEditor();
                        break;
                }
            }

            return true;
        } catch (Exception e) {
            vista.mostrarError("Error inesperado durante la edición: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Permite al usuario seleccionar un mapa para editar de la lista de mapas
     * guardados o continuar con el mapa actualmente cargado.
     * 
     * @return true si se ha seleccionado correctamente un mapa para editar, false
     *         en caso contrario
     */
    private boolean seleccionarMapaParaEditar() {
        if (juego.tieneMapaCreado()) {
            String nombreMapaActual = juego.getNombreMapaActual() != null ? juego.getNombreMapaActual() : "Sin nombre";
            int opcion = vista.consultarEdicionMapaActual(nombreMapaActual);

            if (opcion == 1) {
                return true;
            } else if (opcion != 2) {
                vista.mostrarError("Opción no válida.");
                return false;
            }
        }
        String[] mapasGuardados = juego.listarMapasGuardados();
        int seleccion = vista.mostrarYSeleccionarMapas(mapasGuardados);

        if (seleccion < 0) {
            return false;
        }

        if (seleccion == mapasGuardados.length) {
            vista.mostrarOperacionCancelada();
            return false;
        }
        String nombreMapaSeleccionado = mapasGuardados[seleccion];

        boolean exito = juego.seleccionarMapaParaEditar(nombreMapaSeleccionado);

        if (!exito) {
            vista.mostrarError("Error al cargar el mapa seleccionado.");
            return false;
        }

        vista.mostrarMapaCargadoExito(nombreMapaSeleccionado);
        return true;
    }

    /**
     * Permite al usuario cambiar el tipo de una casilla específica del mapa.
     * 
     * @param mapa El mapa que se está editando
     */
    private void cambiarTipoCasilla(Mapa mapa) {
        try {
            visualizarMapa(mapa);
            int[] coords = vista.solicitarCoordenadas("Selecciona la casilla a modificar:",
                    mapa.getFilas(), mapa.getColumnas());
            int fila = coords[0];
            int columna = coords[1];

            if (juego.esCasillaEspecial(fila, columna)) {
                vista.mostrarErrorCoordenadaProtegida(
                        "No puedes modificar directamente las casillas de inicio o tesoro.");
                VistaConsola.pausar();
                return;
            }

            String tipoCasilla = vista.solicitarTipoCasilla();

            if (tipoCasilla == null || tipoCasilla.isEmpty()) {
                VistaConsola.pausar();
                return;

            }

            if (!FabricaCasilla.esTipoCasillaValido(tipoCasilla)) {
                vista.mostrarErrorCasillaModificada(fila, columna, "Tipo de casilla inválido.");
                VistaConsola.pausar();
                return;
            }

            boolean exito = juego.configurarCasilla(tipoCasilla, fila, columna);

            if (exito) {
                vista.mostrarExitoCasillaModificada(fila, columna, tipoCasilla);
                hayModificaciones = true;
            } else {
                vista.mostrarErrorCasillaModificada(fila, columna, "No se pudo configurar la casilla.");
            }

            VistaConsola.pausar();
        } catch (Exception e) {
            vista.mostrarError("Error al intentar cambiar el tipo de casilla: " + e.getMessage());
        }
    }

    /**
     * Permite al usuario modificar la posición de una casilla específica del mapa.
     * 
     * @param mapa El mapa que se está editando
     */
    private void modificarPosicionCasilla(Mapa mapa) {
        try {
            visualizarMapa(mapa);

            int[] coords = vista.solicitarCoordenadas("Selecciona la casilla cuya posición deseas modificar:",
                    mapa.getFilas(), mapa.getColumnas());
            int fila = coords[0];
            int columna = coords[1];

            if (juego.esCasillaEspecial(fila, columna)) {
                vista.mostrarErrorCoordenadaProtegida(
                        "No puedes modificar directamente las casillas de inicio o tesoro.");
                return;
            }

            if (mapa.getMatrizCasillas()[fila][columna] instanceof CasillaNormal) {
                vista.mostrarError("No puedes modificar la posición de una casilla normal.");
                return;

            }

            int[] nuevaPosicion = vista.solicitarCoordenadas("Ingresa la NUEVA posición de la casilla:",
                    mapa.getFilas(), mapa.getColumnas());
            int nuevaFila = nuevaPosicion[0];
            int nuevaColumna = nuevaPosicion[1];

            boolean exito = juego.moverCasilla(fila, columna, nuevaFila, nuevaColumna);

            if (exito) {
                vista.mostrarExitoPosicionModificada(fila, columna, nuevaFila, nuevaColumna);
                hayModificaciones = true;
            } else {
                vista.mostrarErrorPosicionModificada(fila, columna, "No se pudo mover la casilla.");
            }

            VistaConsola.pausar();
        } catch (Exception e) {
            vista.mostrarError("Error al intentar modificar la posición de la casilla: " + e.getMessage());
        }
    }

    /**
     * Permite al usuario modificar los atributos específicos de una casilla sin
     * cambiar su tipo.
     * 
     * @param mapa El mapa que se está editando
     */
    private void modificarAtributosCasilla(Mapa mapa) {
        try {
            visualizarMapa(mapa);

            int[] coords = vista.solicitarCoordenadas("Selecciona la casilla cuyos atributos deseas modificar:",
                    mapa.getFilas(), mapa.getColumnas());
            int fila = coords[0];
            int columna = coords[1];

            boolean exito = juego.modificarAtributosCasilla(fila, columna);

            if (exito) {
                Casilla casilla = mapa.getMatrizCasillas()[fila][columna];
                vista.mostrarExitoAtributosModificados(fila, columna, casilla.getTipo());
                hayModificaciones = true;
            } else {
                vista.mostrarErrorAtributosModificados(fila, columna,
                        "No se pudieron modificar los atributos de la casilla.");
            }

            VistaConsola.pausar();
        } catch (Exception e) {
            vista.mostrarError("Error al intentar modificar atributos de casilla: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Permite al usuario modificar la posición del tesoro en el mapa.
     * 
     * @param mapa El mapa que se está editando
     */
    private void modificarPosicionTesoro(Mapa mapa) {
        try {
            visualizarMapa(mapa);
            int tesoroFilaAnterior = mapa.getTesoroFila();
            int tesoroColumnaAnterior = mapa.getTesoroColumna();
            VistaConsola.mostrarMensajeLinea("\nPosición actual del tesoro: [" +
                    tesoroFilaAnterior + "," + tesoroColumnaAnterior + "]");
            int[] coords = vista.solicitarCoordenadas("Ingresa la NUEVA posición del tesoro:",
                    mapa.getFilas(), mapa.getColumnas());
            int nuevaFila = coords[0];
            int nuevaColumna = coords[1];

            boolean exito = juego.moverTesoroMapa(nuevaFila, nuevaColumna);

            if (exito) {
                vista.mostrarExitoModificarTesoro(tesoroFilaAnterior, tesoroColumnaAnterior,
                        nuevaFila, nuevaColumna);
                hayModificaciones = true;
            } else {
                vista.mostrarError("No se pudo mover el tesoro a la nueva posición.");
            }

            VistaConsola.pausar();
        } catch (Exception e) {
            vista.mostrarError("Error al intentar modificar la posición del tesoro: " + e.getMessage());
        }
    }

    /**
     * Permite al usuario modificar la posición inicial en el mapa.
     * 
     * @param mapa El mapa que se está editando
     */
    private void modificarPosicionInicial(Mapa mapa) {
        try {
            visualizarMapa(mapa);
            int inicioFilaAnterior = mapa.getPosInicialFila();
            int inicioColumnaAnterior = mapa.getPosInicialColumna();
            VistaConsola.mostrarMensajeLinea("\nPosición inicial actual: [" +
                    inicioFilaAnterior + "," + inicioColumnaAnterior + "]");
            int[] coords = vista.solicitarCoordenadas("Ingresa la NUEVA posición inicial:",
                    mapa.getFilas(), mapa.getColumnas());
            int nuevaFila = coords[0];
            int nuevaColumna = coords[1];

            boolean exito = juego.moverPosicionInicialMapa(nuevaFila, nuevaColumna);

            if (exito) {
                vista.mostrarExitoModificarInicio(inicioFilaAnterior, inicioColumnaAnterior,
                        nuevaFila, nuevaColumna);
                hayModificaciones = true;
            } else {
                vista.mostrarError("No se pudo mover la posición inicial a la nueva ubicación.");
            }

            VistaConsola.pausar();
        } catch (Exception e) {
            vista.mostrarError("Error al intentar modificar la posición inicial: " + e.getMessage());
        }
    }

    /**
     * Muestra el estado actual del mapa en la consola.
     * 
     * @param mapa El mapa que se está visualizando
     */
    private void visualizarMapa(Mapa mapa) {
        Personaje jugador = new Personaje();
        jugador.setPosFila(mapa.getPosInicialFila());
        jugador.setPosColumna(mapa.getPosInicialColumna());
        vista.mostrarMapaActual(jugador, mapa.getMatrizCasillas(),
                mapa.getFilas(), mapa.getColumnas(),
                mapa.getPosInicialFila(), mapa.getPosInicialColumna(),
                mapa.getTesoroFila(), mapa.getTesoroColumna());
    }

    /**
     * Guarda los cambios realizados al mapa usando el nombre actual del mapa.
     */
    private void guardarCambios() {
        try {
            if (!hayModificaciones) {
                vista.mostrarExito("No hay cambios que guardar.");
                return;
            }

            String nombreMapa;

            do {
                nombreMapa = juego.getNombreMapaActual();

                if (nombreMapa == null || nombreMapa.isEmpty()) {
                    VistaConsola.mostrarMensaje(
                            "\nEste mapa no tiene nombre. Introduzca un nombre para guardar el mapa: " + DiseñoConsola.ANSI_CHARTREUSE);
                    nombreMapa = VistaConsola.leerCadena();

                    if (nombreMapa == null || nombreMapa.isEmpty()) {
                        vista.mostrarError("El nombre del mapa no puede estar vacío.");
                        return;
                    }

                    if (juego.getGestorPersistencia().existeMapaGuardado(nombreMapa)) {
                        boolean confirmar = vista.confirmarSobreescribirMapa(nombreMapa);
                        if (!confirmar) {
                            vista.mostrarOperacionCancelada();
                            return;
                        }

                    }
                }

            } while ((nombreMapa == null || nombreMapa.isEmpty())
                    && !juego.getGestorPersistencia().existeMapaGuardado(nombreMapa));

            boolean exito = juego.guardarMapaDiseñado(nombreMapa);

            if (exito) {
                hayModificaciones = false;
                vista.mostrarExito("Mapa guardado exitosamente como '" + nombreMapa + "'.");
            } else {
                vista.mostrarError("No se pudieron guardar los cambios del mapa.");
            }

        } catch (Exception e) {
            vista.mostrarError("Error al guardar cambios: " + e.getMessage());
        }
    }

    /**
     * Maneja el proceso de salida del editor.
     * 
     * @return true para confirmar la salida, false para cancelarla
     */
    private boolean salirEditor() {
        if (hayModificaciones) {
            boolean guardar = vista.confirmarGuardarCambios();
            if (guardar) {
                guardarCambios();
            }
        }
        return true;
    }
}

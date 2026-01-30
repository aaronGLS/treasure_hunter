package treasure_hunter.model.fabrica;

import treasure_hunter.model.entidades.casillas.*;
import treasure_hunter.view.EditorCasillaVista;

/**
 * Clase que permite modificar atributos específicos de casillas existentes
 * sin necesidad de recrear el objeto completo.
 * Complementa a FabricaCasilla permitiendo la edición de propiedades.
 */
public class EditorCasilla {

    private EditorCasillaVista vista;

    /**
     * Constructor que inicializa el editor con su vista correspondiente
     */
    public EditorCasilla() {
        this.vista = new EditorCasillaVista();
    }

    /**
     * Constructor que permite inyectar una vista específica
     * 
     * @param vista Vista para la interacción con el usuario
     */
    public EditorCasilla(EditorCasillaVista vista) {
        this.vista = vista;
    }

    /**
     * Identifica y modifica una casilla existente según su tipo.
     *
     * @param casilla Casilla a modificar
     * @return true si la modificación fue exitosa
     */
    public boolean modificarCasilla(Casilla casilla) {
        if (casilla == null) {
            vista.mostrarError("La casilla no puede ser null.");
            return false;
        }

        String tipo = casilla.getTipo();
        try {
            switch (tipo.toLowerCase()) {
                case "normal":
                    vista.mostrarError("Casilla normal no tiene propiedades adicionales para modificar.");
                    return false;
                case "trampa":
                    return modificarCasillaTrampa((CasillaTrampa) casilla);
                case "pista":
                    return modificarCasillaPista((CasillaPista) casilla);
                case "teletransporte":
                    return modificarCasillaTeletransporte((CasillaTeletransporte) casilla);
                case "muro":
                    vista.mostrarError("Casilla muro no tiene propiedades adicionales para modificar.");
                    return true;
                case "energia":
                    return modificarCasillaEnergia((CasillaEnergia) casilla);
                case "enemigos":
                    return modificarCasillaEnemigos((CasillaEnemigos) casilla);
                case "tesoro":
                    vista.mostrarError("La casilla tesoro no debe ser modificada directamente.");
                    return false;
                default:
                    vista.mostrarError("Tipo de casilla '" + tipo + "' no reconocido.");
                    return false;
            }
        } catch (ClassCastException e) {
            vista.mostrarError("La casilla no es del tipo indicado. " + e.getMessage());
            return false;
        } catch (Exception e) {
            vista.mostrarError("Error al modificar la casilla: " + e.getMessage());
            return false;
        }
    }

    /**
     * Modifica los atributos de una casilla trampa usando un menú interactivo.
     *
     * @param casilla La casilla trampa a modificar
     * @return true si la modificación fue exitosa
     */
    private boolean modificarCasillaTrampa(CasillaTrampa casilla) {
        int opcion;
        boolean modificado = false;

        do {
            vista.mostrarInfoCasillaTrampa(casilla);
            opcion = vista.mostrarMenuCasillaTrampa();

            switch (opcion) {
                case 1:
                    int nuevaCantidad = vista.solicitarCantidadDaño();
                    casilla.setDaño(nuevaCantidad);
                    modificado = true;
                    break;
                case 2:
                    String nuevaPenalizacion = vista.solicitarTipoPenalizacionSimple();
                    casilla.setTipoPenalizacion(nuevaPenalizacion);
                    modificado = true;
                    break;
                case 3:
                    boolean nuevaActivacion = vista.solicitarActivacion();
                    casilla.setActivada(nuevaActivacion);
                    modificado = true;
                    break;
                case 0:
                    break;
            }
        } while (opcion != 0);

        if (modificado) {
            vista.mostrarExito("Casilla trampa modificada con éxito.");
        } else {
            vista.mostrarExito("No se realizaron cambios en la casilla trampa.");
        }

        return true;
    }

    /**
     * Modifica los atributos de una casilla pista usando un menú interactivo.
     *
     * @param casilla La casilla pista a modificar
     * @return true si la modificación fue exitosa
     */
    private boolean modificarCasillaPista(CasillaPista casilla) {
        int opcion;
        boolean modificado = false;

        do {
            vista.mostrarInfoCasillaPista(casilla);
            opcion = vista.mostrarMenuCasillaPista();

            switch (opcion) {
                case 1:
                    CasillaPista.TipoPista tipoPista = vista.solicitarTipoPista();
                    casilla.setTipoPista(tipoPista);
                    modificado = true;
                    break;
                case 2:
                    boolean nuevaLectura = vista.solicitarActivacion();
                    casilla.setLeida(nuevaLectura);
                    modificado = true;
                    break;
                case 0:
                    break;
            }
        } while (opcion != 0);

        if (modificado) {
            vista.mostrarExito("Casilla pista modificada con éxito.");
        } else {
            vista.mostrarExito("No se realizaron cambios en la casilla pista.");
        }

        return true;
    }

    /**
     * Modifica los atributos de una casilla teletransporte usando un menú
     * interactivo.
     *
     * @param casilla La casilla teletransporte a modificar
     * @return true si la modificación fue exitosa
     */
    private boolean modificarCasillaTeletransporte(CasillaTeletransporte casilla) {
        int opcion;
        boolean modificado = false;

        do {
            vista.mostrarInfoCasillaTeletransporte(casilla);
            opcion = vista.mostrarMenuCasillaTeletransporte();

            switch (opcion) {
                case 1:
                    boolean nuevoAleatorio = vista.solicitarTeletransporteAleatorio();
                    casilla.setTeletransporteAleatorio(nuevoAleatorio);
                    modificado = true;
                    break;
                case 2:
                    if (casilla.isTeletransporteAleatorio()) {
                        vista.mostrarError("No se puede modificar el destino cuando el teletransporte es aleatorio.");
                    } else {
                        int nuevaFila = vista.solicitarFilaDestino();
                        int nuevaColumna = vista.solicitarColumnaDestino();
                        casilla.setDestinoFila(nuevaFila);
                        casilla.setDestinoColumna(nuevaColumna);
                        modificado = true;
                    }
                    break;
                case 0:
                    break;
            }
        } while (opcion != 0);

        if (modificado) {
            vista.mostrarExito("Casilla teletransporte modificada con éxito.");
        } else {
            vista.mostrarExito("No se realizaron cambios en la casilla teletransporte.");
        }

        return true;
    }

    /**
     * Modifica los atributos de una casilla energía usando un menú interactivo.
     *
     * @param casilla La casilla energía a modificar
     * @return true si la modificación fue exitosa
     */
    private boolean modificarCasillaEnergia(CasillaEnergia casilla) {
        int opcion;
        boolean modificado = false;

        do {
            vista.mostrarInfoCasillaEnergia(casilla);
            opcion = vista.mostrarMenuCasillaEnergia();

            switch (opcion) {
                case 1:
                    int nuevaCantidad = vista.solicitarCantidadRecuperacion();
                    casilla.setCantidadRecuperacion(nuevaCantidad);
                    modificado = true;
                    break;
                case 2:
                    String nuevoTipoEnergia = vista.solicitarTipoPenalizacionSimple();
                    casilla.setTipoEnergia(nuevoTipoEnergia);
                    modificado = true;
                    break;
                case 0:
                    break;
            }
        } while (opcion != 0);

        if (modificado) {
            vista.mostrarExito("Casilla energía modificada con éxito.");
        } else {
            vista.mostrarExito("No se realizaron cambios en la casilla energía.");
        }

        return true;
    }

    /**
     * Modifica los atributos de una casilla enemigos usando un menú interactivo.
     *
     * @param casilla La casilla enemigos a modificar
     * @return true si la modificación fue exitosa
     */
    private boolean modificarCasillaEnemigos(CasillaEnemigos casilla) {
        int opcion;
        boolean modificado = false;

        do {
            vista.mostrarInfoCasillaEnemigos(casilla);

            boolean tieneReubicacion = casilla.isUsarReubicacion();
            opcion = vista.mostrarMenuCasillaEnemigos(tieneReubicacion);

            switch (opcion) {
                case 1:
                    boolean nuevoPermiteHuida = vista.solicitarPermiteHuida();
                    casilla.setPermiteHuida(nuevoPermiteHuida);
                    modificado = true;
                    break;
                case 2:
                    String opcionDerrota = vista.solicitarOpcionDerrota();

                    if (opcionDerrota.equals("reubicacion")) {
                        int destinoFila = vista.solicitarFilaDestino();
                        int destinoColumna = vista.solicitarColumnaDestino();

                        casilla.setDestinoReubicacionFila(destinoFila);
                        casilla.setDestinoReubicacionColumna(destinoColumna);
                        casilla.setUsarReubicacion(true);

                        casilla.setPenalizacion(0);
                        casilla.setTipoPenalizacion("");
                        casilla.setEsPorcentaje(false);
                    } else {
                        String tipoPenalizacion = vista.solicitarTipoPenalizacion();
                        int penalizacion = vista.solicitarPenalizacion();
                        boolean esPorcentaje = vista.solicitarEsPorcentual();

                        casilla.setPenalizacion(penalizacion);
                        casilla.setTipoPenalizacion(tipoPenalizacion);
                        casilla.setEsPorcentaje(esPorcentaje);
                        casilla.setUsarReubicacion(false);

                        casilla.setDestinoReubicacionFila(-1);
                        casilla.setDestinoReubicacionColumna(-1);
                    }
                    modificado = true;
                    break;
                case 3:
                    if (tieneReubicacion) {
                        int nuevaFila = vista.solicitarFilaDestino();
                        int nuevaColumna = vista.solicitarColumnaDestino();
                        casilla.setDestinoReubicacionFila(nuevaFila);
                        casilla.setDestinoReubicacionColumna(nuevaColumna);
                    } else {
                        int nuevaPenalizacion = vista.solicitarPenalizacion();
                        casilla.setPenalizacion(nuevaPenalizacion);
                    }
                    modificado = true;
                    break;
                case 4:
                    if (!tieneReubicacion) {
                        String nuevoTipoPenalizacion = vista.solicitarTipoPenalizacion();
                        casilla.setTipoPenalizacion(nuevoTipoPenalizacion);
                        modificado = true;
                    }
                    break;
                case 5:
                    if (!tieneReubicacion) {
                        boolean nuevoEsPorcentaje = vista.solicitarEsPorcentual();
                        casilla.setEsPorcentaje(nuevoEsPorcentaje);
                        modificado = true;
                    }
                    break;
                case 0:
                    break;
            }
        } while (opcion != 0);

        if (modificado) {
            vista.mostrarExito("Casilla enemigos modificada con éxito.");
        } else {
            vista.mostrarExito("No se realizaron cambios en la casilla enemigos.");
        }

        return true;
    }
}

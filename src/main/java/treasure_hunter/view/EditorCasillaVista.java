package treasure_hunter.view;

import treasure_hunter.model.entidades.casillas.*;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase responsable de mostrar información y solicitar datos
 * para la edición de casillas. Separa la vista de la lógica
 * del editor de casillas.
 */
public class EditorCasillaVista {

    /**
     * Convierte un valor booleano a su representación en español (Sí/No)
     * 
     * @param valor El valor booleano a convertir
     * @return "Sí" si es true, "No" si es false
     */
    private String booleanToSiNo(boolean valor) {
        return valor ? "Sí" : "No";
    }

    /**
     * Muestra la información de una casilla trampa
     * 
     * @param casilla La casilla a mostrar
     */
    public void mostrarInfoCasillaTrampa(CasillaTrampa casilla) {
        DiseñoConsola.printHeader("MODIFICAR CASILLA TRAMPA");
        DiseñoConsola.printMessage("Configuración actual:");
        DiseñoConsola.printBullet("Cantidad: " + casilla.getDaño());
        DiseñoConsola.printBullet("Penalización: " + casilla.getTipoPenalizacion());
        DiseñoConsola.printBullet("Activada: " + booleanToSiNo(casilla.isActivada()));
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra la información de una casilla pista
     * 
     * @param casilla La casilla a mostrar
     */
    public void mostrarInfoCasillaPista(CasillaPista casilla) {
        DiseñoConsola.printHeader("MODIFICAR CASILLA PISTA");
        DiseñoConsola.printMessage("Configuración actual:");
        DiseñoConsola.printBullet("Tipo de pista: " + casilla.getTipoPista());
        DiseñoConsola.printBullet("Leída: " + booleanToSiNo(casilla.isLeida()));
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra la información de una casilla teletransporte
     * 
     * @param casilla La casilla a mostrar
     */
    public void mostrarInfoCasillaTeletransporte(CasillaTeletransporte casilla) {
        DiseñoConsola.printHeader("MODIFICAR CASILLA TELETRANSPORTE");
        DiseñoConsola.printMessage("Configuración actual:");
        DiseñoConsola.printBullet("Aleatorio: " + booleanToSiNo(casilla.isTeletransporteAleatorio()));
        DiseñoConsola.printBullet("Destino: [" + casilla.getDestinoFila() + "," + casilla.getDestinoColumna() + "]");
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra la información de una casilla energía
     * 
     * @param casilla La casilla a mostrar
     */
    public void mostrarInfoCasillaEnergia(CasillaEnergia casilla) {
        DiseñoConsola.printHeader("MODIFICAR CASILLA ENERGÍA");
        DiseñoConsola.printMessage("Configuración actual:");
        DiseñoConsola.printBullet("Cantidad de recuperación: " + casilla.getCantidadRecuperacion() + "%");
        DiseñoConsola.printBullet("Tipo de energía: " + casilla.getTipoEnergia());
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra la información de una casilla enemigos
     * 
     * @param casilla La casilla a mostrar
     */
    public void mostrarInfoCasillaEnemigos(CasillaEnemigos casilla) {
        DiseñoConsola.printHeader("MODIFICAR CASILLA ENEMIGOS");
        DiseñoConsola.printMessage("Configuración actual:");
        DiseñoConsola.printBullet("Permite huida: " + booleanToSiNo(casilla.isPermiteHuida()));
        DiseñoConsola.printBullet("Derrotado: " + booleanToSiNo(casilla.isDerrotado()));

        boolean tieneReubicacion = casilla.isUsarReubicacion();

        String tipoPenalizacion = casilla.getTipoPenalizacion();

        if (tieneReubicacion && (tipoPenalizacion == null || tipoPenalizacion.isEmpty())) {
            DiseñoConsola.printBullet("Tiene reubicación en: [" + casilla.getDestinoReubicacionFila() + "," +
                    casilla.getDestinoReubicacionColumna() + "]");
        } else {
            DiseñoConsola.printBullet("Tiene penalización: " + casilla.getPenalizacion() +
                    " (" + casilla.getTipoPenalizacion() + ")");
            DiseñoConsola.printBullet("Es porcentual: " + booleanToSiNo(casilla.isEsPorcentaje()));
        }

        DiseñoConsola.printFooter();
    }

    /**
     * Muestra un mensaje de éxito con formato adecuado
     * 
     * @param mensaje El mensaje a mostrar
     */
    public void mostrarExito(String mensaje) {
        DiseñoConsola.printSuccess(mensaje);
    }

    /**
     * Muestra un mensaje de error con formato adecuado
     * 
     * @param mensaje El mensaje de error
     */
    public void mostrarError(String mensaje) {
        DiseñoConsola.printError(mensaje);
    }

    /**
     * Pregunta si se desea modificar un valor
     * 
     * @param atributo Nombre del atributo a modificar
     * @return true si el usuario desea modificar
     */
    public boolean confirmarModificacion(String atributo) {
        VistaConsola.mostrarMensaje("¿Desea modificar " + atributo + "? (S/N): ");
        return VistaConsola.leerCadena().equalsIgnoreCase("S");
    }

    /**
     * Solicita la cantidad de daño para una trampa
     * 
     * @return Cantidad de daño ingresada
     */
    public int solicitarCantidadDaño() {
        VistaConsola.mostrarMensaje("Introduzca la nueva cantidad de daño: ");
        return VistaConsola.leerEntero();
    }

    /**
     * Solicita un tipo de penalización (Hp/Mp)
     * 
     * @return El tipo de penalización elegido
     */
    public String solicitarTipoPenalizacionSimple() {
        while (true) {
            VistaConsola.mostrarMensaje("Introduzca el nuevo tipo de penalización (Hp/Mp): ");
            String tipoPenalizacion = VistaConsola.leerCadena();
            if (tipoPenalizacion.equalsIgnoreCase("Hp") || tipoPenalizacion.equalsIgnoreCase("Mp")) {
                return tipoPenalizacion;
            }
            DiseñoConsola.printError("Debe introducir un tipo de penalización válido (Hp/Mp).");
        }
    }

    /**
     * Solicita un valor booleano de activación
     * 
     * @return El valor de activación elegido
     */
    public boolean solicitarActivacion() {
        VistaConsola.mostrarMensaje("¿Activada? (V/F): ");
        return VistaConsola.leerBoolean();
    }

    /**
     * Solicita un mensaje de pista
     * 
     * @return El mensaje ingresado
     * @deprecated Use solicitarTipoPista() y solicitarValorPista() para nuevas
     *             implementaciones
     */
    public String solicitarMensajePista() {
        VistaConsola.mostrarMensaje("Introduzca el nuevo mensaje: ");
        return VistaConsola.leerCadena();
    }

    /**
     * Solicita al usuario que elija el tipo de pista.
     * 
     * @return El tipo de pista elegido.
     */
    public CasillaPista.TipoPista solicitarTipoPista() {
        String tipoPistaStr;
        do {
            VistaConsola.mostrarMensajeLinea("Tipos de pista disponibles:");
            VistaConsola.mostrarMensajeLinea("1. DISTANCIA (ejemplo: 'El tesoro está cerca', 'Estás muy lejos')");
            VistaConsola.mostrarMensajeLinea("2. DIRECCIÓN (norte, sur, este, oeste)");
            VistaConsola.mostrarMensaje("Seleccione el tipo de pista (1 o 2): ");
            tipoPistaStr = VistaConsola.leerCadena();

            if (!tipoPistaStr.equals("1") && !tipoPistaStr.equals("2")) {
                VistaConsola.mostrarMensajeLinea("Error: Debe seleccionar 1 o 2.");
            }
        } while (!tipoPistaStr.equals("1") && !tipoPistaStr.equals("2"));

        return tipoPistaStr.equals("1") ? CasillaPista.TipoPista.DISTANCIA : CasillaPista.TipoPista.DIRECCION;
    }

    /**
     * Solicita al usuario el valor de la pista según su tipo.
     * 
     * @param tipoPista El tipo de pista para el que se solicita el valor.
     * @return El valor de la pista ingresado.
     */
    public String solicitarValorPista(CasillaPista.TipoPista tipoPista) {
        if (tipoPista == CasillaPista.TipoPista.DISTANCIA) {
            VistaConsola.mostrarMensaje("Introduzca la pista de distancia (ejemplo: 'El tesoro está cerca'): ");
            return VistaConsola.leerCadena();
        } else {
            String direccion;
            do {
                VistaConsola.mostrarMensaje("Introduzca la dirección (norte, sur, este, oeste): ");
                direccion = VistaConsola.leerCadena().toLowerCase();
                if (!direccion.equals("norte") && !direccion.equals("sur") &&
                        !direccion.equals("este") && !direccion.equals("oeste")) {
                    VistaConsola.mostrarMensajeLinea(
                            "Error: Debe introducir una dirección válida (norte, sur, este, oeste).");
                }
            } while (!direccion.equals("norte") && !direccion.equals("sur") &&
                    !direccion.equals("este") && !direccion.equals("oeste"));
            return direccion;
        }
    }

    /**
     * Solicita si el teletransporte es aleatorio
     * 
     * @return true si es aleatorio
     */
    public boolean solicitarTeletransporteAleatorio() {
        VistaConsola.mostrarMensaje("¿Teletransporte aleatorio? (V/F): ");
        return VistaConsola.leerBoolean();
    }

    /**
     * Solicita la fila de destino para teletransporte
     * 
     * @return La fila ingresada
     */
    public int solicitarFilaDestino() {
        VistaConsola.mostrarMensaje("Introduzca la fila de destino: ");
        return VistaConsola.leerEntero();
    }

    /**
     * Solicita la columna de destino para teletransporte
     * 
     * @return La columna ingresada
     */
    public int solicitarColumnaDestino() {
        VistaConsola.mostrarMensaje("Introduzca la columna de destino: ");
        return VistaConsola.leerEntero();
    }

    /**
     * Solicita la cantidad de energía para recuperar
     * 
     * @return La cantidad ingresada
     */
    public int solicitarCantidadRecuperacion() {
        VistaConsola.mostrarMensaje("Introduzca la nueva cantidad porcentual de recuperación: ");
        return VistaConsola.leerEntero();
    }

    /**
     * Solicita si se permite huida en casilla enemigos
     * 
     * @return true si permite huida
     */
    public boolean solicitarPermiteHuida() {
        VistaConsola.mostrarMensaje("¿Permite huida? (V/F): ");
        return VistaConsola.leerBoolean();
    }

    /**
     * Solicita una opción entre reubicación y penalización
     * 
     * @return "reubicacion" o "penalizacion" según elección
     */
    public String solicitarOpcionDerrota() {
        String opcion;
        do {
            VistaConsola.mostrarMensaje(
                    "En caso de derrota, ¿desea reubicación o penalización? (reubicacion/penalizacion): ");
            opcion = VistaConsola.leerCadena().toLowerCase();
            if (!opcion.equals("reubicacion") && !opcion.equals("penalizacion")) {
                DiseñoConsola.printError("Opción no válida. Por favor, ingrese 'reubicacion' o 'penalizacion'.");
            }
        } while (!opcion.equals("reubicacion") && !opcion.equals("penalizacion"));
        return opcion;
    }

    /**
     * Solicita el tipo de penalización para enemigos
     * 
     * @return El tipo de penalización elegido
     */
    public String solicitarTipoPenalizacion() {
        String tipoPenalizacion;
        do {
            VistaConsola.mostrarMensaje("Introduzca el tipo de penalización (HP, MP o AMBOS): ");
            tipoPenalizacion = VistaConsola.leerCadena().toUpperCase();
            if (!tipoPenalizacion.equalsIgnoreCase("HP") && !tipoPenalizacion.equalsIgnoreCase("MP")
                    && !tipoPenalizacion.equalsIgnoreCase("AMBOS")) {
                DiseñoConsola.printError("Debe introducir un tipo de penalización válido (HP, MP o AMBOS).");
            }
        } while (!tipoPenalizacion.equalsIgnoreCase("HP") && !tipoPenalizacion.equalsIgnoreCase("MP")
                && !tipoPenalizacion.equalsIgnoreCase("AMBOS"));
        return tipoPenalizacion;
    }

    /**
     * Solicita una cantidad de penalización
     * 
     * @return La cantidad ingresada
     */
    public int solicitarPenalizacion() {
        VistaConsola.mostrarMensaje("Introduzca la penalización: ");
        return VistaConsola.leerEntero();
    }

    /**
     * Solicita si la penalización es porcentual
     * 
     * @return true si es porcentual
     */
    public boolean solicitarEsPorcentual() {
        VistaConsola.mostrarMensaje("¿Es penalización porcentual? (V/F): ");
        return VistaConsola.leerBoolean();
    }

    /**
     * Muestra un menú de opciones para modificar una casilla trampa
     * 
     * @return La opción seleccionada por el usuario
     */
    public int mostrarMenuCasillaTrampa() {
        DiseñoConsola.printHeader("MENÚ MODIFICAR CASILLA TRAMPA");
        DiseñoConsola.printOption(1, "Modificar cantidad de daño");
        DiseñoConsola.printOption(2, "Modificar tipo de penalización");
        DiseñoConsola.printOption(3, "Modificar estado de activación");
        DiseñoConsola.printOption(0, "Finalizar modificación", true);
        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 0, 3);
    }

    /**
     * Muestra un menú de opciones para modificar una casilla pista
     * 
     * @return La opción seleccionada por el usuario
     */
    public int mostrarMenuCasillaPista() {
        DiseñoConsola.printHeader("MENÚ MODIFICAR CASILLA PISTA");
        DiseñoConsola.printOption(1, "Modificar tipo de la pista");
        DiseñoConsola.printOption(2, "Modificar estado de lectura");
        DiseñoConsola.printOption(0, "Finalizar modificación", true);
        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 0, 2);
    }

    /**
     * Muestra un menú de opciones para modificar una casilla teletransporte
     * 
     * @return La opción seleccionada por el usuario
     */
    public int mostrarMenuCasillaTeletransporte() {
        DiseñoConsola.printHeader("MENÚ MODIFICAR CASILLA TELETRANSPORTE");
        DiseñoConsola.printOption(1, "Modificar si es aleatorio");
        DiseñoConsola.printOption(2, "Modificar destino");
        DiseñoConsola.printOption(0, "Finalizar modificación", true);
        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 0, 2);
    }

    /**
     * Muestra un menú de opciones para modificar una casilla energía
     * 
     * @return La opción seleccionada por el usuario
     */
    public int mostrarMenuCasillaEnergia() {
        DiseñoConsola.printHeader("MENÚ MODIFICAR CASILLA ENERGÍA");
        DiseñoConsola.printOption(1, "Modificar cantidad de recuperación porcentual");
        DiseñoConsola.printOption(2, "Modificar tipo de energía");
        DiseñoConsola.printOption(0, "Finalizar modificación", true);
        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 0, 2);
    }

    /**
     * Muestra un menú de opciones para modificar una casilla enemigos
     * 
     * @param tieneReubicacion Si la casilla tiene reubicación en vez de
     *                         penalización
     * @return La opción seleccionada por el usuario
     */
    public int mostrarMenuCasillaEnemigos(boolean tieneReubicacion) {
        DiseñoConsola.printHeader("MENÚ MODIFICAR CASILLA ENEMIGOS");
        DiseñoConsola.printOption(1, "Modificar si permite huida");
        DiseñoConsola.printOption(2, "Cambiar entre reubicación y penalización");

        if (tieneReubicacion) {
            DiseñoConsola.printOption(3, "Modificar destino de reubicación");
        } else {
            DiseñoConsola.printOption(3, "Modificar penalización");
            DiseñoConsola.printOption(4, "Modificar tipo de penalización");
            DiseñoConsola.printOption(5, "Modificar si es porcentual");
        }

        DiseñoConsola.printOption(0, "Finalizar modificación", true);
        DiseñoConsola.printFooter();

        int maxOpcion = tieneReubicacion ? 3 : 5;
        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 0, maxOpcion);
    }
}

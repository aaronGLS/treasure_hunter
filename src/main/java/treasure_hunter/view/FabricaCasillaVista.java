package treasure_hunter.view;

import treasure_hunter.model.entidades.casillas.CasillaPista;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase responsable de mostrar información y solicitar datos
 * para la creación de casillas. Separa la vista de la lógica
 * de fabricación de casillas.
 */
public class FabricaCasillaVista {

    /**
     * Muestra los tipos de casillas disponibles para crear
     */
    public void mostrarTiposCasillasDisponibles() {
        DiseñoConsola.printHeader("TIPOS DE CASILLAS DISPONIBLES");
        DiseñoConsola.printBullet("normal - Casilla básica sin efectos especiales");
        DiseñoConsola.printBullet("trampa - Reduce HP o MP del jugador");
        DiseñoConsola.printBullet("pista - Proporciona información sobre la ubicación del tesoro");
        DiseñoConsola.printBullet("teletransporte - Transporta al jugador a otra posición");
        DiseñoConsola.printBullet("muro - Impide el paso del jugador");
        DiseñoConsola.printBullet("energia - Recupera HP o MP del jugador");
        DiseñoConsola.printBullet("enemigos - Presenta un enemigo que el jugador debe enfrentar");
        DiseñoConsola.printBullet("tesoro - Objetivo final del juego");
        DiseñoConsola.printFooter();
    }

    /**
     * Solicita al usuario el tipo de casilla que desea crear
     * 
     * @return tipo de casilla elegido
     */
    public String solicitarTipoCasilla() {
        mostrarTiposCasillasDisponibles();
        String tipo;
        do {
            VistaConsola.mostrarMensaje("Introduzca un tipo de casilla válido: ");
            tipo = VistaConsola.leerCadena().toLowerCase();

            if (!esTipoCasillaValido(tipo)) {
                DiseñoConsola.printError("Tipo de casilla no válido. Inténtelo de nuevo.");
            }
        } while (!esTipoCasillaValido(tipo));
        return tipo;
    }

    /**
     * Verifica si el tipo ingresado es uno de los tipos de casilla permitidos.
     *
     * @param tipo Tipo de casilla a verificar.
     * @return true si el tipo es válido; false en caso contrario.
     */
    private boolean esTipoCasillaValido(String tipo) {
        return tipo.equals("normal") || tipo.equals("trampa") ||
                tipo.equals("pista") || tipo.equals("teletransporte") ||
                tipo.equals("muro") || tipo.equals("energia") ||
                tipo.equals("enemigos") || tipo.equals("tesoro");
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
     * Solicita la cantidad de daño para una trampa
     * 
     * @return Cantidad de daño ingresada
     */
    public int solicitarCantidadDaño() {
        DiseñoConsola.printHeader("CONFIGURACIÓN DE TRAMPA");
        DiseñoConsola.printMessage("Esta casilla reducirá la energía del jugador cuando la pise.",
                DiseñoConsola.ANSI_RED);
        DiseñoConsola.printFooter();
        VistaConsola.mostrarMensaje("Introduzca la cantidad a restar para la trampa: ");
        int cantidad = VistaConsola.leerEntero();
        return cantidad;
    }

    /**
     * Solicita un tipo de penalización (Hp/Mp)
     * 
     * @return El tipo de penalización elegido
     */
    public String solicitarTipoPenalizacionSimple() {
        String penalizacion;
        do {
            VistaConsola.mostrarMensaje("Introduzca el tipo de penalización (Hp/Mp): ");
            penalizacion = VistaConsola.leerCadena();
            if (!penalizacion.equalsIgnoreCase("Hp") && !penalizacion.equalsIgnoreCase("Mp")) {
                DiseñoConsola.printError("Debe introducir un tipo de penalización válido (Hp/Mp).");
            }
        } while (!penalizacion.equalsIgnoreCase("Hp") && !penalizacion.equalsIgnoreCase("Mp"));
        return penalizacion;
    }

    /**
     * Solicita al usuario que elija el tipo de pista.
     * 
     * @return El tipo de pista elegido.
     */
    public CasillaPista.TipoPista solicitarTipoPista() {
        DiseñoConsola.printHeader("CONFIGURACIÓN DE PISTA");
        DiseñoConsola.printMessage("Una pista ayudará al jugador a encontrar el tesoro.", DiseñoConsola.ANSI_YELLOW);

        String tipoPistaStr;
        do {
            DiseñoConsola.printMessage("Tipos de pista disponibles:");
            DiseñoConsola.printBullet("1. DISTANCIA (ejemplo: 'El tesoro está cerca', 'Estás muy lejos')");
            DiseñoConsola.printBullet("2. DIRECCIÓN (norte, sur, este, oeste)");
            DiseñoConsola.printFooter();
            VistaConsola.mostrarMensaje("Seleccione el tipo de pista (1 o 2): ");
            tipoPistaStr = VistaConsola.leerCadena();

            if (!tipoPistaStr.equals("1") && !tipoPistaStr.equals("2")) {
                DiseñoConsola.printError("Debe seleccionar 1 o 2.");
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
            String valor = VistaConsola.leerCadena();
            DiseñoConsola.printFooter();
            return valor;
        } else {
            String direccion;
            do {
                VistaConsola.mostrarMensaje("Introduzca la dirección (norte, sur, este, oeste): ");
                direccion = VistaConsola.leerCadena().toLowerCase();
                if (!direccion.equals("norte") && !direccion.equals("sur") &&
                        !direccion.equals("este") && !direccion.equals("oeste")) {
                    DiseñoConsola.printError("Debe introducir una dirección válida (norte, sur, este, oeste).");
                }
            } while (!direccion.equals("norte") && !direccion.equals("sur") &&
                    !direccion.equals("este") && !direccion.equals("oeste"));
            DiseñoConsola.printFooter();
            return direccion;
        }
    }

    /**
     * Solicita si el teletransporte es aleatorio
     * 
     * @return true si es aleatorio
     */
    public boolean solicitarTeletransporteAleatorio() {
        DiseñoConsola.printHeader("CONFIGURACIÓN DE TELETRANSPORTE");
        DiseñoConsola.printMessage("Esta casilla enviará al jugador a otra posición del mapa.", DiseñoConsola.ANSI_RED);
        DiseñoConsola.printFooter();
        VistaConsola.mostrarMensaje("¿El teletransporte es aleatorio? (v/f): ");
        return VistaConsola.leerBoolean();
    }

    /**
     * Solicita coordenadas de destino para teletransporte
     * 
     * @return Array con [fila, columna] de destino
     */
    public int[] solicitarCoordenadasDestino() {
        VistaConsola.mostrarMensajeLinea("Debe indicar las coordenadas exactas de destino.", DiseñoConsola.ANSI_YELLOW);
        VistaConsola.mostrarMensaje("Introduzca la fila de destino: ");
        int destinoFila = VistaConsola.leerEntero();
        VistaConsola.mostrarMensaje("Introduzca la columna de destino: ");
        int destinoColumna = VistaConsola.leerEntero();
        return new int[] { destinoFila, destinoColumna };
    }

    /**
     * Solicita la cantidad de energía para recuperar
     * 
     * @return La cantidad ingresada
     */
    public int solicitarCantidadRecuperacion() {
        DiseñoConsola.printHeader("CONFIGURACIÓN DE CASILLA ENERGÍA");
        DiseñoConsola.printMessage("Esta casilla recuperará energía porcentualmente del jugador cuando la pise.",
                DiseñoConsola.ANSI_GREEN);
        DiseñoConsola.printFooter();
        VistaConsola.mostrarMensaje("Introduzca la cantidad de recuperación porcentual: ");
        int cantidadRecuperacion = VistaConsola.leerEntero();
        return cantidadRecuperacion;
    }

    /**
     * Solicita el tipo de energía a recuperar
     * 
     * @return El tipo de energía
     */
    public String solicitarTipoEnergia() {
        String tipoEnergia;
        do {
            VistaConsola.mostrarMensaje("Introduzca el tipo de energía (Hp/Mp): ");
            tipoEnergia = VistaConsola.leerCadena();
            if (!tipoEnergia.equalsIgnoreCase("Hp") && !tipoEnergia.equalsIgnoreCase("Mp")) {
                DiseñoConsola.printError("Debe introducir un tipo de energía válido (Hp/Mp).");
            }
        } while (!tipoEnergia.equalsIgnoreCase("Hp") && !tipoEnergia.equalsIgnoreCase("Mp"));
        DiseñoConsola.printFooter();
        return tipoEnergia;
    }

    /**
     * Solicita si se permite huida en casilla enemigos
     * 
     * @return true si permite huida
     */
    public boolean solicitarPermiteHuida() {
        DiseñoConsola.printHeader("CONFIGURACIÓN DE CASILLA ENEMIGOS");
        DiseñoConsola.printMessage("Esta casilla presentará un enemigo que el jugador deberá enfrentar.",
                DiseñoConsola.ANSI_RED);
        DiseñoConsola.printFooter();
        VistaConsola.mostrarMensaje("¿Permite huida? (v/f): ");
        return VistaConsola.leerBoolean();
    }

    /**
     * Solicita una opción entre reubicación y penalización
     * 
     * @return "reubicacion" o "penalizacion" según elección
     */
    public String solicitarOpcionDerrota() {
        VistaConsola.mostrarMensajeLinea(
                "En caso de derrota, el jugador puede sufrir una penalización o ser reubicado.",
                DiseñoConsola.ANSI_YELLOW);
        String opcion;
        do {
            VistaConsola.mostrarMensaje(
                    "¿Desea reubicación o penalización? (reubicacion/penalizacion): ");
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
        VistaConsola.mostrarMensajeLinea("Configure el tipo de penalización que recibirá el jugador al ser derrotado:",
                DiseñoConsola.ANSI_YELLOW);
        String tipoPenalizacion;
        do {
            VistaConsola.mostrarMensaje("Introduzca el tipo de penalización (HP, MP o ambos): ");
            tipoPenalizacion = VistaConsola.leerCadena().toUpperCase();
            if (!tipoPenalizacion.equalsIgnoreCase("HP") && !tipoPenalizacion.equalsIgnoreCase("MP")
                    && !tipoPenalizacion.equalsIgnoreCase("ambos")) {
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
        VistaConsola.mostrarMensaje("¿Es penalización porcentual? (v/f): ");
        boolean resultado = VistaConsola.leerBoolean();
        return resultado;
    }

    /**
     * Muestra un mensaje informativo sobre la casilla creada
     * 
     * @param tipo    Tipo de casilla creada
     * @param fila    Fila de la casilla
     * @param columna Columna de la casilla
     */
    public void mostrarInfoCasillaCreada(String tipo, int fila, int columna) {
        DiseñoConsola.printSuccess("Se ha creado una casilla de tipo " + tipo + " en [" + fila + "," + columna + "]");
    }
}

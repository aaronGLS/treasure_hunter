package treasure_hunter.view.menus.combate;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.entidades.Enemigo;

/**
 * Clase que presenta el menú de combate durante un enfrentamiento.
 * Lista las opciones (atacar, defender, curar, huir) y captura la acción
 * seleccionada por el usuario.
 */
public class MenuCombate {

    /**
     * Constructor que inicializa el Scanner.
     */
    public MenuCombate() {
    }

    /**
     * Muestra en consola las opciones disponibles durante el combate.
     * 
     * @param permiteHuida  Indica si se permite huir en este combate.
     * @param jugador       El personaje del jugador.
     * @param defendiendo   Si el jugador está en modo defensa.
     * @param turnosDefensa Turnos restantes de defensa.
     */
    public void mostrarOpciones(boolean permiteHuida, Personaje jugador, boolean defendiendo, int turnosDefensa) {
        DiseñoConsola.printDivider();
        DiseñoConsola.printMessage("¡Comienza tu turno! Prepárate para la acción.", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printDivider();

        DiseñoConsola.printHeader("TU TURNO");
        DiseñoConsola.printMessage("Tu estado actual:");

        DiseñoConsola.printMessage(
                DiseñoConsola.ANSI_YELLOW + "» HP: " + jugador.getHp() + "/" + jugador.getHpMaximo() +
                        " | MP: " + jugador.getMp() + "/" + jugador.getMpMaximo() + DiseñoConsola.ANSI_RESET,
                69);

        if (defendiendo) {
            DiseñoConsola.printMessage(DiseñoConsola.ANSI_BLUE + "» Modo defensa activo: " + turnosDefensa +
                    " turno(s) restante(s)." + DiseñoConsola.ANSI_RESET, 69);
        }

        int dañoEstimado = calcularDañoEstimado(jugador.getAtaque());
        DiseñoConsola.printDivider();

        DiseñoConsola.printSubHeader("Elige una acción");
        DiseñoConsola.printOption(1, "Atacar (daño base: " + jugador.getAtaque() +
                ", daño estimado: " + dañoEstimado + ")");
        DiseñoConsola.printOption(2, "Defender (consume 1 MP, aumenta defensa 50% por 2 turnos. No acumulables. ");
        DiseñoConsola.printOption(3, "Curar (consume 1 MP, recupera entre 5-15 HP aleatoriamente)");

        if (permiteHuida) {
            DiseñoConsola.printOption(4, "Huir (escapar del combate sin penalización)");
        } else {
            DiseñoConsola.printWarning("Esta zona no permite huir del combate");
        }

        DiseñoConsola.printFooter();
        VistaConsola.mostrarMensaje("Ingresa tu elección (1-" + (permiteHuida ? "4" : "3") + "): ");
    }

    /**
     * Calcula el daño estimado para mostrar en las opciones de ataque.
     * 
     * @param ataqueBase El ataque base del personaje.
     * @return Estimación del daño a realizar.
     */
    private int calcularDañoEstimado(int ataqueBase) {
        return (int) Math.round(ataqueBase * 0.75);
    }

    /**
     * Captura y retorna la opción seleccionada por el usuario durante el combate.
     * 
     * @return Opción elegida como entero.
     */
    public int capturarOpcionCombate() {
        return VistaConsola.leerEntero();
    }

    /**
     * Muestra el inicio del combate con información del enemigo.
     * 
     * @param enemigo Información del enemigo.
     */
    public void mostrarInicioCombate(Enemigo enemigo) {
        DiseñoConsola.printWarning("¡ATENCIÓN! Has encontrado enemigos en esta zona. Prepárate para el combate...");

        DiseñoConsola.printHeader("¡COMBATE INICIADO!");
        DiseñoConsola.printMessage("Un pirata defensor del tesoro te bloquea el paso.");
        DiseñoConsola.printMessage("Sus ojos muestran determinación mientras empuña su arma contra ti.");
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("Estadísticas del enemigo");

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_RED + "» HP: " + enemigo.getHp() + DiseñoConsola.ANSI_RESET, 69);

        int dañoEstimado = calcularDañoEstimado(enemigo.getAtaque());
        DiseñoConsola
                .printMessage(DiseñoConsola.ANSI_YELLOW + "» Ataque: " + enemigo.getAtaque() + " (daño aproximado: " +
                        dañoEstimado + ")" + DiseñoConsola.ANSI_RESET, 69);

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_BLUE + "» Defensa: " + enemigo.getDefensa() +
                " (reduce " + (enemigo.getDefensa() / 10) + " puntos de daño)" + DiseñoConsola.ANSI_RESET, 69);

        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje de huida del combate.
     */
    public void mostrarMensajeHuida() {
        DiseñoConsola.printHeader("HUIDA DEL COMBATE");
        DiseñoConsola.printMessage("¡Has decidido huir del combate! Te alejas rápidamente del enemigo.");
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("Resumen del combate");
        DiseñoConsola.printMessage("Huiste sin recibir penalización.", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje de ataque del jugador con detalles del cálculo.
     * 
     * @param ataqueBase       El ataque base del jugador.
     * @param dañoCalculado    El daño después de aplicar el 75%.
     * @param defensaEnemigo   La defensa del enemigo.
     * @param reduccionDefensa La reducción aplicada por la defensa.
     * @param dañoFinal        El daño final causado.
     * @param hpEnemigo        El HP restante del enemigo.
     */
    public void mostrarMensajeAtaqueDetallado(int ataqueBase, int dañoCalculado, int defensaEnemigo,
            double reduccionDefensa, int dañoFinal, int hpEnemigo) {
        DiseñoConsola.printHeader("ATAQUE REALIZADO");
        DiseñoConsola.printMessage("Realizas un ataque contra el enemigo:", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printDivider();
        DiseñoConsola.printMessage(DiseñoConsola.ANSI_CYAN + "DETALLES DEL ATAQUE:" + DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printMessage("-------------------------------------------------------");
        DiseñoConsola.printMessage("Ataque base: " + ataqueBase);
        DiseñoConsola.printMessage("Daño calculado (75%): " + dañoCalculado);
        DiseñoConsola.printMessage("Defensa enemiga: " + defensaEnemigo + " --> Reduce: " + reduccionDefensa + " pts");
        DiseñoConsola.printMessage("Daño final: " + dañoFinal + " puntos");
        DiseñoConsola.printMessage("HP del enemigo restante: " + Math.max(0, hpEnemigo));
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje al activar la defensa.
     * 
     * @param defensaOriginal Defensa original.
     * @param defensaActual   Defensa aumentada.
     */
    public void mostrarMensajeDefensa(double defensaOriginal, double defensaActual) {
        DiseñoConsola.printHeader("DEFENSA ACTIVADA");
        DiseñoConsola.printMessage(DiseñoConsola.ANSI_BLUE + "Adoptas una postura defensiva, consumiendo 1 MP." +
                DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printMessage(DiseñoConsola.ANSI_BLUE + "Tu defensa aumenta de " + defensaOriginal +
                " a " + defensaActual + " durante 2 turnos." + DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("Beneficios de la defensa activa");
        DiseñoConsola.printBullet("Reducción adicional del 15% del daño recibido");
        DiseñoConsola.printBullet("Reducción extra de " + (defensaActual / 6) + " puntos de daño");
        DiseñoConsola.printBullet("Se suma a tu defensa base que siempre reduce " + (defensaOriginal / 10) + " puntos");
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje de MP insuficiente.
     * 
     * @param accion Acción que se intentó realizar (defender o curar).
     */
    public void mostrarMensajeMPInsuficiente(String accion) {
        DiseñoConsola.printHeader("MP INSUFICIENTE");
        DiseñoConsola.printError("¡No tienes suficiente MP para " + accion + "! (Necesitas al menos 1 MP)");
        DiseñoConsola.printMessage("Pierdes tu turno mientras recuperas el aliento.", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje de curación con información detallada.
     * 
     * @param curacion  Cantidad de HP recuperados.
     * @param hpAntes   HP antes de curar.
     * @param hpDespues HP después de curar.
     * @param hpMaximo  HP máximo del jugador.
     */
    public void mostrarMensajeCuracionDetallado(int curacion, int hpAntes, int hpDespues, int hpMaximo) {
        DiseñoConsola.printHeader("CURACIÓN REALIZADA");
        DiseñoConsola.printMessage(DiseñoConsola.ANSI_GREEN + "Usas 1 MP para lanzar un hechizo de curación." +
                DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printDivider();

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_CYAN + "DETALLES DE LA CURACIÓN:" + DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printMessage("-------------------------------------------------------");

        DiseñoConsola.printMessage("Recuperación base: " + curacion + " puntos de HP");
        DiseñoConsola.printMessage("Estado anterior: " + hpAntes + "/" + hpMaximo + " HP");
        DiseñoConsola.printMessage("Estado actual: " + hpDespues + "/" + hpMaximo + " HP");

        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra mensaje de opción inválida.
     */
    public void mostrarMensajeOpcionInvalida() {
        DiseñoConsola.printError("Opción no válida. Pierdes tu turno mientras te decides.");
    }

    /**
     * Muestra el turno del enemigo con explicación detallada de la reducción de
     * daño.
     * 
     * @param defendiendo         Si el jugador está defendiendo.
     * @param dañoBase            Daño base del enemigo.
     * @param reduccionPasiva     Reducción por defensa pasiva.
     * @param reduccionPorcentual Reducción porcentual por defensa activa.
     * @param reduccionActiva     Reducción adicional por defensa activa.
     * @param dañoFinal           Daño final recibido.
     * @param hpAntes             HP del jugador antes del ataque.
     * @param hpDespues           HP del jugador después del ataque.
     * @param hpMaximo            HP máximo del jugador.
     */
    public void mostrarTurnoEnemigoDetallado(boolean defendiendo, int dañoBase, double reduccionPasiva,
            double reduccionPorcentual, double reduccionActiva, int dañoFinal,
            int hpAntes, int hpDespues, int hpMaximo) {
        DiseñoConsola.printHeader("TURNO DEL ENEMIGO");
        DiseñoConsola.printMessage("El enemigo lanza un ataque contra ti:", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printDivider();
        DiseñoConsola.printMessage(DiseñoConsola.ANSI_RED + "DETALLES DEL ATAQUE ENEMIGO:" + DiseñoConsola.ANSI_RESET,
                69);
        DiseñoConsola.printMessage("-------------------------------------------------------");

        DiseñoConsola.printMessage("Daño base del ataque: " + dañoBase);
        DiseñoConsola.printMessage("Reducción por defensa base: -" + reduccionPasiva + " puntos");

        if (defendiendo) {
            DiseñoConsola.printMessage("Reducción adicional del 15%: -" + reduccionPorcentual + " puntos");
            DiseñoConsola.printMessage("Reducción por defensa mejorada: -" + reduccionActiva + " puntos");
        }

        DiseñoConsola.printMessage("Daño final recibido: " + dañoFinal + " puntos");
        DiseñoConsola.printMessage("Tu HP: " + hpAntes + "/" + hpMaximo + " --> " + hpDespues + "/" + hpMaximo);

        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra información sobre el estado actual de la defensa.
     * 
     * @param turnosRestantes  Turnos restantes de defensa.
     * @param defensaTerminada Si el efecto de defensa ha terminado.
     * @param defensaOriginal  Defensa original a la que se vuelve.
     */
    public void mostrarEstadoDefensa(int turnosRestantes, boolean defensaTerminada, int defensaOriginal) {
        if (!defensaTerminada && turnosRestantes > 0) {
            DiseñoConsola.printMessage(DiseñoConsola.ANSI_BLUE + "Defensa activa: te quedan " + turnosRestantes +
                    " turno(s) de efecto." + DiseñoConsola.ANSI_RESET, 69);
        }
        if (defensaTerminada) {
            DiseñoConsola.printHeader("FIN DE EFECTO DEFENSIVO");
            DiseñoConsola.printMessage(
                    DiseñoConsola.ANSI_YELLOW + "El efecto de defensa ha terminado. Tu defensa vuelve a " +
                            defensaOriginal + "." + DiseñoConsola.ANSI_RESET,
                    69);
            DiseñoConsola.printMessage(
                    "Ya no tendrás la reducción adicional de daño del 15% ni la protección extra por defensa mejorada.");
            DiseñoConsola.printFooter();
        }
        VistaConsola.pausar();
    }

    /**
     * Muestra el estado actual del combate con información detallada.
     * 
     * @param hpJugador       HP actual del jugador.
     * @param hpMaximoJugador HP máximo del jugador.
     * @param mpJugador       MP actual del jugador.
     * @param mpMaximoJugador MP máximo del jugador.
     * @param hpEnemigo       HP actual del enemigo.
     */
    public void mostrarEstadoCombateDetallado(int hpJugador, int hpMaximoJugador,
            int mpJugador, int mpMaximoJugador, int hpEnemigo) {
        DiseñoConsola.printHeader("ESTADO DEL COMBATE");
        DiseñoConsola.printDivider();

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_CYAN + "PARTICIPANTES Y ESTADO:" + DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printMessage("-------------------------------------------------------");

        String estadoJugador = hpJugador + "/" + hpMaximoJugador + " HP | " +
                mpJugador + "/" + mpMaximoJugador + " MP";

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_GREEN + "TÚ: " + estadoJugador + DiseñoConsola.ANSI_RESET, 69);
        DiseñoConsola.printMessage(DiseñoConsola.ANSI_RED + "ENEMIGO: " + Math.max(0, hpEnemigo) + " HP" +
                DiseñoConsola.ANSI_RESET, 69);

        DiseñoConsola.printFooter();
    }

    /**
     * Muestra el mensaje de derrota.
     */
    public void mostrarMensajeDerrota() {
        DiseñoConsola.setBorderStyle(DiseñoConsola.BorderStyle.DOUBLE);
        DiseñoConsola.printHeader("¡HAS SIDO DERROTADO!");

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_RED + "El enemigo ha sido demasiado fuerte para ti esta vez." +
                DiseñoConsola.ANSI_RESET, 69);

        DiseñoConsola.printMessage("Tu HP y MP serán restaurados a los valores previos al combate.",
                DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("Resumen del combate");
        DiseñoConsola.printMessage("Derrota.", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Muestra el mensaje de victoria y pide elegir mejora.
     * 
     * @param hpAntes  HP antes de restaurar.
     * @param mpAntes  MP antes de restaurar.
     * @param ataque   Ataque actual.
     * @param defensa  Defensa actual.
     * @param hpMaximo HP máximo actual.
     * @param mpMaximo MP máximo actual.
     * @return La opción elegida (1 para ataque, 2 para defensa, 3 para HP, 4 para
     *         MP).
     */
    public int mostrarMensajeVictoriaYMejora(int hpAntes, int mpAntes, int ataque, int defensa, int hpMaximo,
            int mpMaximo) {
        DiseñoConsola.setBorderStyle(DiseñoConsola.BorderStyle.DOUBLE);
        DiseñoConsola.printHeader("¡VICTORIA ÉPICA!");
        DiseñoConsola.printSuccess("Has derrotado al enemigo y puedes continuar tu aventura.");
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("¡RECOMPENSAS!");
        DiseñoConsola.printDivider();

        DiseñoConsola.printMessage(DiseñoConsola.ANSI_CYAN + "ESTADÍSTICAS RECUPERADAS:" + DiseñoConsola.ANSI_RESET,
                69);
        DiseñoConsola.printMessage("-------------------------------------------------------");

        DiseñoConsola.printMessage("Vitalidad: " + hpAntes + " HP --> " + hpMaximo + " HP");
        DiseñoConsola.printMessage("Energía mágica: " + mpAntes + " MP --> " + mpMaximo + " MP");

        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("MEJORA DE ESTADÍSTICAS");
        DiseñoConsola.printMessage("Como campeón del combate, puedes mejorar una de tus estadísticas:",
                DiseñoConsola.TextAlign.CENTER);

        DiseñoConsola.printOption(1, "Ataque (actual: " + ataque + " --> " + (ataque + 1) + ")");
        DiseñoConsola.printOption(2, "Defensa (actual: " + defensa + " --> " + (defensa + 1) + ")");
        DiseñoConsola.printOption(3, "Vida máxima (actual: " + hpMaximo + " --> " + (hpMaximo + 10) + " HP)");
        DiseñoConsola.printOption(4, "Magia máxima (actual: " + mpMaximo + " --> " + (mpMaximo + 10) + " MP)");

        DiseñoConsola.printFooter();
        return VistaConsola.leerEnteroEnRango("Elige qué mejorar (1-4): ", 1, 4);
    }

    /**
     * Muestra el mensaje final según la mejora elegida.
     * 
     * @param opcion La opción elegida (1 para ataque, 2 para defensa, 3 para HP,
     *               4 para MP, otro valor para opción inválida).
     */
    public void mostrarMensajeMejora(int opcion) {
        DiseñoConsola.printHeader("MEJORA APLICADA");

        if (opcion == 1) {
            DiseñoConsola.printSuccess("¡Tu ataque ha aumentado en 1 punto! Ahora eres más fuerte.");
        } else if (opcion == 2) {
            DiseñoConsola.printSuccess("¡Tu defensa ha aumentado en 1 punto! Ahora eres más resistente.");
        } else if (opcion == 3) {
            DiseñoConsola.printSuccess("¡Tu vida máxima ha aumentado en 10 puntos! Ahora puedes resistir más daño.");
        } else if (opcion == 4) {
            DiseñoConsola.printSuccess(
                    "¡Tu energía mágica máxima ha aumentado en 10 puntos! Ahora puedes usar más habilidades.");
        } else {
            DiseñoConsola.printError("Opción no válida. Has perdido la oportunidad de mejorar.");
        }

        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("Resumen del combate");
        DiseñoConsola.printMessage("Victoria. ¡Felicidades, campeón!", DiseñoConsola.TextAlign.CENTER);
        DiseñoConsola.printFooter();
    }

    /**
     * Muestra mensaje de error en caso de excepción.
     * 
     * @param e La excepción ocurrida.
     */
    public void mostrarError(Exception e) {
        DiseñoConsola.printHeader("ERROR EN EL COMBATE");
        DiseñoConsola.printError("Error en la entrada de datos. Se finaliza el combate.");
        DiseñoConsola.printMessage("Tipo de error: " + e.getClass().getName());
        DiseñoConsola.printFooter();
        e.printStackTrace();
    }

    public void mostrarMensajeDefensaActiva() {
        DiseñoConsola.printWarning("¡Ya estás en modo defensa! No puedes activar otro.");
        DiseñoConsola.printWarning("Pierdes tu turno mientras te decides.");
        VistaConsola.pausar();
    }
}

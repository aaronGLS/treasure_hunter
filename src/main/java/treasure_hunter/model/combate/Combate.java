package treasure_hunter.model.combate;

import treasure_hunter.model.entidades.Enemigo;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.Utilidades;
import treasure_hunter.view.menus.combate.MenuCombate;

/**
 * Clase que gestiona el minijuego de combate entre el jugador y un enemigo.
 * Retorna:
 * 1 -> Victoria del jugador.
 * 0 -> El jugador opta por huir.
 * -1 -> Derrota del jugador.
 */
public class Combate {
    private Personaje jugador;
    private Enemigo enemigo;
    private boolean permiteHuida;
    private MenuCombate menuCombate;
    private boolean defendiendo;
    private int turnosDefensa;
    private int defensaOriginal;
    private int hpInicial;
    private int mpInicial;

    /**
     * Constructor para iniciar un combate.
     * 
     * @param jugador      El jugador.
     * @param permiteHuida Indica si se permite huir en este combate.
     */
    public Combate(Personaje jugador, boolean permiteHuida) {
        this.jugador = jugador;
        this.permiteHuida = permiteHuida;
        this.enemigo = new Enemigo(jugador);
        this.defendiendo = false;
        this.turnosDefensa = 0;
        this.defensaOriginal = jugador.getDefensa();
        this.menuCombate = new MenuCombate();
        this.hpInicial = jugador.getHp();
        this.mpInicial = jugador.getMp();
    }

    /**
     * Inicia el combate y retorna el resultado:
     * 1 -> Victoria, 0 -> Huida, -1 -> Derrota.
     * 
     * @return Resultado del combate.
     */
    public int iniciarCombate() {
        menuCombate.mostrarInicioCombate(enemigo);

        try {
            while (jugador.getHp() > 0 && enemigo.getHp() > 0) {
                menuCombate.mostrarOpciones(permiteHuida, jugador, defendiendo, turnosDefensa);
                int opcion = menuCombate.capturarOpcionCombate();

                if (permiteHuida && opcion == 4) {
                    return manejarHuida();
                }

                procesarTurnoJugador(opcion);

                if (enemigo.getHp() <= 0) {
                    break;
                }

                procesarTurnoEnemigo();
                actualizarEstadoDefensa();
                menuCombate.mostrarEstadoCombateDetallado(
                        jugador.getHp(),
                        jugador.getHpMaximo(),
                        jugador.getMp(),
                        jugador.getMpMaximo(),
                        enemigo.getHp());
            }

            return finalizarCombate();

        } catch (Exception e) {
            menuCombate.mostrarError(e);
            return -1;
        }
    }

    /**
     * Procesa el turno del jugador según la opción elegida.
     * 
     * @param opcion La opción elegida por el jugador.
     */
    private void procesarTurnoJugador(int opcion) {
        switch (opcion) {
            case 1: // Atacar
                realizarAtaque();
                break;
            case 2: // Defender
                realizarDefensa();
                break;
            case 3: // Curar
                realizarCuracion();
                break;
            default:
                menuCombate.mostrarMensajeOpcionInvalida();
        }
    }

    /**
     * Realiza un ataque del jugador al enemigo.
     */
    private void realizarAtaque() {
        int ataqueBase = jugador.getAtaque();
        int dañoCalculado = jugador.atacar();
        double reduccionPorDefensa = enemigo.getDefensa() / 10;
        int dañoFinal = (int) Math.round(dañoCalculado - reduccionPorDefensa);

        if (dañoFinal < 0)
            dañoFinal = 0;

        enemigo.setHp(enemigo.getHp() - dañoFinal);

        menuCombate.mostrarMensajeAtaqueDetallado(
                ataqueBase,
                dañoCalculado,
                enemigo.getDefensa(),
                reduccionPorDefensa,
                dañoFinal,
                enemigo.getHp());
    }

    /**
     * Activa la defensa del jugador si tiene MP suficiente.
     */
    private void realizarDefensa() {
        if (jugador.getMp() > 0) {
            if (defendiendo) {
                menuCombate.mostrarMensajeDefensaActiva();
                return;

            }

            jugador.consumirMana(1);
            defensaOriginal = jugador.getDefensa();
            jugador.setDefensa((int) (jugador.getDefensa() * 1.5));
            double defensaActual = (double)jugador.getDefensa();
            defendiendo = true;
            turnosDefensa = 2;
            menuCombate.mostrarMensajeDefensa(defensaOriginal, defensaActual);
        } else {
            menuCombate.mostrarMensajeMPInsuficiente("defenderte");
        }
    }

    /**
     * Realiza una curación del jugador si tiene MP suficiente.
     */
    private void realizarCuracion() {
        if (jugador.getMp() > 0) {
            int curacion = Utilidades.generarNumeroAleatorio(5, 15);
            int hpAntes = jugador.getHp();
            jugador.curar(curacion);
            jugador.consumirMana(1);

            menuCombate.mostrarMensajeCuracionDetallado(
                    curacion,
                    hpAntes,
                    jugador.getHp(),
                    jugador.getHpMaximo());
        } else {
            menuCombate.mostrarMensajeMPInsuficiente("curarte");
        }
    }

    /**
     * Maneja la acción de huida del jugador.
     * 
     * @return 0 para indicar huida.
     */
    private int manejarHuida() {
        jugador.incrementarVecesHuido();
        menuCombate.mostrarMensajeHuida();
        return 0;
    }

    /**
     * Procesa el turno del enemigo.
     */
    public void procesarTurnoEnemigo() {
        int dañoBase = enemigo.atacar();
        double reduccionPasiva = jugador.getDefensa() / 10;
        int dañoReducidoPasivo = dañoBase - (int) reduccionPasiva;
        int dañoFinal = dañoReducidoPasivo;

        double reduccionPorcentual = 0;
        double reduccionActiva = 0;

        int hpAntes = jugador.getHp();

        if (defendiendo) {
            reduccionPorcentual =  (dañoReducidoPasivo * 0.15);
            dañoFinal = (int) (dañoReducidoPasivo * 0.85);

            reduccionActiva = jugador.getDefensa() / 6;
            dañoFinal =  (int) Math.round(dañoFinal - reduccionActiva);
        }

        if (dañoFinal < 0)
            dañoFinal = 0;

        jugador.recibirDaño(dañoFinal);
 
        menuCombate.mostrarTurnoEnemigoDetallado(
                defendiendo,
                dañoBase,
                reduccionPasiva,
                reduccionPorcentual,
                reduccionActiva,
                dañoFinal,
                hpAntes,
                jugador.getHp(),
                jugador.getHpMaximo());
    }

    /**
     * Actualiza el estado de la defensa al final del turno.
     */
    private void actualizarEstadoDefensa() {
        if (defendiendo) {
            turnosDefensa--;
            boolean defensaTerminada = turnosDefensa <= 0;
            menuCombate.mostrarEstadoDefensa(turnosDefensa, defensaTerminada, defensaOriginal);

            if (defensaTerminada) {
                jugador.setDefensa(defensaOriginal);
                defendiendo = false;
            }
        }
    }

    /**
     * Finaliza el combate y retorna el resultado.
     * 
     * @return 1 para victoria, -1 para derrota.
     */
    private int finalizarCombate() {
        if (jugador.getHp() <= 0) {
            return manejarDerrota();
        } else if (enemigo.getHp() <= 0) {
            return manejarVictoria();
        }
        return -1;
    }

    /**
     * Maneja la derrota del jugador.
     * 
     * @return -1 para indicar derrota.
     */
    private int manejarDerrota() {
        menuCombate.mostrarMensajeDerrota();

        jugador.setHp(hpInicial);
        jugador.setMp(mpInicial);
        jugador.setDefensa(defensaOriginal);

        return -1;
    }

    /**
     * Maneja la victoria del jugador.
     * 
     * @return 1 para indicar victoria.
     */
    private int manejarVictoria() {
        int hpAntes = jugador.getHp();
        int mpAntes = jugador.getMp();
        jugador.setHp(jugador.getHpMaximo());
        jugador.setMp(jugador.getMpMaximo());
        jugador.setDefensa(defensaOriginal);
        jugador.incrementarBatallasGanadas();

        int eleccion = menuCombate.mostrarMensajeVictoriaYMejora(hpAntes, mpAntes, jugador.getAtaque(),
                jugador.getDefensa(), jugador.getHpMaximo(), jugador.getMpMaximo());

        aplicarMejora(eleccion);

        menuCombate.mostrarMensajeMejora(eleccion);
        return 1;
    }

    /**
     * Aplica la mejora seleccionada por el jugador tras ganar el combate.
     * 
     * @param eleccion Opción de mejora elegida por el jugador.
     */
    private void aplicarMejora(int eleccion) {
        switch (eleccion) {
            case 1: // Aumentar ataque
                jugador.setAtaque(jugador.getAtaque() + 1);
                break;
            case 2: // Aumentar defensa
                jugador.setDefensa(jugador.getDefensa() + 1);
                break;
            case 3: // Aumentar HP máximo
                jugador.setHpMaximo(jugador.getHpMaximo() + 10);
                jugador.setHp(jugador.getHpMaximo());
                break;
            case 4: // Aumentar MP máximo
                jugador.setMpMaximo(jugador.getMpMaximo() + 10);
                jugador.setMp(jugador.getMpMaximo());
                break;
        }
    }
}

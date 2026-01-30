package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.combate.Combate;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa una casilla de enemigos, la cual inicia un combate al
 * ser activada.
 */
public class CasillaEnemigos extends Casilla {
    private boolean permiteHuida;
    private int penalizacion;
    private boolean derrotado;
    private int nivelEnemigo;
    private boolean usarReubicacion;
    private int destinoReubicacionFila;
    private int destinoReubicacionColumna;
    private String tipoPenalizacion;
    private boolean esPorcentaje;

    /**
     * Constructor para una casilla de enemigos que utiliza penalización.
     * 
     * @param fila             Fila en el mapa.
     * @param columna          Columna en el mapa.
     * @param permiteHuida     Indica si se permite huir del combate.
     * @param penalizacion     Valor de la penalización a aplicar en caso de
     *                         derrota.
     * @param tipoPenalizacion Tipo de penalización: "HP", "MP" o "AMBOS".
     * @param esPorcentaje     Indica si la penalización es un porcentaje (true) o
     *                         valor fijo (false).
     */
    public CasillaEnemigos(int fila, int columna, boolean permiteHuida, int penalizacion,
            String tipoPenalizacion, boolean esPorcentaje) {
        super(fila, columna, "enemigos");
        this.permiteHuida = permiteHuida;
        this.penalizacion = penalizacion;
        this.usarReubicacion = false;
        this.tipoPenalizacion = tipoPenalizacion;
        this.esPorcentaje = esPorcentaje;
        this.derrotado = false;
        this.nivelEnemigo = 1;
    }

    /**
     * Constructor para una casilla de enemigos que reubica al jugador en caso de
     * derrota.
     * 
     * @param fila           Fila en el mapa.
     * @param columna        Columna en el mapa.
     * @param permiteHuida   Indica si se permite huir del combate.
     * @param destinoFila    Fila destino para reubicación en caso de derrota.
     * @param destinoColumna Columna destino para reubicación en caso de derrota.
     */
    public CasillaEnemigos(int fila, int columna, boolean permiteHuida,
            int destinoFila, int destinoColumna) {
        super(fila, columna, "enemigos");
        this.permiteHuida = permiteHuida;
        this.usarReubicacion = true;
        this.destinoReubicacionFila = destinoFila;
        this.destinoReubicacionColumna = destinoColumna;
    }

    /**
     * Aplica el efecto de la casilla de enemigos iniciando un combate.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        DiseñoConsola.printHeader("CASILLA DE ENEMIGOS");

        if (derrotado) {
            DiseñoConsola.printMessage("Ya derrotaste al enemigo en esta casilla.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
            return;
        }

        DiseñoConsola.printWarning("¡Un enemigo aparece y te desafía!");
        DiseñoConsola.printFooter();
        VistaConsola.pausar();

        personaje.incrementarCombatesRealizados();
        Combate combate = new Combate(personaje, permiteHuida);
        int resultado = combate.iniciarCombate();

        if (resultado == 1) {
            DiseñoConsola.printHeader("¡VICTORIA!");
            DiseñoConsola.printSuccess("Has derrotado a tus enemigos y puedes continuar tu búsqueda.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        } else if (resultado == 0) {
            DiseñoConsola.printHeader("ESCAPASTE");
            DiseñoConsola.printWarning("Lograste huir del combate, pero el enemigo permanece en esta casilla.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        } else {
            personaje.incrementarBatallasPerdidas();
            DiseñoConsola.printHeader("DERROTADO");
            DiseñoConsola.printError("Has sido vencido por tus enemigos.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();

            if (usarReubicacion) {
                personaje.setPosFila(destinoReubicacionFila);
                personaje.setPosColumna(destinoReubicacionColumna);
                DiseñoConsola.printHeader("REUBICACIÓN");
                DiseñoConsola.printMessage("Como consecuencia de tu derrota, has sido reubicado");
                DiseñoConsola.printMessage(
                        "a la posición (" + destinoReubicacionFila + ", " + destinoReubicacionColumna + ").");
                DiseñoConsola.printFooter();
                VistaConsola.pausar();
            } else {
                DiseñoConsola.printHeader("PENALIZACIÓN");
                DiseñoConsola.printWarning("Sufrirás una penalización por tu derrota:");
                DiseñoConsola.printFooter();
                VistaConsola.pausar();
                aplicarPenalizacion(personaje);
            }
        }
    }

    /**
     * Aplica la penalización al personaje según el tipo y porcentaje especificados.
     * 
     * @param personaje El jugador que recibe la penalización.
     */
    private void aplicarPenalizacion(Personaje personaje) {
        int valorPenalizacion = penalizacion;
        DiseñoConsola.printHeader("APLICANDO PENALIZACIÓN");

        if (esPorcentaje) {
            if ("HP".equalsIgnoreCase(tipoPenalizacion) || "AMBOS".equalsIgnoreCase(tipoPenalizacion)) {
                int penalizacionHP = (personaje.getHp() * valorPenalizacion) / 100;
                personaje.recibirDaño(penalizacionHP);
                DiseñoConsola.printError("Tu energía vital (HP) se ha reducido un " + valorPenalizacion +
                        "% (" + penalizacionHP + " puntos)");
                DiseñoConsola.printMessage("HP actual: " + personaje.getHp());
            }

            if ("MP".equalsIgnoreCase(tipoPenalizacion) || "AMBOS".equalsIgnoreCase(tipoPenalizacion)) {
                int penalizacionMP = (personaje.getMp() * valorPenalizacion) / 100;
                personaje.consumirMana(penalizacionMP);
                DiseñoConsola.printError("Tu energía mágica (MP) se ha reducido un " + valorPenalizacion +
                        "% (" + penalizacionMP + " puntos)");
                DiseñoConsola.printMessage("MP actual: " + personaje.getMp());
            }
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        } else {
            if ("HP".equalsIgnoreCase(tipoPenalizacion) || "AMBOS".equalsIgnoreCase(tipoPenalizacion)) {
                personaje.recibirDaño(valorPenalizacion);
                DiseñoConsola.printError("Tu energía vital (HP) se ha reducido en " + valorPenalizacion + " puntos");
                DiseñoConsola.printMessage("HP actual: " + personaje.getHp());
            }

            if ("MP".equalsIgnoreCase(tipoPenalizacion) || "AMBOS".equalsIgnoreCase(tipoPenalizacion)) {
                personaje.consumirMana(valorPenalizacion);
                DiseñoConsola.printError("Tu energía mágica (MP) se ha reducido en " + valorPenalizacion + " puntos");
                DiseñoConsola.printMessage("MP actual: " + personaje.getMp());
            }
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        }
    }

    /**
     * Devuelve la representación en consola de una casilla de enemigos.
     * 
     * @return "E*" que indica casilla de combate.
     */
    @Override
    public String mostrar() {
        return derrotado ? "E!" : "E*";
    }

    /**
     * Obtiene el nivel del enemigo.
     * 
     * @return Nivel del enemigo
     */
    public int getNivelEnemigo() {
        return nivelEnemigo;
    }

    /**
     * Establece el nivel del enemigo.
     * 
     * @param nivelEnemigo Nuevo nivel
     */
    public void setNivelEnemigo(int nivelEnemigo) {
        this.nivelEnemigo = nivelEnemigo;
    }

    /**
     * Indica si el enemigo ha sido derrotado.
     * 
     * @return true si ya fue derrotado, false en caso contrario
     */
    public boolean isDerrotado() {
        return derrotado;
    }

    /**
     * Establece el estado de derrota del enemigo.
     * 
     * @param derrotado true si está derrotado, false si no
     */
    public void setDerrotado(boolean derrotado) {
        this.derrotado = derrotado;
    }

    /**
     * Obtiene el valor de la penalización.
     * 
     * @return Valor de penalización
     */
    public int getPenalizacion() {
        return penalizacion;
    }

    /**
     * Establece el valor de la penalización.
     * 
     * @param penalizacion Nuevo valor
     */
    public void setPenalizacion(int penalizacion) {
        this.penalizacion = penalizacion;
    }

    /**
     * Indica si se permite huir del combate.
     * 
     * @return true si permite huida, false en caso contrario
     */
    public boolean isPermiteHuida() {
        return permiteHuida;
    }

    /**
     * Establece si se permite huir del combate.
     * 
     * @param permiteHuida true para permitir huida, false para no permitirla
     */
    public void setPermiteHuida(boolean permiteHuida) {
        this.permiteHuida = permiteHuida;
    }

    /**
     * Obtiene el tipo de penalización.
     * 
     * @return "HP", "MP" o "AMBOS"
     */
    public String getTipoPenalizacion() {
        return tipoPenalizacion;
    }

    /**
     * Establece el tipo de penalización.
     * 
     * @param tipoPenalizacion "HP", "MP" o "AMBOS"
     */
    public void setTipoPenalizacion(String tipoPenalizacion) {
        this.tipoPenalizacion = tipoPenalizacion;
    }

    /**
     * Indica si la penalización es un porcentaje.
     * 
     * @return true si es porcentaje, false si es valor absoluto
     */
    public boolean isEsPorcentaje() {
        return esPorcentaje;
    }

    /**
     * Establece si la penalización es porcentual.
     * 
     * @param esPorcentaje true para porcentaje, false para valor absoluto
     */
    public void setEsPorcentaje(boolean esPorcentaje) {
        this.esPorcentaje = esPorcentaje;
    }

    /**
     * Indica si se usa reubicación en caso de derrota.
     * 
     * @return true para reubicación, false para penalización
     */
    public boolean isUsarReubicacion() {
        return usarReubicacion;
    }

    /**
     * Establece si se usa reubicación en caso de derrota.
     * 
     * @param usarReubicacion true para reubicación, false para penalización
     */
    public void setUsarReubicacion(boolean usarReubicacion) {
        this.usarReubicacion = usarReubicacion;
    }

    /**
     * Obtiene la fila de reubicación.
     * 
     * @return Fila destino
     */
    public int getDestinoReubicacionFila() {
        return destinoReubicacionFila;
    }

    /**
     * Establece la fila de reubicación.
     * 
     * @param fila Nueva fila destino
     */
    public void setDestinoReubicacionFila(int fila) {
        this.destinoReubicacionFila = fila;
    }

    /**
     * Obtiene la columna de reubicación.
     * 
     * @return Columna destino
     */
    public int getDestinoReubicacionColumna() {
        return destinoReubicacionColumna;
    }

    /**
     * Establece la columna de reubicación.
     * 
     * @param columna Nueva columna destino
     */
    public void setDestinoReubicacionColumna(int columna) {
        this.destinoReubicacionColumna = columna;
    }
}

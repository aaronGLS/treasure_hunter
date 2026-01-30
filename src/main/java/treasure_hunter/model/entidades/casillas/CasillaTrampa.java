package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa una casilla trampa, la cual resta puntos de vida o maná
 * al jugador.
 */
public class CasillaTrampa extends Casilla {
    private int cantidadARestar;
    private String tipoPenalizacion;
    private boolean activada;

    /**
     * Constructor para una casilla trampa.
     * 
     * @param fila             Fila en el mapa.
     * @param columna          Columna en el mapa.
     * @param cantidadARestar  Cantidad de puntos a restar.
     * @param tipoPenalizacion Tipo de penalización ("HP" o "MP").
     */
    public CasillaTrampa(int fila, int columna, int cantidadARestar, String tipoPenalizacion) {
        super(fila, columna, "trampa");
        this.cantidadARestar = cantidadARestar;
        this.tipoPenalizacion = tipoPenalizacion;
        this.activada = false;
    }

    /**
     * Aplica el efecto de la trampa restando puntos de vida o maná al jugador.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        DiseñoConsola.printHeader("CASILLA DE TRAMPA");

        if (!activada) {
            if (tipoPenalizacion.equalsIgnoreCase("HP")) {
                personaje.recibirDaño(cantidadARestar);
                DiseñoConsola.printError("¡Has perdido " + cantidadARestar + " puntos de salud!");
                DiseñoConsola.printMessage("Salud actual: " + personaje.getHp());
            } else if (tipoPenalizacion.equalsIgnoreCase("MP")) {
                personaje.consumirMana(cantidadARestar);
                DiseñoConsola.printError("¡Has perdido " + cantidadARestar + " puntos de maná!");
                DiseñoConsola.printMessage("Maná actual: " + personaje.getMp());
            }
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        } else {
            DiseñoConsola.printWarning("Esta trampa ya ha sido activada anteriormente.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        }
    }

    /**
     * Devuelve la representación en consola de una casilla trampa.
     * 
     * @return "T" que indica una trampa.
     */
    @Override
    public String mostrar() {
        return activada ? "T!" : "T?";
    }

    /**
     * Obtiene la cantidad de puntos que resta la trampa.
     * 
     * @return Cantidad a restar.
     */
    public int getDaño() {
        return cantidadARestar;
    }

    /**
     * Establece la cantidad de puntos a restar.
     * 
     * @param cantidad Nueva cantidad.
     */
    public void setDaño(int cantidad) {
        this.cantidadARestar = cantidad;
    }

    /**
     * Obtiene el tipo de penalización.
     * 
     * @return "HP" o "MP".
     */
    public String getTipoPenalizacion() {
        return tipoPenalizacion;
    }

    /**
     * Establece el tipo de penalización.
     * 
     * @param tipo "HP" o "MP".
     */
    public void setTipoPenalizacion(String tipo) {
        this.tipoPenalizacion = tipo;
    }

    /**
     * Indica si la trampa ya ha sido activada.
     * 
     * @return true si ya fue activada, false en caso contrario.
     */
    public boolean isActivada() {
        return activada;
    }

    /**
     * Establece el estado de activación de la trampa.
     * 
     * @param activada true si está activada, false si no.
     */
    public void setActivada(boolean activada) {
        this.activada = activada;
    }
}

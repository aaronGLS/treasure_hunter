package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa una casilla de energía, que recupera puntos de vida o
 * maná del jugador.
 */
public class CasillaEnergia extends Casilla {
    private int cantidadRecuperacion;
    private String tipoEnergia;

    /**
     * Constructor para una casilla de energía.
     * 
     * @param fila                 Fila en el mapa.
     * @param columna              Columna en el mapa.
     * @param cantidadRecuperacion Porcentaje de recuperación (del 1 al 100).
     * @param tipoEnergia          Tipo de energía a recuperar ("HP" o "MP").
     */
    public CasillaEnergia(int fila, int columna, int cantidadRecuperacion, String tipoEnergia) {
        super(fila, columna, "energia");
        this.cantidadRecuperacion = cantidadRecuperacion;
        this.tipoEnergia = tipoEnergia;
    }

    /**
     * Aplica el efecto de recuperación porcentual al jugador.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        DiseñoConsola.printHeader("CASILLA DE ENERGÍA");

        if (tipoEnergia.equalsIgnoreCase("HP")) {
            int hpAnterior = personaje.getHp();
            int hpMaximo = personaje.getHpMaximo();
            int cantidadARecuperar = (int) Math.ceil(hpMaximo * cantidadRecuperacion / 100.0);

            personaje.curar(cantidadARecuperar);
            int hpNuevo = personaje.getHp();
            int recuperadoReal = hpNuevo - hpAnterior;

            DiseñoConsola.printSuccess("¡Has recuperado " + recuperadoReal + " puntos de vida! (" + cantidadRecuperacion
                    + "% de tu vida máxima)");
            DiseñoConsola.printMessage("Salud actual: " + hpNuevo + "/" + hpMaximo + " HP");
        } else if (tipoEnergia.equalsIgnoreCase("MP")) {
            int mpAnterior = personaje.getMp();
            int mpMaximo = personaje.getMpMaximo();
            int cantidadARecuperar = (int) Math.ceil(mpMaximo * cantidadRecuperacion / 100.0);

            personaje.incrementarMp(cantidadARecuperar);
            int mpNuevo = personaje.getMp();
            int recuperadoReal = mpNuevo - mpAnterior;

            DiseñoConsola.printSuccess("¡Has recuperado " + recuperadoReal + " puntos de maná! (" + cantidadRecuperacion
                    + "% de tu maná máximo)");
            DiseñoConsola.printMessage("Maná actual: " + mpNuevo + "/" + mpMaximo + " MP");
        }
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Devuelve la representación en consola de una casilla de energía.
     * 
     * @return "E" que indica energía.
     */
    @Override
    public String mostrar() {
        return "E";
    }

    /**
     * Obtiene el porcentaje de recuperación de esta casilla.
     * 
     * @return Porcentaje de recuperación (del 1 al 100).
     */
    public int getCantidadRecuperacion() {
        return cantidadRecuperacion;
    }

    /**
     * Establece el porcentaje de recuperación de esta casilla.
     * 
     * @param cantidadRecuperacion Nuevo porcentaje de recuperación (del 1 al 100).
     */
    public void setCantidadRecuperacion(int cantidadRecuperacion) {
        this.cantidadRecuperacion = cantidadRecuperacion;
    }

    /**
     * Obtiene el tipo de energía que recupera esta casilla.
     * 
     * @return "HP" o "MP" según el tipo de energía.
     */
    public String getTipoEnergia() {
        return tipoEnergia;
    }

    /**
     * Establece el tipo de energía que recupera esta casilla.
     * 
     * @param tipoEnergia "HP" para vida o "MP" para maná.
     */
    public void setTipoEnergia(String tipoEnergia) {
        this.tipoEnergia = tipoEnergia;
    }
}

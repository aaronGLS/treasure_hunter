package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa la casilla del tesoro.
 * Visualmente similar a una casilla normal, pero su efecto marca la victoria
 * del juego.
 */
public class CasillaTesoro extends Casilla {
    private boolean reclamado;

    /**
     * Constructor para la casilla del tesoro.
     * 
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     */
    public CasillaTesoro(int fila, int columna) {
        super(fila, columna, "tesoro");
        this.reclamado = false;
    }

    /**
     * Al aplicar el efecto, marca la partida como ganada.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        if (!reclamado) {
            personaje.setHaEncontradoTesoro(true);
            reclamado = true;

            DiseñoConsola.printHeader("TESORO ENCONTRADO");
            DiseñoConsola.printSuccess("¡FELICIDADES! Has encontrado el tesoro");
            DiseñoConsola.printSuccess("y completado tu misión con éxito.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        } else {
            DiseñoConsola.printHeader("TESORO YA RECLAMADO");
            DiseñoConsola.printMessage("Ya has reclamado este tesoro.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        }
    }

    /**
     * Devuelve la representación en consola de la casilla del tesoro.
     * 
     * @return "T" que indica el tesoro.
     */
    @Override
    public String mostrar() {
        return reclamado ? "$" : "N";
    }

    /**
     * Indica si el tesoro ya ha sido reclamado por el jugador.
     * 
     * @return true si ya se reclamó el tesoro, false en caso contrario.
     */
    public boolean isReclamado() {
        return reclamado;
    }

    /**
     * Establece el estado de reclamación del tesoro.
     * 
     * @param reclamado true si está reclamado, false si no.
     */
    public void setReclamado(boolean reclamado) {
        this.reclamado = reclamado;
    }
}

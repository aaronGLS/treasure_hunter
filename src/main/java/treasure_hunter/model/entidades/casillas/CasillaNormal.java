package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase que representa una casilla normal, sin efectos especiales.
 */
public class CasillaNormal extends Casilla {

    /**
     * Constructor para una casilla normal.
     * 
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     */
    public CasillaNormal(int fila, int columna) {
        super(fila, columna, "normal");
    }

    /**
     * No aplica ningún efecto al personaje, pero muestra un mensaje informativo.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        VistaConsola.mostrarMensajeLinea("\n-- Casilla normal: sin efectos especiales --");
    }

    /**
     * Devuelve la representación en consola de una casilla normal.
     * 
     * @return "N" que indica una casilla normal.
     */
    @Override
    public String mostrar() {
        return "N";
    }
}

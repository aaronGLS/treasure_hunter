package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.entidades.Personaje;

/**
 * Clase abstracta que define la estructura base y la interfaz de comportamiento
 * para cualquier tipo de casilla en el mapa.
 */
public abstract class Casilla {
    protected int fila;
    protected int columna;
    protected String tipo;

    /**
     * Constructor de la clase Casilla.
     * 
     * @param fila    Fila en el mapa.
     * @param columna Columna en el mapa.
     * @param tipo    Tipo de casilla (por ejemplo, "normal", "trampa", etc.).
     */
    public Casilla(int fila, int columna, String tipo) {
        this.fila = fila;
        this.columna = columna;
        this.tipo = tipo;
    }

    /**
     * Método abstracto que define el efecto que la casilla tendrá sobre el
     * personaje.
     * 
     * @param personaje El jugador que activa la casilla.
     */
    public abstract void aplicarEfecto(Personaje personaje);

    /**
     * Método abstracto que devuelve la representación en consola de la casilla.
     * 
     * @return Cadena representativa de la casilla.
     */
    public abstract String mostrar();

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public String getTipo() {
        return tipo;
    }
}

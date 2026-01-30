package treasure_hunter.model.entidades;

import treasure_hunter.model.util.Utilidades;

/**
 * Clase que representa al enemigo en el minijuego de combate.
 * Sus estadísticas se generan aleatoriamente basándose en las del personaje.
 */
public class Enemigo {
    private int hp;
    private int mp;
    private int ataque;
    private int defensa;

    /**
     * Constructor que inicializa las estadísticas del enemigo usando la fórmula:
     * valor del personaje ± (valor del personaje / 2).
     * 
     * @param personaje Personaje de referencia para generar las estadísticas.
     */
    public Enemigo(Personaje personaje) {
        this.hp = generarEstadisticaAleatoria(personaje.getHp());
        this.mp = generarEstadisticaAleatoria(personaje.getMp());
        this.ataque = generarEstadisticaAleatoria(personaje.getAtaque());
        this.defensa = generarEstadisticaAleatoria(personaje.getDefensa());
    }

    /**
     * Simula un ataque del enemigo.
     * 
     * @return Valor de daño basado en su ataque.
     */
    public int atacar() {
        return (int) Math.round(this.ataque * 0.75);
    }

    /**
     * Recibe daño del jugador.
     * 
     * @param daño Cantidad de daño a recibir.
     */
    public void recibirDaño(int daño) {
        this.hp -= daño;
        if (hp < 0) {
            hp = 0;

        }
    }

    /**
     * Método auxiliar que genera una estadística aleatoria.
     * 
     * @param valorBase Valor base del personaje.
     * @param random    Objeto Random para números aleatorios.
     * @return Valor aleatorio en el rango [valorBase - (valorBase/2), valorBase +
     *         (valorBase/2)].
     */
    private int generarEstadisticaAleatoria(int valorBase) {
        int rango = valorBase / 2;
        int minimo = valorBase - rango;
        int maximo = valorBase + rango;
        return Utilidades.generarNumeroAleatorio(minimo, maximo);
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

}

package treasure_hunter;

import treasure_hunter.controller.ControladorJuego;

/**
 * Clase principal con interfaz de consola para jugar Treasure Hunter
 * Solo se encarga de iniciar el controlador del juego
 */
public class App {
    public static void main(String[] args) {
        ControladorJuego controlador = new ControladorJuego();
        controlador.iniciarJuego();
    }
}

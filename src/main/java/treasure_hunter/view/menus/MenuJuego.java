package treasure_hunter.view.menus;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.ConstantesJuego;

/**
 * Menú que se muestra cuando hay una partida en curso.
 * Ofrece opciones de juego como mover personaje, ver estado, etc.
 */
public class MenuJuego {
    private GestorJuego gestorJuego;

    /**
     * Constructor que inicializa los gestores necesarios.
     */
    public MenuJuego() {
        gestorJuego = GestorJuego.getInstancia();
    }

    /**
     * Muestra el menú de juego y retorna la opción seleccionada.
     * 
     * @return int la opción seleccionada por el usuario
     */
    public int mostrarMenu() {
        mostrarEstadoJuego();
        return mostrarOpcionesMenu();
    }

    /**
     * Muestra el estado actual del juego.
     */
    public void mostrarEstadoJuego() {
        Personaje p = gestorJuego.getPersonaje();
        DiseñoConsola.printHeader("ESTADO DEL JUEGO");
        DiseñoConsola.printTwoColumnLine("Personaje:", p.getNombre());
        DiseñoConsola.printTwoColumnLine("HP: " + p.getHp() + "/" + p.getHpMaximo(),
                "MP: " + p.getMp() + "/" + p.getMpMaximo());
        DiseñoConsola.printMessage("Posición: [" + p.getPosFila() + "," + p.getPosColumna() + "]");
    }

    /**
     * Muestra las opciones del menú de juego y devuelve la opción seleccionada.
     * 
     * @return int la opción seleccionada por el usuario
     */
    private int mostrarOpcionesMenu() {
        DiseñoConsola.printDivider();
        DiseñoConsola.printSubHeader("MENÚ DEL JUEGO");
        DiseñoConsola.printOption(1, "Mover personaje");
        DiseñoConsola.printOption(2, "Ver estado del personaje");
        DiseñoConsola.printOption(3, "Ver última pista");
        DiseñoConsola.printOption(4, "Ver historial de pistas");
        DiseñoConsola.printOption(5, "Guardar partida");
        DiseñoConsola.printOption(6, "Cargar partida");
        DiseñoConsola.printOption(7, "Mostrar mapa");
        DiseñoConsola.printOption(8, "Salir al menú principal");
        DiseñoConsola.printFooter();

        return VistaConsola.leerEnteroEnRango("Seleccione una opción: ", 1, 8);
    }

    /**
     * Muestra opciones de dirección y devuelve la selección del usuario.
     * 
     * @return String con la dirección seleccionada según las constantes del juego
     *         o null si cancela
     */
    public String seleccionarDireccion() {
        DiseñoConsola.printHeader("MOVER PERSONAJE");
        DiseñoConsola.printMessage("Seleccione dirección:");
        DiseñoConsola.printOption(1, "Arriba");
        DiseñoConsola.printOption(2, "Abajo");
        DiseñoConsola.printOption(3, "Derecha");
        DiseñoConsola.printOption(4, "Izquierda");
        DiseñoConsola.printOption(5, "Cancelar");
        DiseñoConsola.printFooter();

        int opcion = VistaConsola.leerEnteroEnRango("Dirección: ", 1, 5);

        switch (opcion) {
            case 1:
                return ConstantesJuego.DIRECCION_ARRIBA;
            case 2:
                return ConstantesJuego.DIRECCION_ABAJO;
            case 3:
                return ConstantesJuego.DIRECCION_DERECHA;
            case 4:
                return ConstantesJuego.DIRECCION_IZQUIERDA;
            case 5:
            default:
                return null;
        }
    }

    /**
     * Muestra el resultado de la partida.
     */
    public void mostrarResultadoPartida() {
        Personaje p = gestorJuego.getPersonaje();

        if (gestorJuego.isVictoriaLograda()) {
            DiseñoConsola.printHeader("¡VICTORIA!");
            DiseñoConsola.printSuccess("Has encontrado el tesoro y ganado el juego.");
            DiseñoConsola.printTwoColumnLine("Jugador:", p.getNombre());
            DiseñoConsola.printTwoColumnLine("Movimientos:", String.valueOf(p.getMovimientos()));
            DiseñoConsola.printTwoColumnLine("Batallas ganadas:", String.valueOf(p.getBatallasGanadas()));
        } else {
            DiseñoConsola.printHeader("FIN DEL JUEGO");
            DiseñoConsola.printError("Tu personaje ha sido derrotado.");
        }

        DiseñoConsola.printFooter();
        DiseñoConsola.pause();
    }
}

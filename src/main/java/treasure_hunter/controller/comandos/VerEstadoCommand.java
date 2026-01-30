package treasure_hunter.controller.comandos;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.gestion.GestorJuego;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Comando que se encarga de mostrar el estado actual del personaje.
 * Implementa el patrón Command para estandarizar su ejecución.
 */
public class VerEstadoCommand implements AbstractCommand {

    private GestorJuego juego;

    /**
     * Constructor que inicializa el comando.
     */
    public VerEstadoCommand() {
        this.juego = GestorJuego.getInstancia();
    }

    /**
     * Ejecuta la acción de mostrar el estado actual del personaje.
     * Presenta sus estadísticas, atributos y posición.
     * 
     * @return true si se mostró el estado correctamente, false en caso contrario.
     */
    @Override
    public boolean ejecutar() {
        try {
            Personaje personaje = juego.getPersonaje();

            if (personaje == null) {
                DiseñoConsola.setBorderStyle("ascii");
                DiseñoConsola.printError("No hay personaje en el juego.");
                return false;
            }

            if (!juego.isPartidaIniciada()) {
                DiseñoConsola.setBorderStyle("ascii");
                DiseñoConsola.printWarning("No hay una partida en curso actualmente.");
                return false;
            }

            DiseñoConsola.clearScreen();
            DiseñoConsola.setWidth(60);
            DiseñoConsola.printHeader("ESTADO DEL PERSONAJE");
            DiseñoConsola.printMessage("Nombre: " + personaje.getNombre());
            String indicadorSalud = obtenerIndicadorSalud(personaje.getHp());
            DiseñoConsola.printTwoColumnLine("Salud (HP): " + personaje.getHp(), indicadorSalud);
            DiseñoConsola.printMessage("Mana (MP): " + personaje.getMp());
            DiseñoConsola.printTwoColumnLine("Ataque: " + personaje.getAtaque(), "Defensa: " + personaje.getDefensa());
            DiseñoConsola.printDivider();
            DiseñoConsola.printSubHeader("ESTADISTICAS");
            DiseñoConsola.printMessage("Movimientos realizados: " + personaje.getMovimientos());
            DiseñoConsola.printMessage("Combates totales: " + personaje.getCombatesRealizados());
            int batallasGanadas = personaje.getBatallasGanadas();
            int combatesTotales = personaje.getCombatesRealizados();
            String tasaVictoria = (combatesTotales > 0)
                    ? String.format("(%.1f%%)", (batallasGanadas * 100.0 / combatesTotales))
                    : "(0%)";

            DiseñoConsola.printTwoColumnLine("Batallas ganadas: " + batallasGanadas, tasaVictoria);
            DiseñoConsola.printMessage("Batallas perdidas: " + personaje.getBatallasPerdidas());
            DiseñoConsola.printMessage("Veces que ha huido: " + personaje.getVecesHuido());
            DiseñoConsola.printDivider();
            DiseñoConsola.printSubHeader("UBICACION");

            Mapa mapa = juego.getMapa();
            DiseñoConsola.printMessage("Posicion: [" + personaje.getPosFila() + ", " + personaje.getPosColumna() + "]");
            DiseñoConsola.printMessage("Tamaño del mapa: " + mapa.getFilas() + "x" + mapa.getColumnas());

            int distanciaFila = Math.abs(personaje.getPosFila() - mapa.getTesoroFila());
            int distanciaColumna = Math.abs(personaje.getPosColumna() - mapa.getTesoroColumna());
            int distanciaTotal = distanciaFila + distanciaColumna;

            String indicadorDistancia = "";
            if (distanciaTotal > 10)
                indicadorDistancia = "Muy frio";
            else if (distanciaTotal > 7)
                indicadorDistancia = "Frio";
            else if (distanciaTotal > 4)
                indicadorDistancia = "Tibio";
            else if (distanciaTotal > 2)
                indicadorDistancia = "Caliente";
            else
                indicadorDistancia = "¡Muy caliente!";

            DiseñoConsola.printMessage("Cercania al tesoro: " + indicadorDistancia);
            DiseñoConsola.printDivider();
            DiseñoConsola.printSubHeader("ESTADO PARTIDA");
            DiseñoConsola.printMessage("Nombre de partida: " + juego.getNombrePartidaActual());

            if (juego.isPartidaTerminada()) {
                if (juego.isVictoriaLograda()) {
                    DiseñoConsola.printSuccess("¡VICTORIA! Has encontrado el tesoro.");
                } else {
                    DiseñoConsola.printError("Game Over. Has sido derrotado.");
                }
            } else if (personaje.getHaEncontradoTesoro()) {
                DiseñoConsola.printSuccess("¡FELICIDADES! Has encontrado el tesoro.");
            } else {
                DiseñoConsola.printMessage("Objetivo: Encuentra el tesoro escondido.");
            }

            DiseñoConsola.printFooter();

            return true;

        } catch (Exception e) {
            DiseñoConsola.printError("Error al mostrar el estado del personaje: " + e.getMessage());
            return false;
        }
    }

    /**
     * Genera un indicador visual del estado de salud del personaje.
     * 
     * @param hp Puntos de vida actuales
     * @return String con un indicador visual del estado de salud
     */
    private String obtenerIndicadorSalud(int hp) {
        if (hp <= 0)
            return "[DERROTADO]";
        if (hp < 20)
            return "[CRITICO]";
        if (hp < 50)
            return "[ALERTA]";
        if (hp < 80)
            return "[ESTABLE]";
        return "[EXCELENTE]";
    }
}

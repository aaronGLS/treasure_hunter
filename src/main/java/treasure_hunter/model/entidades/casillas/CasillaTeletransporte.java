package treasure_hunter.model.entidades.casillas;

import java.util.Random;
import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa una casilla de teletransporte.
 * Permite mover al jugador a otra ubicación, ya sea de forma aleatoria o fija.
 */
public class CasillaTeletransporte extends Casilla {
    private boolean teletransporteAleatorio;
    private int destinoFila;
    private int destinoColumna;
    private Mapa mapa;
    private static boolean enProcesoTeletransporte = false;

    /**
     * Constructor para una casilla de teletransporte.
     * 
     * @param fila                    Fila en el mapa.
     * @param columna                 Columna en el mapa.
     * @param teletransporteAleatorio Indica si el teletransporte es aleatorio.
     * @param destinoFila             Fila destino (si no es aleatorio).
     * @param destinoColumna          Columna destino (si no es aleatorio).
     */
    public CasillaTeletransporte(int fila, int columna, boolean teletransporteAleatorio, int destinoFila,
            int destinoColumna) {
        super(fila, columna, "teletransporte");
        this.teletransporteAleatorio = teletransporteAleatorio;
        this.destinoFila = destinoFila;
        this.destinoColumna = destinoColumna;
    }

    /**
     * Permite establecer el mapa desde el cual se seleccionará una casilla
     * aleatoria.
     * 
     * @param mapa Referencia al objeto Mapa.
     */
    public void setMapa(Mapa mapa) {
        this.mapa = mapa;
    }

    /**
     * Aplica el efecto de teletransporte al jugador.
     * Si el teletransporte es aleatorio y se ha establecido el mapa, se selecciona
     * una casilla aleatoria válida.
     * Si no es aleatorio, se utiliza la ubicación fija definida.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        if (enProcesoTeletransporte) {
            DiseñoConsola.printHeader("TELETRANSPORTE");
            DiseñoConsola.printWarning("¡¡ Se evitó un bucle de teletransporte !!");
            DiseñoConsola.printFooter();
            return;
        }

        enProcesoTeletransporte = true;
        int nuevaFila, nuevaColumna;

        DiseñoConsola.printHeader("TELETRANSPORTE");

        if (teletransporteAleatorio && mapa != null) {
            Random random = new Random();
            do {
                nuevaFila = random.nextInt(mapa.getFilas());
                nuevaColumna = random.nextInt(mapa.getColumnas());
            } while (!mapa.esMovimientoValido(nuevaFila, nuevaColumna));

            personaje.setPosFila(nuevaFila);
            personaje.setPosColumna(nuevaColumna);
            
            DiseñoConsola.printSuccess("¡TELETRANSPORTE ALEATORIO ACTIVADO!");
            DiseñoConsola.printMessage("Te has movido a la posición: (" + nuevaFila + ", " + nuevaColumna + ")");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        } else if (teletransporteAleatorio && mapa == null) {
            DiseñoConsola.printError("¡¡ ERROR: Teletransporte aleatorio no disponible !!");
            DiseñoConsola.printMessage("El mapa no está correctamente configurado.");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
            enProcesoTeletransporte = false;
            return;
        } else {
            nuevaFila = destinoFila;
            nuevaColumna = destinoColumna;
            personaje.setPosFila(nuevaFila);
            personaje.setPosColumna(nuevaColumna);
            
            DiseñoConsola.printSuccess("¡TELETRANSPORTE FIJO ACTIVADO!");
            DiseñoConsola.printMessage("Te has movido a la posición: (" + nuevaFila + ", " + nuevaColumna + ")");
            DiseñoConsola.printFooter();
            VistaConsola.pausar();
        }

        if (mapa != null) {
            Casilla casillaDestino = mapa.getMatrizCasillas()[nuevaFila][nuevaColumna];
            if (casillaDestino != null && !(casillaDestino instanceof CasillaTeletransporte)) {
                DiseñoConsola.printSubHeader("Activando efecto de la casilla destino...");
                casillaDestino.aplicarEfecto(personaje);
            }
        }

        enProcesoTeletransporte = false;
    }

    public boolean isTeletransporteAleatorio() {
        return teletransporteAleatorio;
    }

    public void setTeletransporteAleatorio(boolean teletransporteAleatorio) {
        this.teletransporteAleatorio = teletransporteAleatorio;
    }

    public int getDestinoFila() {
        return destinoFila;
    }

    public void setDestinoFila(int destinoFila) {
        this.destinoFila = destinoFila;
    }

    public int getDestinoColumna() {
        return destinoColumna;
    }

    public void setDestinoColumna(int destinoColumna) {
        this.destinoColumna = destinoColumna;
    }

    public Mapa getMapa() {
        return mapa;
    }

    /**
     * Devuelve la representación en consola de una casilla de teletransporte.
     * 
     * @return "X" que indica teletransporte.
     */
    @Override
    public String mostrar() {
        return "O";
    }
}

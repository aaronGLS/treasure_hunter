package treasure_hunter.view;

import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.util.DiseñoConsola;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase especializada en la visualización del mapa del juego.
 * Se encarga de dibujar el mapa en la consola con espaciado adecuado entre casillas.
 */
public class VisualizadorMapa {

    private static final String ANSI_RESET = DiseñoConsola.ANSI_RESET;
    private static final String COLOR_ESTRUCTURA = DiseñoConsola.ANSI_AZUL_CIELO;   // Color para líneas y bordes
    private static final String COLOR_NUMERACION = DiseñoConsola.ANSI_INDIGO;       // Color para numeración de filas/columnas
    private static final String COLOR_JUGADOR = DiseñoConsola.ANSI_MAGENTA;         // Color vibrante para el jugador 'J'
    private static final String COLOR_TESORO = DiseñoConsola.ANSI_DORADO;           // Color dorado intuitivo para tesoros '$'
    private static final String COLOR_TRAMPA = DiseñoConsola.ANSI_RED;              // Rojo clásico de peligro para trampas 'T'
    private static final String COLOR_PISTA = DiseñoConsola.ANSI_ESMERALDA;         // Verde esmeralda para pistas 'P'
    private static final String COLOR_MURO = DiseñoConsola.ANSI_WHITE;              // Blanco para muros 'M', sólido pero no distrae
    private static final String COLOR_ENERGIA = DiseñoConsola.ANSI_MENTA;           // Verde menta fresco para energía 'E'
    private static final String COLOR_ENEMIGO = DiseñoConsola.ANSI_ROSA;            // Rosa para enemigos 'E*', visible pero distinto del jugador
    private static final String COLOR_TELETRANSPORTE = DiseñoConsola.ANSI_CHARTREUSE; // Verde-amarillo energético para teletransporte 'O'
    private static final String COLOR_VACIO = DiseñoConsola.ANSI_LAVANDA;           // Lavanda suave para casillas vacías 'N'
    private static final String COLOR_TITULO = DiseñoConsola.ANSI_AMBAR;            // Ámbar para títulos, consistente con diseño
    private static final String COLOR_DESCONOCIDO = DiseñoConsola.ANSI_MELON;       // Melón para símbolos no reconocidos

    private static final String DBL_H = "═"; 
    private static final String DBL_V = "║"; 
    private static final String DBL_I = "╬"; 

    private static final int ESPACIADO_ENTRE_CASILLAS = 4;
    private static final int ANCHO_CASILLA = 2;

    /**
     * Muestra una representación visual del mapa actual.
     *
     * @param matriz    La matriz de casillas que representa el mapa.
     * @param filas     El número de filas del mapa.
     * @param columnas  El número de columnas del mapa.
     * @param personaje El personaje que se mostrará en el mapa.
     */
    public void mostrarMapa(Casilla[][] matriz, int filas, int columnas, Personaje personaje) {
        VistaConsola.limpiarPantalla();
        mostrarMapaConEspacio(matriz, filas, columnas, personaje);
        mostrarLeyendaMapa();
        VistaConsola.pausar();
    }

    /**
     * Muestra una representación visual del mapa actual (versión sin personaje).
     * Mantiene compatibilidad con código existente.
     *
     * @param matriz   La matriz de casillas que representa el mapa.
     * @param filas    El número de filas del mapa.
     * @param columnas El número de columnas del mapa.
     */
    public void mostrarMapa(Casilla[][] matriz, int filas, int columnas) {
        mostrarMapa(matriz, filas, columnas, null);
    }

    /**
     * Muestra una representación visual del mapa con un título personalizado.
     *
     * @param matriz    La matriz de casillas que representa el mapa.
     * @param filas     El número de filas del mapa.
     * @param columnas  El número de columnas del mapa.
     * @param titulo    El título a mostrar sobre el mapa.
     * @param personaje El personaje que se mostrará en el mapa.
     */
    public void mostrarMapaConTitulo(Casilla[][] matriz, int filas, int columnas, String titulo, Personaje personaje) {
        VistaConsola.mostrarMensajeLinea(COLOR_TITULO + "\n=== " + titulo + " ===" + ANSI_RESET);
        mostrarMapaConEspacio(matriz, filas, columnas, personaje);
    }

    /**
     * Muestra una representación visual del mapa con un título personalizado (versión sin personaje).
     * Mantiene compatibilidad con código existente.
     *
     * @param matriz   La matriz de casillas que representa el mapa.
     * @param filas    El número de filas del mapa.
     * @param columnas El número de columnas del mapa.
     * @param titulo   El título a mostrar sobre el mapa.
     */
    public void mostrarMapaConTitulo(Casilla[][] matriz, int filas, int columnas, String titulo) {
        mostrarMapaConTitulo(matriz, filas, columnas, titulo, null);
    }

    /**
     * Muestra una representación visual del mapa sin mostrar ningún título.
     *
     * @param matriz    La matriz de casillas que representa el mapa.
     * @param filas     El número de filas del mapa.
     * @param columnas  El número de columnas del mapa.
     * @param personaje El personaje que se mostrará en el mapa.
     */
    public void mostrarMapaSinTitulo(Casilla[][] matriz, int filas, int columnas, Personaje personaje) {
        mostrarMapaConEspacio(matriz, filas, columnas, personaje);
    }

    /**
     * Muestra una representación visual del mapa sin mostrar ningún título (versión sin personaje).
     * Mantiene compatibilidad con código existente.
     *
     * @param matriz   La matriz de casillas que representa el mapa.
     * @param filas    El número de filas del mapa.
     * @param columnas El número de columnas del mapa.
     */
    public void mostrarMapaSinTitulo(Casilla[][] matriz, int filas, int columnas) {
        mostrarMapaSinTitulo(matriz, filas, columnas, null);
    }

    /**
     * Muestra el mapa con espaciado adecuado entre casillas y colores distintivos,
     * usando caracteres de líneas dobles en lugar de ASCII.
     *
     * @param matriz    La matriz de casillas que representa el mapa.
     * @param filas     El número de filas del mapa.
     * @param columnas  El número de columnas del mapa.
     * @param personaje El personaje que se mostrará en el mapa.
     */
    private void mostrarMapaConEspacio(Casilla[][] matriz, int filas, int columnas, Personaje personaje) {
        VistaConsola.mostrarMensaje(COLOR_NUMERACION + String.format("%4s ", "") + ANSI_RESET);

        for (int j = 0; j < columnas; j++) {
            int anchoTotal = ANCHO_CASILLA + ESPACIADO_ENTRE_CASILLAS; 
            String numeroColumna = String.valueOf(j);

            int espaciosIzquierda = (anchoTotal - numeroColumna.length()) / 2;
            int espaciosDerecha = anchoTotal - numeroColumna.length() - espaciosIzquierda;

            VistaConsola.mostrarMensaje(
                " ".repeat(espaciosIzquierda)
                + COLOR_NUMERACION + numeroColumna + ANSI_RESET
                + " ".repeat(espaciosDerecha)
                + " " 
            );
        }
        VistaConsola.mostrarMensajeLinea("");

        VistaConsola.mostrarMensaje(COLOR_ESTRUCTURA + String.format("%4s%s", "", DBL_I) + ANSI_RESET);
        for (int j = 0; j < columnas; j++) {
            VistaConsola.mostrarMensaje(
                COLOR_ESTRUCTURA
                + DBL_H.repeat(ANCHO_CASILLA + ESPACIADO_ENTRE_CASILLAS)
                + DBL_I
                + ANSI_RESET
            );
        }
        VistaConsola.mostrarMensajeLinea("");

        for (int i = 0; i < filas; i++) {
            VistaConsola.mostrarMensaje(
                COLOR_NUMERACION
                + String.format("%3d ", i)
                + COLOR_ESTRUCTURA + DBL_V
                + ANSI_RESET
            );

            for (int j = 0; j < columnas; j++) {
                String simbolo;
                if (personaje != null && personaje.getPosFila() == i && personaje.getPosColumna() == j) {
                    simbolo = "J";
                } else {
                    simbolo = matriz[i][j].mostrar();
                }

                String simboloColoreado = colorearSimbolo(simbolo);

                int anchoTotal = ANCHO_CASILLA + ESPACIADO_ENTRE_CASILLAS;
                int espaciosIzquierda = (anchoTotal - simbolo.length()) / 2;
                int espaciosDerecha = anchoTotal - simbolo.length() - espaciosIzquierda;

                VistaConsola.mostrarMensaje(
                    " ".repeat(espaciosIzquierda)
                    + simboloColoreado
                    + " ".repeat(espaciosDerecha)
                    + COLOR_ESTRUCTURA + DBL_V + ANSI_RESET
                );
            }
            VistaConsola.mostrarMensajeLinea("");

            VistaConsola.mostrarMensaje(COLOR_ESTRUCTURA + String.format("%4s%s", "", DBL_I) + ANSI_RESET);
            for (int j = 0; j < columnas; j++) {
                VistaConsola.mostrarMensaje(
                    COLOR_ESTRUCTURA
                    + DBL_H.repeat(ANCHO_CASILLA + ESPACIADO_ENTRE_CASILLAS)
                    + DBL_I
                    + ANSI_RESET
                );
            }
            VistaConsola.mostrarMensajeLinea("");
        }
    }

    /**
     * Colorea un símbolo según su tipo para mostrar en el mapa.
     *
     * @param simbolo El símbolo a colorear
     * @return El símbolo con el color apropiado
     */
    private String colorearSimbolo(String simbolo) {
        if (simbolo == null || simbolo.isEmpty()) {
            return COLOR_DESCONOCIDO + "?" + ANSI_RESET;
        }

        char c = simbolo.charAt(0);
        switch (c) {
            case 'J':
                return COLOR_JUGADOR + simbolo + ANSI_RESET; 
            case 'X':
                return COLOR_TESORO + simbolo + ANSI_RESET; 
            case 'T':
                return COLOR_TRAMPA + simbolo + ANSI_RESET; 
            case 'P':
                return COLOR_PISTA + simbolo + ANSI_RESET; 
            case 'M':
                return COLOR_MURO + simbolo + ANSI_RESET; 
            case 'E':
                if (simbolo.length() > 1 && (simbolo.charAt(1) == '*' || simbolo.charAt(1) == '!')) {
                    return COLOR_ENEMIGO + simbolo + ANSI_RESET; 
                }
                return COLOR_ENERGIA + simbolo + ANSI_RESET; 
            case 'O':
                return COLOR_TELETRANSPORTE + simbolo + ANSI_RESET; 
            case 'N':
                return COLOR_VACIO + simbolo + ANSI_RESET; 
            case '$':
                return COLOR_TESORO + simbolo + ANSI_RESET; 
            default:
                return COLOR_DESCONOCIDO + simbolo + ANSI_RESET;
        }
    }

    /**
     * Muestra una leyenda con la explicación de los símbolos utilizados en el mapa.
     */
    public void mostrarLeyendaMapa() {
        VistaConsola.mostrarMensajeLinea(COLOR_TITULO + "\n=== LEYENDA DEL MAPA ===" + ANSI_RESET);
        VistaConsola.mostrarMensajeLinea(COLOR_JUGADOR + "J" + ANSI_RESET + " - Jugador");
        VistaConsola.mostrarMensajeLinea(COLOR_TRAMPA + "T?" + ANSI_RESET + " - Trampa no activada");
        VistaConsola.mostrarMensajeLinea(COLOR_TRAMPA + "T!" + ANSI_RESET + " - Trampa activada");
        VistaConsola.mostrarMensajeLinea(COLOR_PISTA + "P?" + ANSI_RESET + " - Pista no leída");
        VistaConsola.mostrarMensajeLinea(COLOR_PISTA + "P!" + ANSI_RESET + " - Pista leída");
        VistaConsola.mostrarMensajeLinea(COLOR_MURO + "M" + ANSI_RESET + " - Muro");
        VistaConsola.mostrarMensajeLinea(COLOR_ENERGIA + "E" + ANSI_RESET + " - Energía");
        VistaConsola.mostrarMensajeLinea(COLOR_ENEMIGO + "E*" + ANSI_RESET + " - Enemigo");
        VistaConsola.mostrarMensajeLinea(COLOR_ENEMIGO + "E!" + ANSI_RESET + " - Enemigo derrotado");
        VistaConsola.mostrarMensajeLinea(COLOR_TELETRANSPORTE + "O" + ANSI_RESET + " - Teletransporte");
        VistaConsola.mostrarMensajeLinea(COLOR_VACIO + "N" + ANSI_RESET + " - Casilla vacía");
        VistaConsola.mostrarMensajeLinea(COLOR_TESORO + "$" + ANSI_RESET + " - Tesoro reclamado");
    }
}

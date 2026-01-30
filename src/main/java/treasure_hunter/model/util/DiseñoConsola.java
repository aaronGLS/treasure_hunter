package treasure_hunter.model.util;

/**
 * Clase de utilidades para imprimir mensajes y menús en la consola.
 * Soporta salida coloreada, distintos estilos de borde (double, single o
 * ascii),
 * encabezados, pie de página, opciones de menú, mensajes de éxito, error,
 * advertencia,
 * etc. Además, incluye métodos para limpiar la pantalla y pausar la ejecución.
 */
public class DiseñoConsola {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[90m";
    public static final String ANSI_RED = "\u001B[91m";
    public static final String ANSI_GREEN = "\u001B[92m";
    public static final String ANSI_YELLOW = "\u001B[93m";
    public static final String ANSI_BLUE = "\u001B[94m";
    public static final String ANSI_PURPLE = "\u001B[95m";
    public static final String ANSI_CYAN = "\u001B[96m";
    public static final String ANSI_WHITE = "\u001B[97m";

    public static final String ANSI_NARANJA = "\u001B[38;5;208m"; // Naranja brillante
    public static final String ANSI_ROSA = "\u001B[38;5;206m"; // Rosa intenso
    public static final String ANSI_MAGENTA = "\u001B[38;5;201m"; // Magenta vibrante
    public static final String ANSI_LIMA = "\u001B[38;5;154m"; // Verde lima brillante
    public static final String ANSI_TURQUESA = "\u001B[38;5;43m"; // Turquesa
    public static final String ANSI_AZUL_CIELO = "\u001B[38;5;39m"; // Azul cielo
    public static final String ANSI_AZUL_VIOLETA = "\u001B[38;5;63m"; // Azul violáceo
    public static final String ANSI_LAVANDA = "\u001B[38;5;183m"; // Lavanda
    public static final String ANSI_CORAL = "\u001B[38;5;203m"; // Coral
    public static final String ANSI_MELON = "\u001B[38;5;209m"; // Melón/Salmón
    public static final String ANSI_DORADO = "\u001B[38;5;220m"; // Dorado
    public static final String ANSI_ESMERALDA = "\u001B[38;5;48m"; // Esmeralda
    public static final String ANSI_VIOLETA = "\u001B[38;5;135m"; // Violeta
    public static final String ANSI_FUCSIA = "\u001B[38;5;197m"; // Fucsia
    public static final String ANSI_CHARTREUSE = "\u001B[38;5;118m"; // Chartreuse (verde amarillento)
    public static final String ANSI_CELESTE = "\u001B[38;5;51m"; // Celeste
    public static final String ANSI_ORQUIDEA = "\u001B[38;5;170m"; // Orquídea
    public static final String ANSI_AMBAR = "\u001B[38;5;214m"; // Ámbar
    public static final String ANSI_MENTA = "\u001B[38;5;84m"; // Menta
    public static final String ANSI_INDIGO = "\u001B[38;5;62m"; // Índigo

    private static final String COLOR_BORDES = "\u001B[38;5;67m"; // Azul acero (más suave que el cyan)
    private static final String COLOR_TITULO = "\u001B[38;5;214m"; // Ámbar/Dorado para títulos principales
    private static final String COLOR_SUBTITULO = "\u001B[38;5;39m"; // Azul cielo para subtítulos
    private static final String COLOR_OPCION = "\u001B[38;5;147m"; // Lavanda claro para opciones normales
    private static final String COLOR_OPCION_DESTACADA = "\u001B[38;5;201m"; // Magenta intenso para opciones destacadas
    private static final String COLOR_MENSAJE = "\u001B[38;5;253m"; // Blanco ligeramente apagado para mensajes normales
    private static final String COLOR_EXITO = "\u001B[38;5;84m"; // Verde menta para mensajes de éxito
    private static final String COLOR_ERROR = "\u001B[38;5;203m"; // Coral para errores (menos agresivo que rojo puro)
    private static final String COLOR_ADVERTENCIA = "\u001B[38;5;220m"; // Dorado para advertencias
    private static final String COLOR_BULLET = "\u001B[38;5;43m"; // Turquesa para viñetas

    /**
     * Enum que representa los estilos de borde disponibles.
     * - DOUBLE: Usa caracteres Unicode de línea doble (╔, ═, ╚, etc.).
     * - SINGLE: Usa caracteres Unicode de línea sencilla (┌, ─, └, etc.).
     * - ASCII: Usa caracteres ASCII (+, -, |).
     */
    public enum BorderStyle {
        DOUBLE(new char[] { '╔', '╗', '╚', '╝', '║', '═', '╠', '╣' }),
        SINGLE(new char[] { '┌', '┐', '└', '┘', '│', '─', '├', '┤' }),
        ASCII(new char[] { '+', '+', '+', '+', '|', '-', '+', '+' });

        private final char[] border;

        BorderStyle(char[] border) {
            this.border = border;
        }

        /**
         * Obtiene el arreglo de caracteres que conforma el borde.
         *
         * @return Arreglo de caracteres.
         */
        public char[] getBorder() {
            return border;
        }
    }

    public enum TextAlign {
        LEFT, CENTER, RIGHT
    }

    private static int defaultWidth = 60;
    private static BorderStyle currentBorderStyle = BorderStyle.DOUBLE;
    private static TextAlign defaultTextAlign = TextAlign.LEFT;

    private static final String SUCCESS_PREFIX = ">> ";
    private static final String ERROR_PREFIX = "!! ";
    private static final String WARNING_PREFIX = "/\\ ";

    private static char getTopLeft() {
        return currentBorderStyle.getBorder()[0];
    }

    private static char getTopRight() {
        return currentBorderStyle.getBorder()[1];
    }

    private static char getBottomLeft() {
        return currentBorderStyle.getBorder()[2];
    }

    private static char getBottomRight() {
        return currentBorderStyle.getBorder()[3];
    }

    private static char getVertical() {
        return currentBorderStyle.getBorder()[4];
    }

    private static char getHorizontal() {
        return currentBorderStyle.getBorder()[5];
    }

    private static char getLeftT() {
        return currentBorderStyle.getBorder()[6];
    }

    private static char getRightT() {
        return currentBorderStyle.getBorder()[7];
    }

    /**
     * Cambia el estilo de borde usado por la clase.
     * 
     * @param style Estilo de borde a usar (BorderStyle o String).
     */
    public static void setBorderStyle(BorderStyle style) {
        if (style != null) {
            currentBorderStyle = style;
        }
    }

    /**
     * Cambia el estilo de borde usado por la clase. Acepta "double", "single" o
     * "ascii".
     *
     * @param style Estilo de borde a usar.
     */
    public static void setBorderStyle(String style) {
        if (style == null)
            return;
        switch (style.toLowerCase()) {
            case "double":
                currentBorderStyle = BorderStyle.DOUBLE;
                break;
            case "single":
                currentBorderStyle = BorderStyle.SINGLE;
                break;
            case "ascii":
                currentBorderStyle = BorderStyle.ASCII;
                break;
            default:
                System.err.println("Estilo de borde no reconocido: " + style + ". Se usará el estilo por defecto.");
                break;
        }
    }

    /**
     * Establece la alineación de texto por defecto para todos los mensajes.
     * 
     * @param align Alineación de texto (LEFT, CENTER, RIGHT)
     */
    public static void setDefaultTextAlign(TextAlign align) {
        if (align != null) {
            defaultTextAlign = align;
        }
    }

    /**
     * Cambia el ancho interno para la impresión de mensajes y menús.
     *
     * @param width Nuevo ancho a usar (debe ser mayor que 0).
     * @return true si el cambio fue exitoso, false en caso contrario.
     */
    public static boolean setWidth(int width) {
        if (width > 0) {
            defaultWidth = width;
            return true;
        } else {
            System.err.println("El ancho debe ser mayor que cero. Se mantiene el ancho actual: " + defaultWidth);
            return false;
        }
    }

    // -------------------------------------------------------------------------
    // Métodos privados de ayuda para formateo
    // -------------------------------------------------------------------------

    /**
     * Alinea el texto según la alineación especificada en el ancho dado.
     * 
     * @param text  Texto a alinear
     * @param width Ancho disponible
     * @param align Alineación deseada
     * @return Texto alineado
     */
    private static String alignText(String text, int width, TextAlign align) {
        if (text == null)
            text = "";

        if (text.length() > width) {
            return text.substring(0, width);
        }

        int padding = width - text.length();

        switch (align) {
            case RIGHT:
                return " ".repeat(padding) + text;
            case CENTER:
                int leftPadding = padding / 2;
                int rightPadding = padding - leftPadding;
                return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
            case LEFT:
            default:
                return text + " ".repeat(padding);
        }
    }

    /**
     * Centra el texto recibido en el ancho especificado. Si el texto excede el
     * ancho, se trunca.
     *
     * @param text  Texto a centrar.
     * @param width Ancho disponible.
     * @return Texto centrado (o truncado).
     */
    private static String centerText(String text, int width) {
        return alignText(text, width, TextAlign.CENTER);
    }

    /**
     * Envuelve el texto para que ninguna línea exceda el ancho dado.
     * Intenta no romper palabras, pero si una palabra es más larga que el ancho,
     * la divide en múltiples líneas.
     *
     * @param text  Texto a envolver.
     * @param width Ancho máximo de cada línea.
     * @return Texto envuelto con saltos de línea.
     */
    public static String wrapText(String text, int width) {
        if (text == null) {
            return "";
        }
        if (width <= 0) {
            return text;
        }

        String[] words = text.split("\\s+");
        StringBuilder sb = new StringBuilder();
        int currentLineLength = 0;

        for (String word : words) {
            if (word.length() > width) {
                if (currentLineLength > 0) {
                    sb.append("\n");
                    currentLineLength = 0;
                }

                for (int i = 0; i < word.length(); i += width) {
                    int endIndex = Math.min(i + width, word.length());
                    sb.append(word.substring(i, endIndex));
                    if (endIndex < word.length()) {
                        sb.append("\n");
                    } else if (i + width < word.length()) {
                        sb.append("-\n");
                    }
                }
                currentLineLength = word.length() % width;
            } else if (currentLineLength + word.length() + (currentLineLength == 0 ? 0 : 1) > width) {
                sb.append("\n");
                sb.append(word);
                currentLineLength = word.length();
            } else {
                if (currentLineLength != 0) {
                    sb.append(" ");
                    currentLineLength++;
                }
                sb.append(word);
                currentLineLength += word.length();
            }
        }
        return sb.toString();
    }

    /**
     * Imprime una o varias líneas de texto entre bordes verticales, ajustando
     * el relleno (padding) y aplicando el color indicado al contenido.
     *
     * @param content      Contenido a imprimir.
     * @param width        Ancho interno disponible (total, sin contar los bordes).
     * @param contentColor Color ANSI para el contenido.
     * @param align        Alineación del texto (LEFT, CENTER, RIGHT)
     */
    private static void printBorderedText(String content, int width, String contentColor, TextAlign align) {
        if (content == null)
            content = "";

        int wrapWidth = (width <= 2) ? 1 : width - 2;

        String wrapped = wrapText(content, wrapWidth);
        String[] lines = wrapped.split("\n");

        for (String line : lines) {
            if (line.length() > wrapWidth) {
                line = line.substring(0, wrapWidth);
            }

            String alignedText = alignText(line, wrapWidth, align);

            System.out.println(
                    COLOR_BORDES + getVertical() + ANSI_RESET + " " +
                            contentColor + alignedText + ANSI_RESET + " " +
                            COLOR_BORDES + getVertical() + ANSI_RESET);
        }
    }

    /**
     * Sobrecarga que usa la alineación por defecto.
     */
    private static void printBorderedText(String content, int width, String contentColor) {
        printBorderedText(content, width, contentColor, defaultTextAlign);
    }

    /**
     * Genera una línea horizontal (por ejemplo para top/bottom) con un ancho dado,
     * usando los caracteres de esquina y de relleno apropiados.
     *
     * @param leftChar  Carácter de la esquina izquierda.
     * @param fillChar  Carácter a repetir en el medio.
     * @param rightChar Carácter de la esquina derecha.
     * @param width     Ancho interno (total).
     * @return Cadena formateada con los bordes.
     */
    private static String getBorderLine(char leftChar, char fillChar, char rightChar, int width) {
        return COLOR_BORDES
                + leftChar
                + String.valueOf(fillChar).repeat(width)
                + rightChar
                + ANSI_RESET;
    }

    // -------------------------------------------------------------------------
    // Métodos de encabezado y pie de página
    // -------------------------------------------------------------------------
    /**
     * Imprime un encabezado principal con un título centrado usando el ancho por
     * defecto.
     *
     * @param title Texto del encabezado.
     */
    public static void printHeader(String title) {
        printHeader(title, defaultWidth);
    }

    /**
     * Imprime un encabezado principal con un título centrado, usando un ancho
     * personalizado.
     * Muestra:
     * - Una línea superior con las esquinas top-left y top-right
     * - Una línea con el título centrado
     * - Una línea separadora (leftT y rightT)
     *
     * @param title Texto del encabezado.
     * @param width Ancho interno del recuadro.
     */
    public static void printHeader(String title, int width) {
        System.out.println(getBorderLine(getTopLeft(), getHorizontal(), getTopRight(), width));
        System.out.println(
                COLOR_BORDES + getVertical() +
                        COLOR_TITULO + centerText(title, width) +
                        COLOR_BORDES + getVertical() + ANSI_RESET);
        System.out.println(getBorderLine(getLeftT(), getHorizontal(), getRightT(), width));
    }

    /**
     * Imprime un subencabezado (subtítulo) con un estilo decorativo,
     * quedando debajo del header principal.
     *
     * @param subtitle Texto del subencabezado.
     */
    public static void printSubHeader(String subtitle) {
        String decoratedText = "-- " + subtitle + " --";
        printBorderedText(decoratedText, defaultWidth, COLOR_SUBTITULO);
        System.out.println(getBorderLine(getLeftT(), getHorizontal(), getRightT(), defaultWidth));
    }

    /**
     * Imprime el pie de página usando el ancho por defecto.
     */
    public static void printFooter() {
        printFooter(defaultWidth);
    }

    /**
     * Imprime el pie de página con un borde inferior usando un ancho personalizado.
     * Muestra la esquina bottom-left, la línea horizontal y la esquina
     * bottom-right.
     *
     * @param width Ancho interno del recuadro.
     */
    public static void printFooter(int width) {
        System.out.println(getBorderLine(getBottomLeft(), getHorizontal(), getBottomRight(), width));
    }

    /**
     * Imprime un divisor o separador de líneas, usando el ancho por defecto.
     */
    public static void printDivider() {
        printDivider(defaultWidth);
    }

    /**
     * Imprime un divisor o separador de líneas, usando un ancho personalizado.
     * Muestra la esquina leftT, la línea horizontal y la esquina rightT.
     *
     * @param width Ancho interno del recuadro.
     */
    public static void printDivider(int width) {
        System.out.println(getBorderLine(getLeftT(), getHorizontal(), getRightT(), width));
    }

    // -------------------------------------------------------------------------
    // Métodos para opciones de menú y mensajes
    // -------------------------------------------------------------------------

    /**
     * Imprime una opción de menú con el número y el texto, usando el ancho por
     * defecto.
     *
     * @param number      Número de la opción.
     * @param text        Texto de la opción.
     * @param highlighted Si es true, la opción aparecerá destacada.
     */
    public static void printOption(int number, String text, boolean highlighted) {
        String content = number + ". " + text;
        String color = highlighted ? COLOR_OPCION_DESTACADA : COLOR_OPCION;
        String prefix = highlighted ? "-> " : "  ";
        printBorderedText(prefix + content, defaultWidth, color);
    }

    /**
     * Sobrecarga que mantiene compatibilidad con la versión anterior.
     */
    public static void printOption(int number, String text) {
        printOption(number, text, false);
    }

    /**
     * Sobrecarga que mantiene compatibilidad con la versión anterior.
     */
    public static void printOption(int number, String text, int width) {
        String content = number + ". " + text;
        printBorderedText(content, width, COLOR_OPCION);
    }

    /**
     * Imprime un mensaje genérico usando el ancho por defecto.
     *
     * @param message Texto del mensaje.
     * @param align   Alineación del texto.
     */
    public static void printMessage(String message, TextAlign align) {
        printBorderedText(message, defaultWidth, COLOR_MENSAJE, align);
    }

    /**
     * Sobrecarga que mantiene compatibilidad con la versión anterior.
     */
    public static void printMessage(String message) {
        printMessage(message, defaultTextAlign);
    }

    /**
     * Imprime un mensaje genérico usando un ancho personalizado.
     *
     * @param message Texto del mensaje.
     * @param width   Ancho interno del recuadro.
     */
    public static void printMessage(String message, int width) {
        printBorderedText(message, width, COLOR_MENSAJE);
    }

    public static void printMessage(String message, int width, String color) {
        printBorderedText(message, width, color);
    }

    public static void printMessage(String message, String color) {
        printBorderedText(message, defaultWidth, color);
    }

    /**
     * Imprime una viñeta (bullet) con el texto indicado, usando el ancho por
     * defecto.
     *
     * @param text Contenido de la viñeta.
     */
    public static void printBullet(String text) {
        String content = "-> " + text;
        printBorderedText(content, defaultWidth, COLOR_BULLET);
    }

    /**
     * Imprime un mensaje de éxito con un prefijo visual.
     *
     * @param message Mensaje de éxito.
     */
    public static void printSuccess(String message) {
        printBorderedText(SUCCESS_PREFIX + message, defaultWidth, COLOR_EXITO);
    }

    /**
     * Imprime un mensaje de error con un prefijo visual.
     *
     * @param message Mensaje de error.
     */
    public static void printError(String message) {
        printBorderedText(ERROR_PREFIX + message, defaultWidth, COLOR_ERROR);
    }

    /**
     * Imprime un mensaje de advertencia con un prefijo visual.
     *
     * @param message Mensaje de advertencia.
     */
    public static void printWarning(String message) {
        printBorderedText(WARNING_PREFIX + message, defaultWidth, COLOR_ADVERTENCIA);
    }

    // -------------------------------------------------------------------------
    // Métodos para control de pantalla
    // -------------------------------------------------------------------------

    /**
     * Limpia la pantalla de la consola utilizando secuencias ANSI para sistemas
     * Unix-like o el comando "cls" para Windows. Si ocurre algún error, imprime 50
     * líneas en
     * blanco.
     * 
     * @return true si la operación fue exitosa, false si hubo un error.
     */
    public static boolean clearScreen() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
            return true;
        } catch (Exception e) {
            System.err.println("Error al limpiar la pantalla: " + e.getMessage());
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
            return false;
        }
    }

    /**
     * Detiene la ejecución hasta que el usuario presione ENTER, limpiando el buffer
     * de entrada.
     * 
     * @return true si la operación fue exitosa, false si hubo un error.
     */
    public static boolean pause() {
        printMessage("Presione ENTER para continuar...", defaultWidth);
        try {
            while (System.in.read() != '\n') {
            }
            if (System.in.available() > 0) {
                System.in.skip(System.in.available());
            }
            return true;
        } catch (Exception e) {
            System.err.println("Error en la pausa: " + e.getMessage());
            return false;
        }
    }

    /**
     * Imprime en una sola línea dos textos separados por " | ".
     * El contenido final se centrará en el recuadro gracias a printBorderedText.
     *
     * @param left  Texto de la columna izquierda.
     * @param right Texto de la columna derecha.
     */
    public static void printTwoColumnLine(String left, String right) {
        printColumns(new String[] { left, right }, null);
    }

    /**
     * Imprime una línea con dos columnas (left y right) dentro de los bordes,
     * permitiendo especificar ancho y colores.
     *
     * @param left       Texto de la columna izquierda.
     * @param right      Texto de la columna derecha.
     * @param width      Ancho interno disponible.
     * @param leftColor  Color ANSI para la columna izquierda.
     * @param rightColor Color ANSI para la columna derecha.
     */
    public static void printTwoColumnLine(String left, String right, int width,
            String leftColor, String rightColor) {
        printBorderedText(
                leftColor + left + ANSI_RESET + " | " + rightColor + right + ANSI_RESET,
                width,
                ANSI_WHITE);
    }

    /**
     * Imprime una tabla con múltiples columnas, distribuyendo el ancho disponible
     * equitativamente.
     *
     * @param columns Arreglo con los textos para cada columna
     * @param colors  Arreglo de colores ANSI para cada columna (opcional, puede ser
     *                null)
     */
    public static void printColumns(String[] columns, String[] colors) {
        if (columns == null || columns.length == 0) {
            return;
        }

        int numCols = columns.length;
        int separator = 3;
        int totalSepSpace = separator * (numCols - 1);
        int colWidth = (defaultWidth - totalSepSpace) / numCols;

        if (colWidth < 1)
            colWidth = 1;

        StringBuilder content = new StringBuilder();

        for (int i = 0; i < numCols; i++) {
            String col = (columns[i] != null) ? columns[i] : "";
            String truncCol = (col.length() > colWidth) ? col.substring(0, colWidth) : col;

            if (colors != null && i < colors.length && colors[i] != null) {
                content.append(colors[i]);
            }

            content.append(alignText(truncCol, colWidth, TextAlign.LEFT));

            if (colors != null && i < colors.length && colors[i] != null) {
                content.append(ANSI_RESET);
            }

            if (i < numCols - 1) {
                content.append(" | ");
            }
        }

        printBorderedText(content.toString(), defaultWidth, ANSI_WHITE);
    }
}

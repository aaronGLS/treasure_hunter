package treasure_hunter.model.util;

import java.util.Random;

public class Utilidades {

    public static final Random random = new Random();

    /**
     * Método que genera un número aleatorio entre dos valores (inclusivo) usando la
     * clase random de Java.
     * 
     * @param min Valor mínimo (inclusivo)
     * @param max Valor máximo (inclusivo)
     * @return Un número aleatorio entre min y max (inclusivos)
     */
    public static int generarNumeroAleatorio(int min, int max) {
        return random.nextInt(min, max + 1);
    }

}

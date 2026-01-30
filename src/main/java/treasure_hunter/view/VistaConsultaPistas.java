package treasure_hunter.view;

import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase para mostrar las pistas y consejos al usuario.
 */
public class VistaConsultaPistas {

    /**
     * Muestra el título para la última pista.
     */
    public void mostrarTituloUltimaPista() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("ULTIMA PISTA");
    }

    /**
     * Muestra el título para el historial de pistas.
     */
    public void mostrarTituloHistorialPistas() {
        DiseñoConsola.clearScreen();
        DiseñoConsola.printHeader("HISTORIAL DE PISTAS");
    }

    /**
     * Muestra la última pista encontrada por el jugador.
     * 
     * @param ultimaPista La última pista encontrada
     */
    public void mostrarUltimaPista(String ultimaPista) {
        DiseñoConsola.printSubHeader("ULTIMA PISTA ENCONTRADA");

        if (ultimaPista != null && !ultimaPista.isEmpty()) {
            DiseñoConsola.printMessage("-> " + ultimaPista);
            DiseñoConsola.printFooter();
        } else {
            DiseñoConsola.printWarning("No has encontrado ninguna pista todavia.");
            DiseñoConsola.printMessage("Consejo: Explora el mapa para encontrar casillas con pistas.");
            DiseñoConsola.printFooter();
        }
    }

    /**
     * Muestra todas las pistas encontradas por el jugador.
     * 
     * @param pistas Arreglo con todas las pistas encontradas
     */
    public void mostrarHistorialPistas(String[] pistas) {
        DiseñoConsola.printSubHeader("HISTORIAL COMPLETO");

        boolean hayPistas = false;
        for (int i = 0; i < pistas.length; i++) {
            if (pistas[i] != null && !pistas[i].isEmpty()) {
                DiseñoConsola.printBullet(pistas[i]);
                hayPistas = true;
            }
        }
        DiseñoConsola.printFooter();

        if (!hayPistas) {
            DiseñoConsola.printWarning("No hay pistas en el historial.");
        }
    }

    /**
     * Muestra un mensaje de error.
     * 
     * @param mensaje El mensaje de error a mostrar
     */
    public void mostrarError(String mensaje) {
        DiseñoConsola.printError(mensaje);
        DiseñoConsola.pause();
    }
}

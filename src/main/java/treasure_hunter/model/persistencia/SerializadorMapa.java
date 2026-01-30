package treasure_hunter.model.persistencia;

import java.io.BufferedReader;
import java.io.PrintWriter;
import treasure_hunter.model.entidades.Mapa;

/**
 * Clase encargada de la serialización y deserialización de la estructura básica
 * del Mapa.
 */
public class SerializadorMapa {

    /**
     * Serializa la estructura básica de un mapa.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param mapa     Mapa a serializar
     */
    public void serializar(PrintWriter escritor, Mapa mapa) {
        escritor.println(mapa.getFilas());
        escritor.println(mapa.getColumnas());
        escritor.println(mapa.getPosInicialFila());
        escritor.println(mapa.getPosInicialColumna());
        escritor.println(mapa.getTesoroFila());
        escritor.println(mapa.getTesoroColumna());
    }

    /**
     * Deserializa la estructura básica de un mapa.
     * 
     * @param lector Lector de donde se cargarán los datos
     * @return Mapa reconstruido (sin casillas configuradas aún)
     * @throws Exception Si hay problemas en la deserialización
     */
    public Mapa deserializar(BufferedReader lector) throws Exception {
        int filas = Integer.parseInt(lector.readLine());
        int columnas = Integer.parseInt(lector.readLine());
        int posInicialFila = Integer.parseInt(lector.readLine());
        int posInicialColumna = Integer.parseInt(lector.readLine());
        int tesoroFila = Integer.parseInt(lector.readLine());
        int tesoroColumna = Integer.parseInt(lector.readLine());

        return new Mapa(filas, columnas, posInicialFila, posInicialColumna, tesoroFila, tesoroColumna);
    }
}

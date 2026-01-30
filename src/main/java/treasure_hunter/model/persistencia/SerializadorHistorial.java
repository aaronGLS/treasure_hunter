package treasure_hunter.model.persistencia;

import java.io.*;
import treasure_hunter.model.entidades.Personaje;

/**
 * Clase que maneja la serialización y deserialización del historial de personajes.
 */
public class SerializadorHistorial {
    private SerializadorPersonaje serializadorPersonaje;
    
    /**
     * Constructor que inicializa con una instancia de SerializadorPersonaje.
     */
    public SerializadorHistorial() {
        this.serializadorPersonaje = new SerializadorPersonaje();
    }

    /**
     * Serializa el historial de personajes en un archivo.
     * 
     * @param escritor  PrintWriter para escribir los datos
     * @param historial HistorialPersonajes a serializar
     * @throws IOException Si hay un error al escribir
     */
    public void serializar(PrintWriter escritor, HistorialPersonajes historial) throws IOException {
        if (escritor == null || historial == null) {
            return;
        }

        Personaje[] personajes = historial.getPersonajes();
        escritor.println("---HISTORIAL-PERSONAJES---");
        escritor.println(personajes.length);

        for (Personaje p : personajes) {
            serializadorPersonaje.serializarAtributosBasicos(escritor, p);
        }
    }

    /**
     * Deserializa el historial de personajes desde un archivo.
     * 
     * @param lector BufferedReader para leer los datos
     * @return HistorialPersonajes cargado desde archivo
     * @throws IOException Si hay un error al leer
     */
    public HistorialPersonajes deserializar(BufferedReader lector) throws IOException {
        if (lector == null) {
            return new HistorialPersonajes();
        }

        String marca = lector.readLine();
        if (!"---HISTORIAL-PERSONAJES---".equals(marca)) {
            return new HistorialPersonajes();
        }

        int cantidadPersonajes = Integer.parseInt(lector.readLine());
        HistorialPersonajes historial = new HistorialPersonajes();

        for (int i = 0; i < cantidadPersonajes; i++) {
            try {
                Personaje personaje = serializadorPersonaje.deserializarAtributosBasicos(lector);
                historial.agregarPersonaje(personaje);
            } catch (Exception e) {
                System.err.println("Error al deserializar personaje: " + e.getMessage());
            }
        }

        return historial;
    }
}

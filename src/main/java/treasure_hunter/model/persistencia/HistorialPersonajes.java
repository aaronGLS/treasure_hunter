package treasure_hunter.model.persistencia;

import treasure_hunter.model.entidades.Personaje;

/**
 * Clase que gestiona el historial de personajes que han terminado una partida.
 * Mantiene un registro de personajes históricos para generar reportes.
 */
public class HistorialPersonajes {
    private Personaje[] personajes;
    private int cantidad;
    private final int CAPACIDAD_INICIAL = 10;
    private final int FACTOR_CRECIMIENTO = 2;

    /**
     * Constructor que inicializa el historial vacío.
     */
    public HistorialPersonajes() {
        this.personajes = new Personaje[CAPACIDAD_INICIAL];
        this.cantidad = 0;
    }

    /**
     * Agrega un personaje al historial.
     * 
     * @param personaje Personaje a agregar
     * @return true si se agregó correctamente
     */
    public boolean agregarPersonaje(Personaje personaje) {
        if (personaje == null) {
            return false;
        }

        if (cantidad >= personajes.length) {
            ampliarCapacidad();
        }

        Personaje copia = personaje.crearCopiaEstadistica();

        personajes[cantidad++] = copia;
        return true;
    }

    /**
     * Amplía la capacidad del arreglo de personajes.
     */
    private void ampliarCapacidad() {
        Personaje[] nuevoArreglo = new Personaje[personajes.length * FACTOR_CRECIMIENTO];
        for (int i = 0; i < cantidad; i++) {
            nuevoArreglo[i] = personajes[i];
        }
        personajes = nuevoArreglo;
    }

    /**
     * Obtiene todos los personajes en el historial.
     * 
     * @return Arreglo de personajes históricos
     */
    public Personaje[] getPersonajes() {
        Personaje[] resultado = new Personaje[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = personajes[i];
        }
        return resultado;
    }

    /**
     * Establece el historial de personajes desde un arreglo.
     * Usado principalmente para cargar desde archivo.
     * 
     * @param personajes Arreglo de personajes para establecer el historial
     */
    public void setPersonajes(Personaje[] personajes) {
        if (personajes == null) {
            this.personajes = new Personaje[CAPACIDAD_INICIAL];
            this.cantidad = 0;
            return;
        }

        this.personajes = new Personaje[Math.max(personajes.length, CAPACIDAD_INICIAL)];
        this.cantidad = personajes.length;

        for (int i = 0; i < personajes.length; i++) {
            this.personajes[i] = personajes[i];
        }
    }

    /**
     * Obtiene la cantidad de personajes en el historial.
     * 
     * @return Número de personajes registrados
     */
    public int getCantidad() {
        return cantidad;
    }
}

package treasure_hunter.model.persistencia;

import java.io.File;

/**
 * Clase que gestiona las operaciones básicas con archivos de guardado.
 */
public class GestorArchivos {
    private final String DIRECTORIO_PARTIDAS = "partidasGuardadas/";
    private final String ARCHIVO_HISTORIAL = "historial_personajes";
    private final String DIRECTORIO_MAPAS = "mapasGuardados/";
    private final String DIRECTORIO_HISTORIAL = "historialPersonajes/";

    /**
     * Crea un directorio si no existe.
     * 
     * @param rutaDirectorio Ruta del directorio a crear
     */
    public void crearDirectorioSiNoExiste(String rutaDirectorio) {
        File directorio = new File(rutaDirectorio);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
    }

    /**
     * Crea el directorio para guardar las partidas si no existe.
     */
    public void crearDirectorioSiNoExiste() {
        crearDirectorioSiNoExiste(DIRECTORIO_PARTIDAS);
    }

    /**
     * Crea el directorio para guardar los mapas si no existe.
     */
    public void crearDirectorioMapasSiNoExiste() {
        crearDirectorioSiNoExiste(DIRECTORIO_MAPAS);
    }

    /**
     * Crea el directorio para guardar el historial de personajes si no existe.
     */
    public void crearDirectorioHistorialSiNoExiste() {
        crearDirectorioSiNoExiste(DIRECTORIO_HISTORIAL);
    }

    /**
     * Genera la ruta completa para un archivo en el directorio especificado.
     * 
     * @param nombre     Nombre del archivo
     * @param directorio Directorio donde se almacenará
     * @return Ruta completa del archivo
     */
    public String generarRutaArchivo(String nombre, String directorio) {
        if (nombre == null || nombre.isEmpty()) {
            return null;
        }

        return directorio + nombre;
    }

    /**
     * Genera la ruta completa para un archivo de guardado.
     * 
     * @param nombrePartida Nombre de la partida
     * @return Ruta completa del archivo
     */
    public String generarRutaArchivo(String nombrePartida) {
        return generarRutaArchivo(nombrePartida, DIRECTORIO_PARTIDAS);
    }

    /**
     * Genera la ruta completa para un archivo de mapa.
     * 
     * @param nombreMapa Nombre del mapa
     * @return Ruta completa del archivo
     */
    public String generarRutaArchivoMapa(String nombreMapa) {
        return generarRutaArchivo(nombreMapa, DIRECTORIO_MAPAS);
    }

    /**
     * Genera la ruta completa para el archivo de historial de personajes.
     * 
     * @return Ruta completa del archivo de historial
     */
    public String generarRutaArchivoHistorial() {
        return generarRutaArchivo(ARCHIVO_HISTORIAL, DIRECTORIO_HISTORIAL);
    }

    /**
     * Verifica si existe un archivo con la ruta especificada.
     * 
     * @param rutaArchivo Ruta del archivo a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existeArchivoRuta(String rutaArchivo) {
        if (rutaArchivo == null || rutaArchivo.isEmpty()) {
            return false;
        }

        File archivo = new File(rutaArchivo);
        return archivo.exists() && archivo.isFile();
    }

    /**
     * Verifica si existe un archivo con el nombre y directorio especificados.
     * 
     * @param nombre     Nombre del archivo
     * @param directorio Directorio donde se busca
     * @return true si existe, false en caso contrario
     */
    public boolean existeArchivo(String nombre, String directorio) {
        if (nombre == null || nombre.isEmpty()) {
            return false;
        }

        String rutaArchivo = generarRutaArchivo(nombre, directorio);
        return existeArchivoRuta(rutaArchivo);
    }

    /**
     * Verifica si existe un archivo de guardado con el nombre especificado.
     * 
     * @param nombrePartida Nombre de la partida
     * @return true si existe, false en caso contrario
     */
    public boolean existeArchivo(String nombrePartida) {
        return existeArchivo(nombrePartida, DIRECTORIO_PARTIDAS);
    }

    /**
     * Verifica si existe un archivo de mapa con el nombre especificado.
     * 
     * @param nombreMapa Nombre del mapa
     * @return true si existe, false en caso contrario
     */
    public boolean existeArchivoMapa(String nombreMapa) {
        return existeArchivo(nombreMapa, DIRECTORIO_MAPAS);
    }

    /**
     * Verifica si existe el archivo de historial de personajes.
     * 
     * @return true si existe, false en caso contrario
     */
    public boolean existeArchivoHistorial() {
        return existeArchivo(ARCHIVO_HISTORIAL, DIRECTORIO_HISTORIAL);
    }

    /**
     * Extrae el nombre de un archivo de una ruta completa.
     * 
     * @param rutaArchivo Ruta completa del archivo
     * @return Nombre del archivo
     */
    public String extraerNombreArchivo(String rutaArchivo) {
        if (rutaArchivo == null) {
            return null;
        }

        return new File(rutaArchivo).getName();
    }

    /**
     * Lista los archivos en un directorio.
     * 
     * @param directorio Directorio a listar
     * @return Array con los nombres de los archivos
     */
    public String[] listarArchivos(String directorio) {
        File dir = new File(directorio);

        if (!dir.exists() || !dir.isDirectory()) {
            return new String[0];
        }

        File[] archivos = dir.listFiles();

        if (archivos == null || archivos.length == 0) {
            return new String[0];
        }

        String[] nombres = new String[archivos.length];
        for (int i = 0; i < archivos.length; i++) {
            nombres[i] = extraerNombreArchivo(archivos[i].getPath());
        }

        return nombres;
    }

    /**
     * Lista los archivos de guardado disponibles.
     * 
     * @return Array con los nombres de las partidas sin extensión
     */
    public String[] listarArchivos() {
        return listarArchivos(DIRECTORIO_PARTIDAS);
    }

    /**
     * Lista los archivos de mapas disponibles.
     * 
     * @return Array con los nombres de los mapas sin extensión
     */
    public String[] listarArchivosMapa() {
        return listarArchivos(DIRECTORIO_MAPAS);
    }
}
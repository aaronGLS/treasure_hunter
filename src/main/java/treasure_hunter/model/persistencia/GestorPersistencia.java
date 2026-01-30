package treasure_hunter.model.persistencia;

import java.io.*;
import treasure_hunter.model.entidades.*;

/**
 * Clase principal que coordina las operaciones de persistencia del juego.
 * Implementa el patrón Singleton.
 */
public class GestorPersistencia {
    private static GestorPersistencia instancia;
    private String archivoPartidaActual = null;
    private String archivoMapaActual = null;

    private GestorArchivos gestorArchivos;
    private SerializadorPersonaje serializadorPersonaje;
    private SerializadorMapa serializadorMapa;
    private SerializadorCasillas serializadorCasillas;
    private SerializadorHistorial serializadorHistorial;
    private HistorialPersonajes historialPersonajes;

    /**
     * Constructor privado para el patrón Singleton.
     */
    private GestorPersistencia() {
        this.gestorArchivos = new GestorArchivos();
        this.serializadorPersonaje = new SerializadorPersonaje();
        this.serializadorMapa = new SerializadorMapa();
        this.serializadorCasillas = new SerializadorCasillas();
        this.serializadorHistorial = new SerializadorHistorial();
        this.historialPersonajes = new HistorialPersonajes();

        gestorArchivos.crearDirectorioSiNoExiste();
        gestorArchivos.crearDirectorioMapasSiNoExiste();
        cargarHistorialPersonajes();
    }

    /**
     * Obtiene la instancia única del gestor de persistencia.
     * 
     * @return Instancia única de GestorPersistencia.
     */
    public static GestorPersistencia getInstancia() {
        if (instancia == null) {
            instancia = new GestorPersistencia();
        }
        return instancia;
    }

    /**
     * Establece el archivo actual de partida.
     * 
     * @param nombrePartida Nombre de la partida sin extensión.
     */
    public void setArchivoPartidaActual(String nombrePartida) {
        this.archivoPartidaActual = gestorArchivos.generarRutaArchivo(nombrePartida);
    }

    /**
     * Obtiene el nombre de la partida actual.
     * 
     * @return Nombre de la partida sin extensión ni ruta.
     */
    public String getArchivoPartidaActual() {
        if (archivoPartidaActual == null) {
            return null;
        }
        return gestorArchivos.extraerNombreArchivo(archivoPartidaActual);
    }

    /**
     * Verifica si existe una partida guardada con el nombre especificado.
     * 
     * @param nombrePartida Nombre de la partida
     * @return true si existe, false en caso contrario
     */
    public boolean existePartidaGuardada(String nombrePartida) {
        return gestorArchivos.existeArchivo(nombrePartida);
    }

    /**
     * Guarda el estado del juego en el archivo actual.
     * 
     * @param memento Memento con el estado del juego
     * @return true si se guardó correctamente
     */
    public boolean guardarPartida(MementoJuego memento) {
        if (archivoPartidaActual == null) {
            System.out.println("Error: No se ha especificado un nombre para la partida.");
            return false;
        }

        try (PrintWriter escritor = new PrintWriter(new FileWriter(archivoPartidaActual))) {
            serializadorPersonaje.serializar(escritor, memento.getPersonaje());
            serializadorMapa.serializar(escritor, memento.getMapa());
            serializadorCasillas.serializar(escritor, memento.getMapa());
            escritor.flush();
            System.out.println("Partida guardada exitosamente en " + archivoPartidaActual);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar la partida: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carga una partida desde el archivo especificado.
     * 
     * @param nombrePartida Nombre de la partida a cargar
     * @return MementoJuego con el estado del juego o null si hubo un error
     */
    public MementoJuego cargarPartida(String nombrePartida) {
        if (nombrePartida == null || nombrePartida.isEmpty()) {
            System.out.println("Error: Nombre de partida no especificado.");
            return null;
        }

        setArchivoPartidaActual(nombrePartida);

        if (!existePartidaGuardada(nombrePartida)) {
            System.out.println("Error: La partida '" + nombrePartida + "' no existe.");
            return null;
        }

        try (BufferedReader lector = new BufferedReader(new FileReader(archivoPartidaActual))) {
            Personaje personaje = serializadorPersonaje.deserializar(lector);
            Mapa mapa = serializadorMapa.deserializar(lector);
            serializadorCasillas.deserializarYConfigurar(lector, mapa);

            System.out.println("Partida '" + nombrePartida + "' cargada exitosamente.");
            return new MementoJuego(personaje, mapa);
        } catch (Exception e) {
            System.out.println("Error al cargar la partida: " + e.getMessage());
            return null;
        }
    }

    /**
     * Obtiene la lista de nombres de partidas guardadas.
     * 
     * @return Array con los nombres de las partidas
     */
    public String[] listarPartidasGuardadas() {
        return gestorArchivos.listarArchivos();
    }

    /**
     * Registra un personaje en el historial y guarda el historial en archivo.
     * 
     * @param personaje Personaje a registrar en el historial
     * @return true si se guardó correctamente
     */
    public boolean registrarPersonajeEnHistorial(Personaje personaje) {
        if (personaje == null) {
            return false;
        }

        boolean agregado = historialPersonajes.agregarPersonaje(personaje);
        if (agregado) {
            return guardarHistorialPersonajes();
        }
        return false;
    }

    /**
     * Guarda el historial de personajes en un archivo.
     * 
     * @return true si se guardó correctamente
     */
    public boolean guardarHistorialPersonajes() {
        String rutaArchivo = gestorArchivos.generarRutaArchivoHistorial();
        try (PrintWriter escritor = new PrintWriter(new FileWriter(rutaArchivo))) {
            serializadorHistorial.serializar(escritor, historialPersonajes);
            escritor.flush();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar el historial: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carga el historial de personajes desde un archivo.
     * 
     * @return true si se cargó correctamente
     */
    public boolean cargarHistorialPersonajes() {
        if (!gestorArchivos.existeArchivoHistorial()) {
            historialPersonajes = new HistorialPersonajes();
            return true;
        }

        String rutaArchivo = gestorArchivos.generarRutaArchivoHistorial();
        
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {
            HistorialPersonajes historial = serializadorHistorial.deserializar(lector);
            if (historial != null) {
                this.historialPersonajes = historial;
                return true;
            }
        } catch (IOException e) {
            System.out.println("Error al cargar el historial: " + e.getMessage());
        }
        return false;
    }

    /**
     * Obtiene el historial de personajes.
     * 
     * @return Objeto HistorialPersonajes con todos los personajes registrados
     */
    public HistorialPersonajes getHistorialPersonajes() {
        return historialPersonajes;
    }

    /**
     * Obtiene todos los personajes del historial.
     * 
     * @return Arreglo de personajes históricos
     */
    public Personaje[] obtenerPersonajesHistorial() {
        return historialPersonajes.getPersonajes();
    }

    /**
     * Establece el archivo actual de mapa.
     * 
     * @param nombreMapa Nombre del mapa sin extensión.
     */
    public void setArchivoMapaActual(String nombreMapa) {
        this.archivoMapaActual = gestorArchivos.generarRutaArchivoMapa(nombreMapa);
    }

    /**
     * Obtiene el nombre del mapa actual.
     * 
     * @return Nombre del mapa sin extensión ni ruta.
     */
    public String getArchivoMapaActual() {
        if (archivoMapaActual == null) {
            return null;
        }
        return gestorArchivos.extraerNombreArchivo(archivoMapaActual);
    }

    /**
     * Verifica si existe un mapa guardado con el nombre especificado.
     * 
     * @param nombreMapa Nombre del mapa
     * @return true si existe, false en caso contrario
     */
    public boolean existeMapaGuardado(String nombreMapa) {
        return gestorArchivos.existeArchivoMapa(nombreMapa);
    }

    /**
     * Guarda un mapa con el nombre especificado.
     * 
     * @param nombreMapa Nombre del mapa
     * @param mapa       Mapa a guardar
     * @return true si se guardó correctamente
     */
    public boolean guardarMapa(String nombreMapa, Mapa mapa) {
        if (nombreMapa == null || nombreMapa.isEmpty() || mapa == null) {
            System.out.println("Error: No se ha especificado un nombre para el mapa o el mapa es inválido.");
            return false;
        }

        setArchivoMapaActual(nombreMapa);
        return guardarMapaActual(mapa);
    }

    /**
     * Guarda el mapa en el archivo actual.
     * 
     * @param mapa Mapa a guardar
     * @return true si se guardó correctamente
     */
    public boolean guardarMapaActual(Mapa mapa) {
        if (archivoMapaActual == null) {
            System.out.println("Error: No se ha especificado un nombre para el mapa.");
            return false;
        }

        try (PrintWriter escritor = new PrintWriter(new FileWriter(archivoMapaActual))) {
            serializadorMapa.serializar(escritor, mapa);
            serializadorCasillas.serializar(escritor, mapa);
            escritor.flush();
            System.out.println("Mapa guardado exitosamente en " + archivoMapaActual);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar el mapa: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carga un mapa desde el archivo especificado.
     * - Se encarga de cargar el mapa y las casillas.
     * 
     * @param nombreMapa Nombre del mapa a cargar
     * @return Mapa cargado o null si hubo un error
     */
    public Mapa cargarMapa(String nombreMapa) {
        if (nombreMapa == null || nombreMapa.isEmpty()) {
            System.out.println("Error: Nombre de mapa no especificado.");
            return null;
        }

        setArchivoMapaActual(nombreMapa);

        if (!existeMapaGuardado(nombreMapa)) {
            System.out.println("Error: El mapa '" + nombreMapa + "' no existe.");
            return null;
        }

        try (BufferedReader lector = new BufferedReader(new FileReader(archivoMapaActual))) {
            Mapa mapa = serializadorMapa.deserializar(lector);
            serializadorCasillas.deserializarYConfigurar(lector, mapa);

            System.out.println("Mapa '" + nombreMapa + "' cargado exitosamente.");
            return mapa;
        } catch (Exception e) {
            System.out.println("Error al cargar el mapa: " + e.getMessage());
            return null;
        }
    }

    /**
     * Obtiene la lista de nombres de mapas guardados.
     * 
     * @return Array con los nombres de los mapas
     */
    public String[] listarMapasGuardados() {
        return gestorArchivos.listarArchivosMapa();
    }

    /**
     * Verifica si ya existe un personaje con el nombre especificado en alguna
     * partida guardada.
     * Solo lee la primera línea de cada archivo para mayor eficiencia.
     * 
     * @param nombrePersonaje Nombre del personaje a verificar
     * @return true si ya existe un personaje con ese nombre, false en caso
     *         contrario
     */
    public boolean existePersonajeConNombre(String nombrePersonaje) {
        if (nombrePersonaje == null || nombrePersonaje.isEmpty()) {
            return false;
        }

        String[] partidasGuardadas = listarPartidasGuardadas();

        for (String nombrePartida : partidasGuardadas) {
            String rutaArchivo = gestorArchivos.generarRutaArchivo(nombrePartida);

            try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {
                String nombrePersonajeGuardado = lector.readLine();

                if (nombrePersonaje.equalsIgnoreCase(nombrePersonajeGuardado)) {
                    return true;
                }
            } catch (IOException e) {
                System.out
                        .println("Error al verificar nombre de personaje en " + nombrePartida + ": " + e.getMessage());
            }
        }

        return false;
    }
}
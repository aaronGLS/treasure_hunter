package treasure_hunter.model.persistencia;

import java.io.BufferedReader;
import java.io.PrintWriter;
import treasure_hunter.model.entidades.Personaje;

/**
 * Clase encargada de la serialización y deserialización de objetos Personaje.
 */
public class SerializadorPersonaje {

    /**
     * Serializa un personaje a un formato de texto.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param personaje Personaje a serializar
     */
    public void serializar(PrintWriter escritor, Personaje personaje) {
        serializarAtributosBasicos(escritor, personaje);
        
        escritor.println(personaje.getPosFila());
        escritor.println(personaje.getPosColumna());
        escritor.println(personaje.getPistasContador());
        
        String[] pistas = personaje.getPistas();
        for (int i = 0; i < personaje.getPistasContador(); i++) {
            escritor.println(pistas[i] != null ? pistas[i] : "");
        }
    }
    
    /**
     * Deserializa un personaje desde un formato de texto.
     * 
     * @param lector Lector de donde se cargarán los datos
     * @return Personaje reconstruido
     * @throws Exception Si hay problemas en la deserialización
     */
    public Personaje deserializar(BufferedReader lector) throws Exception {
        Personaje personaje = deserializarAtributosBasicos(lector);
        
        int posFila = Integer.parseInt(lector.readLine());
        int posColumna = Integer.parseInt(lector.readLine());
        int pistasContador = Integer.parseInt(lector.readLine());
        
        personaje.setPosFila(posFila);
        personaje.setPosColumna(posColumna);
        
        String[] pistas = new String[personaje.getMaxPistas()];
        for (int i = 0; i < pistasContador; i++) {
            String pista = lector.readLine();
            if (!pista.isEmpty()) {
                pistas[i] = pista;
            }
        }
        
        personaje.setPistas(pistas);
        personaje.setPistasContador(pistasContador);
        
        return personaje;
    }
    
    /**
     * Serializa los atributos básicos de un personaje que son comunes
     * entre la serialización completa y la del historial.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param personaje Personaje a serializar
     */
    public void serializarAtributosBasicos(PrintWriter escritor, Personaje personaje) {
        escritor.println(personaje.getNombre());
        escritor.println(personaje.getHp());
        escritor.println(personaje.getMp());
        escritor.println(personaje.getAtaque());
        escritor.println(personaje.getDefensa());
        escritor.println(personaje.getMovimientos());
        escritor.println(personaje.getCombatesRealizados());
        escritor.println(personaje.getBatallasGanadas());
        escritor.println(personaje.getBatallasPerdidas());
        escritor.println(personaje.getVecesHuido());
        escritor.println(personaje.getHaEncontradoTesoro());
    }
    
    /**
     * Deserializa los atributos básicos de un personaje que son comunes
     * entre la deserialización completa y la del historial.
     * 
     * @param lector Lector de donde se cargarán los datos
     * @return Personaje con los atributos básicos configurados
     * @throws Exception Si hay problemas en la deserialización
     */
    public Personaje deserializarAtributosBasicos(BufferedReader lector) throws Exception {
        String nombre = lector.readLine();
        int hp = Integer.parseInt(lector.readLine());
        int mp = Integer.parseInt(lector.readLine());
        int ataque = Integer.parseInt(lector.readLine());
        int defensa = Integer.parseInt(lector.readLine());
        int movimientos = Integer.parseInt(lector.readLine());
        int combatesRealizados = Integer.parseInt(lector.readLine());
        int batallasGanadas = Integer.parseInt(lector.readLine());
        int batallasPerdidas = Integer.parseInt(lector.readLine());
        int vecesHuido = Integer.parseInt(lector.readLine());
        boolean haEncontradoTesoro = Boolean.parseBoolean(lector.readLine());
        
        Personaje personaje = new Personaje(nombre, hp, mp, ataque, defensa);
        personaje.setMovimientos(movimientos);
        personaje.setCombatesRealizados(combatesRealizados);
        personaje.setBatallasGanadas(batallasGanadas);
        personaje.setBatallasPerdidas(batallasPerdidas);
        personaje.setVecesHuido(vecesHuido);
        personaje.setHaEncontradoTesoro(haEncontradoTesoro);
        
        return personaje;
    }
}

package treasure_hunter.controller.comandos;

/**
 * Interfaz que define el contrato base para todos los comandos del sistema.
 * Implementa el patrón Command para estandarizar las acciones del juego.
 */
public interface AbstractCommand {
    
    /**
     * Método que cada comando concreto debe implementar.
     * Encapsula la acción específica que realiza el comando.
     * 
     * @return booleano que indica si el comando se ejecutó correctamente.
     */
    boolean ejecutar();
}

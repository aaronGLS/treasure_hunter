package treasure_hunter.model.fabrica;

import treasure_hunter.model.entidades.casillas.Casilla;

/**
 * Interfaz que define los métodos comunes para las fábricas de casillas.
 * Permite tener diferentes implementaciones para la creación de casillas:
 * - Con entrada interactiva del usuario (FabricaCasilla)
 * - Con datos precargados para persistencia (FabricaCasillaPersistencia)
 */
public interface IFabricaCasilla {
    
    /**
     * Método principal que crea una casilla a partir del tipo especificado.
     *
     * @param tipo    Tipo de casilla ("normal", "trampa", "pista", etc.)
     * @param fila    Fila en el mapa donde se ubicará la casilla
     * @param columna Columna en el mapa donde se ubicará la casilla
     * @return Instancia de Casilla configurada según el tipo
     */
    Casilla crearCasilla(String tipo, int fila, int columna);
    
    /**
     * Crea una casilla normal.
     *
     * @param fila    Fila en el mapa
     * @param columna Columna en el mapa
     * @return Nueva instancia de CasillaNormal
     */
    Casilla crearCasillaNormal(int fila, int columna);
    
    /**
     * Crea una casilla de tipo muro.
     *
     * @param fila    Fila en el mapa
     * @param columna Columna en el mapa
     * @return Nueva instancia de CasillaMuro
     */
    Casilla crearCasillaMuro(int fila, int columna);
    
    /**
     * Crea una casilla de tipo tesoro.
     *
     * @param fila    Fila en el mapa
     * @param columna Columna en el mapa
     * @return Nueva instancia de CasillaTesoro
     */
    Casilla crearCasillaTesoro(int fila, int columna);
}

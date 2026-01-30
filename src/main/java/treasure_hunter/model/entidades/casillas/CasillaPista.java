package treasure_hunter.model.entidades.casillas;

import treasure_hunter.model.util.VistaConsola;
import treasure_hunter.model.entidades.Personaje;
import treasure_hunter.model.entidades.Mapa;
import treasure_hunter.model.util.DiseñoConsola;

/**
 * Clase que representa una casilla de pista, que ofrece una indicación sobre la
 * ubicación del tesoro.
 */
public class CasillaPista extends Casilla {
    /**
     * Enum que define los tipos de pista disponibles.
     */
    public enum TipoPista {
        DISTANCIA, 
        DIRECCION 
    }

    private TipoPista tipoPista;
    private boolean leida;
    private Mapa mapa; 

    /**
     * Constructor para una casilla de pista.
     * 
     * @param fila      Fila en el mapa.
     * @param columna   Columna en el mapa.
     * @param tipoPista Tipo de la pista (DISTANCIA o DIRECCION).
     */
    public CasillaPista(int fila, int columna, TipoPista tipoPista) {
        super(fila, columna, "pista");
        this.tipoPista = tipoPista;
        this.leida = false;
    }

    /**
     * Constructor para definir una pista manualmente..
     * 
     * @param fila         Fila en el mapa.
     * @param columna      Columna en el mapa.
     * @param tipoPista    Tipo de pista.
     * @param valorPista   Valor específico de la pista (ignorado, mantenido para compatibilidad).
     */
    public CasillaPista(int fila, int columna, TipoPista tipoPista, String valorPista) {
        this(fila, columna, tipoPista);
    }

    /**
     * Constructor alternativo para mantener compatibilidad.
     * 
     * @param fila         Fila en el mapa.
     * @param columna      Columna en el mapa.
     * @param mensajePista Texto completo de la pista (ignorado, mantenido para compatibilidad).
     */
    public CasillaPista(int fila, int columna, String mensajePista) {
        this(fila, columna, TipoPista.DISTANCIA);
    }

    /**
     * Establece el mapa para poder calcular pistas dinámicas.
     * 
     * @param mapa El mapa del juego.
     */
    public void setMapa(Mapa mapa) {
        this.mapa = mapa;
    }

    /**
     * Calcula y obtiene el mensaje de pista basado en la posición del jugador y del tesoro.
     * 
     * @param personaje El personaje que recibe la pista.
     * @return El mensaje de la pista.
     */
    private String calcularMensajePista(Personaje personaje) {
        if (mapa == null) {
            return "No se puede calcular la pista sin referencia al mapa.";
        }
        
        int jugadorFila = personaje.getPosFila();
        int jugadorColumna = personaje.getPosColumna();
        int tesoroFila = mapa.getTesoroFila();
        int tesoroColumna = mapa.getTesoroColumna();
        
        if (tipoPista == TipoPista.DIRECCION) {
            return calcularPistaDireccion(jugadorFila, jugadorColumna, tesoroFila, tesoroColumna);
        } else { 
            return calcularPistaDistancia(jugadorFila, jugadorColumna, tesoroFila, tesoroColumna);
        }
    }
    
    /**
     * Calcula la pista de dirección hacia el tesoro.
     */
    private String calcularPistaDireccion(int jugadorFila, int jugadorColumna, int tesoroFila, int tesoroColumna) {
        String direccion = "";
        
        if (tesoroFila < jugadorFila) {
            direccion += "norte";
        } else if (tesoroFila > jugadorFila) {
            direccion += "sur";
        }
        
        if (tesoroColumna > jugadorColumna) {
            direccion = direccion.isEmpty() ? "este" : direccion + "este";
        } else if (tesoroColumna < jugadorColumna) {
            direccion = direccion.isEmpty() ? "oeste" : direccion + "oeste";
        }
        
        if (direccion.isEmpty()) {
            direccion = "muy cerca";
        }
        
        return "El tesoro se encuentra hacia el " + direccion;
    }
    
    /**
     * Calcula la pista de distancia hacia el tesoro.
     */
    private String calcularPistaDistancia(int jugadorFila, int jugadorColumna, int tesoroFila, int tesoroColumna) {
        int distancia = Math.abs(tesoroFila - jugadorFila) + Math.abs(tesoroColumna - jugadorColumna);
        
        if (distancia <= 2) {
            return "¡El tesoro está muy cerca! Puedes sentir su presencia.";
        } else if (distancia <= 5) {
            return "El tesoro está cerca, en unos pocos pasos.";
        } else if (distancia <= 10) {
            return "El tesoro está a una distancia moderada.";
        } else if (distancia <= 15) {
            return "El tesoro está lejos, hay que seguir buscando.";
        } else {
            return "El tesoro está muy lejos, estás en la dirección equivocada.";
        }
    }

    /**
     * Aplica el efecto de la pista, calculando y mostrando el mensaje según la posición actual.
     * 
     * @param personaje El jugador.
     */
    @Override
    public void aplicarEfecto(Personaje personaje) {
        if (mapa == null) {
            DiseñoConsola.printError("Error: No se ha establecido el mapa para esta pista.");
            DiseñoConsola.printMessage("Asegúrate de llamar a setMapa antes de usar esta casilla.");
            VistaConsola.pausar();
            return;
        }

        if (leida) {
            DiseñoConsola.printWarning("Ya has leído esta pista anteriormente.");
            VistaConsola.pausar();
            return;
        }

        DiseñoConsola.printHeader("CASILLA DE PISTA");

        String mensaje = calcularMensajePista(personaje);
        personaje.setUltimaPista(mensaje);
        DiseñoConsola.printMessage("Has encontrado una pista importante:", DiseñoConsola.ANSI_AZUL_VIOLETA);
        DiseñoConsola.printDivider();
        DiseñoConsola.printSuccess(mensaje);
        this.leida = true;
        DiseñoConsola.printFooter();
        VistaConsola.pausar();
    }

    /**
     * Devuelve la representación en consola de una casilla de pista.
     * 
     * @return "P" que indica una pista.
     */
    @Override
    public String mostrar() {
        return leida ? "P!" : "P?";
    }

    /**
     * Obtiene el tipo de la pista.
     * 
     * @return El tipo de la pista.
     */
    public TipoPista getTipoPista() {
        return tipoPista;
    }

    /**
     * Establece el tipo de la pista.
     * 
     * @param tipoPista El tipo de la pista.
     */
    public void setTipoPista(TipoPista tipoPista) {
        this.tipoPista = tipoPista;
    }

    /**
     * Indica si la pista ya ha sido leída.
     * 
     * @return true si la pista ya fue leída, false en caso contrario.
     */
    public boolean isLeida() {
        return leida;
    }

    /**
     * Establece el estado de lectura de la pista.
     * 
     * @param leida true si fue leída, false si no.
     */
    public void setLeida(boolean leida) {
        this.leida = leida;
    }
}

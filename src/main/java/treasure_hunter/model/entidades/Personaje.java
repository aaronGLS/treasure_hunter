package treasure_hunter.model.entidades;

/**
 * Clase que representa al jugador en el juego Treasure Hunter.
 * Contiene atributos básicos, estadísticas para combate, contadores de eventos,
 * posición en el mapa
 * y un arreglo para almacenar las pistas obtenidas durante la partida.
 */
public class Personaje {
    private String nombre;
    private int hp;
    private int mp;
    private int ataque;
    private int defensa;
    private int hpMaximo;
    private int mpMaximo;
    private int movimientos;
    private int combatesRealizados;
    private int batallasGanadas;
    private int batallasPerdidas;
    private int vecesHuido;
    private int posFila;
    private int posColumna;
    private boolean haEncontradoTesoro;
    private static final int MAX_PISTAS = 10;
    private String[] pistas;
    private int pistasContador;

    /**
     * Constructor para inicializar el personaje con sus atributos básicos.
     * 
     * @param nombre  Nombre del personaje.
     * @param hp      Puntos de vida iniciales.
     * @param mp      Puntos de maná iniciales.
     * @param ataque  Valor de ataque.
     * @param defensa Valor de defensa.
     */
    public Personaje(String nombre) {
        this.nombre = nombre;
        this.hp = 150;
        this.mp = 10;
        this.ataque = 20;
        this.defensa = 20;
        this.hpMaximo = hp;
        this.mpMaximo = mp;
        this.movimientos = 0;
        this.combatesRealizados = 0;
        this.batallasGanadas = 0;
        this.batallasPerdidas = 0;
        this.vecesHuido = 0;
        this.posFila = 0;
        this.posColumna = 0;
        this.haEncontradoTesoro = false;
        this.pistas = new String[MAX_PISTAS];
        this.pistasContador = 0;
    }

    /**
     * Constructor para inicializar el personaje con todos sus atributos.
     * 
     * @param nombre             Nombre del personaje.
     * @param hp                 Puntos de vida iniciales.
     * @param mp                 Puntos de maná iniciales.
     * @param ataque             Valor de ataque.
     * @param defensa            Valor de defensa.
     * @param hpMaximo           Puntos de vida máximos.
     * @param mpMaximo           Puntos de maná máximos.
     * @param movimientos        Número de movimientos realizados.
     * @param combatesRealizados Número de combates realizados.
     * @param batallasGanadas    Número de batallas ganadas.
     * @param batallasPerdidas   Número de batallas perdidas.
     * @param vecesHuido         Número de veces que ha huido de un combate.
     * @param posFila            Fila actual en el mapa.
     * @param posColumna         Columna actual en el mapa.
     * @param haEncontradoTesoro Indica si ha encontrado el tesoro.
     */
    public Personaje(String nombre, int hp, int mp, int ataque, int defensa) {
        this.nombre = nombre;
        this.hp = hp;
        this.mp = mp;
        this.ataque = ataque;
        this.defensa = defensa;
        this.hpMaximo = hp;
        this.mpMaximo = mp;
        this.movimientos = 0;
        this.combatesRealizados = 0;
        this.batallasGanadas = 0;
        this.batallasPerdidas = 0;
        this.vecesHuido = 0;
        this.posFila = 0;
        this.posColumna = 0;
        this.haEncontradoTesoro = false;
        this.pistas = new String[MAX_PISTAS];
        this.pistasContador = 0;
    }

    /*
     * constructor vacio para poder instanciar el personaje
     */
    public Personaje() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getHpMaximo() {
        return hpMaximo;
    }

    public void setHpMaximo(int hpMaximo) {
        this.hpMaximo = hpMaximo;
    }

    public int getMpMaximo() {
        return mpMaximo;
    }

    public void setMpMaximo(int mpMaximo) {
        this.mpMaximo = mpMaximo;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(int movimientos) {
        this.movimientos = movimientos;
    }

    public int getCombatesRealizados() {
        return combatesRealizados;
    }

    public void setCombatesRealizados(int combatesRealizados) {
        this.combatesRealizados = combatesRealizados;
    }

    public int getBatallasGanadas() {
        return batallasGanadas;
    }

    public void setBatallasGanadas(int batallasGanadas) {
        this.batallasGanadas = batallasGanadas;
    }

    public int getBatallasPerdidas() {
        return batallasPerdidas;
    }

    public void setBatallasPerdidas(int batallasPerdidas) {
        this.batallasPerdidas = batallasPerdidas;
    }

    public int getVecesHuido() {
        return vecesHuido;
    }

    public void setVecesHuido(int vecesHuido) {
        this.vecesHuido = vecesHuido;
    }

    public int getPosFila() {
        return posFila;
    }

    public void setPosFila(int posFila) {
        this.posFila = posFila;
    }

    public int getPosColumna() {
        return posColumna;
    }

    public void setPosColumna(int posColumna) {
        this.posColumna = posColumna;
    }

    public boolean getHaEncontradoTesoro() {
        return haEncontradoTesoro;
    }

    public void setHaEncontradoTesoro(boolean haEncontradoTesoro) {
        this.haEncontradoTesoro = haEncontradoTesoro;
    }

    public int atacar() {
        return (int) Math.round(this.ataque * 0.75);
    }

    /**
     * Agrega una pista al arreglo de pistas, si hay espacio disponible.
     * 
     * @param pista Texto de la pista obtenida.
     */
    public void agregarPista(String pista) {
        if (pistasContador < MAX_PISTAS) {
            pistas[pistasContador] = pista;
            pistasContador++;
        } else {
            System.out.println("No se pueden almacenar más pistas.");
        }
    }

    /**
     * Devuelve el arreglo de pistas obtenidas.
     * 
     * @return Arreglo de pistas.
     */
    public String[] getPistas() {
        return pistas;
    }

    /**
     * Devuelve la última pista obtenida.
     * 
     * @return Última pista o cadena vacía si no hay pistas.
     */
    public String getUltimaPista() {
        if (pistasContador > 0) {
            return pistas[pistasContador - 1];
        }
        return "No hay pistas disponibles.";
    }

    /**
     * Devuelve el contador actual de pistas obtenidas.
     * 
     * @return Número de pistas obtenidas
     */
    public int getPistasContador() {
        return pistasContador;
    }

    /**
     * Establece el contador de pistas obtenidas.
     * 
     * @param pistasContador Nuevo valor para el contador de pistas
     */
    public void setPistasContador(int pistasContador) {
        this.pistasContador = pistasContador;
    }

    /**
     * Devuelve el número máximo de pistas que se pueden almacenar.
     * 
     * @return Máximo número de pistas
     */
    public int getMaxPistas() {
        return MAX_PISTAS;
    }

    /**
     * Resta puntos de vida al personaje al recibir daño.
     * 
     * @param daño Valor del daño recibido.
     */
    public void recibirDaño(int daño) {
        this.hp -= daño;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    /**
     * Consume puntos de maná del personaje.
     * 
     * @param consumo Valor de MP a consumir.
     */
    public void consumirMana(int consumo) {
        this.mp -= consumo;
        if (this.mp < 0) {
            this.mp = 0;
        }
    }

    /**
     * Aumenta los puntos de vida del personaje mediante curación.
     * 
     * @param curacion Valor a sumar a los puntos de vida.
     */
    public void curar(int curacion) {
        if (curacion > 0) {
            this.hp += curacion;
        }

        if (this.hp > this.hpMaximo) {
            this.hp = this.hpMaximo;
        }
    }

    /**
     * Aumenta los puntos de maná del personaje.
     * 
     * @param cantidad Valor a sumar a los puntos de maná.
     */
    public void incrementarMp(int cantidad) {
        this.mp += cantidad;
        if (this.mp > this.mpMaximo) {
            this.mp = this.mpMaximo;
        }
    }

    /**
     * Incrementa el contador de movimientos.
     */
    public void incrementarMovimientos() {
        this.movimientos++;
    }

    /**
     * Incrementa el contador de combates realizados.
     */
    public void incrementarCombatesRealizados() {
        this.combatesRealizados++;
    }

    /**
     * Incrementa el contador de batallas ganadas.
     */
    public void incrementarBatallasGanadas() {
        this.batallasGanadas++;
    }

    /**
     * Incrementa el contador de batallas perdidas.
     */
    public void incrementarBatallasPerdidas() {
        this.batallasPerdidas++;
    }

    /**
     * Incrementa el contador de veces que ha huido de un combate.
     */
    public void incrementarVecesHuido() {
        this.vecesHuido++;
    }

    public void setPistas(String[] pistas) {
        this.pistas = pistas;
    }

    /**
     * Establece la última pista obtenida por el personaje.
     * Este método agrega la pista al arreglo de pistas usando el método
     * agregarPista.
     * 
     * @param mensajePista Texto de la pista a establecer.
     */
    public void setUltimaPista(String mensajePista) {
        agregarPista(mensajePista);
    }

    /**
     * Crea una copia del personaje con las estadísticas básicas.
     * 
     * @return Una nueva instancia de Personaje con las estadísticas básicas
     *         copiadas.
     */
    public Personaje crearCopiaEstadistica() {
        Personaje copia = new Personaje(
                this.nombre);

        copia.setHaEncontradoTesoro(this.haEncontradoTesoro);
        copia.setMovimientos(this.movimientos);
        copia.setCombatesRealizados(this.combatesRealizados);
        copia.setBatallasGanadas(this.batallasGanadas);
        copia.setBatallasPerdidas(this.batallasPerdidas);
        copia.setVecesHuido(this.vecesHuido);

        return copia;
    }

}

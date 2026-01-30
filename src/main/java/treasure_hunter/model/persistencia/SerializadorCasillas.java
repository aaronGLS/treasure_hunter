package treasure_hunter.model.persistencia;

import java.io.BufferedReader;
import java.io.PrintWriter;
import treasure_hunter.model.entidades.*;
import treasure_hunter.model.entidades.casillas.Casilla;
import treasure_hunter.model.entidades.casillas.CasillaEnemigos;
import treasure_hunter.model.entidades.casillas.CasillaEnergia;
import treasure_hunter.model.entidades.casillas.CasillaPista;
import treasure_hunter.model.entidades.casillas.CasillaTeletransporte;
import treasure_hunter.model.entidades.casillas.CasillaTesoro;
import treasure_hunter.model.entidades.casillas.CasillaTrampa;
import treasure_hunter.model.fabrica.FabricaCasillaPersistencia;
import treasure_hunter.model.util.VistaConsola;

/**
 * Clase encargada de la serialización y deserialización de las casillas del
 * mapa.
 */
public class SerializadorCasillas {
    private FabricaCasillaPersistencia fabricaCasillaPersistencia;

    /**
     * Constructor que inicializa las fábricas de casillas.
     */
    public SerializadorCasillas() {
        this.fabricaCasillaPersistencia = new FabricaCasillaPersistencia();
    }

    /**
     * Serializa todas las casillas de un mapa.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param mapa     Mapa cuyas casillas se van a serializar
     */
    public void serializar(PrintWriter escritor, Mapa mapa) {
        Casilla[][] casillas = mapa.getMatrizCasillas();

        for (int i = 0; i < mapa.getFilas(); i++) {
            for (int j = 0; j < mapa.getColumnas(); j++) {
                Casilla c = casillas[i][j];
                serializarCasilla(escritor, c);
            }
        }
    }

    /**
     * Serializa una casilla específica.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param casilla  Casilla a serializar
     */
    private void serializarCasilla(PrintWriter escritor, Casilla casilla) {
        escritor.println(casilla.getTipo());
        escritor.println(casilla.getFila());
        escritor.println(casilla.getColumna());

        if (casilla instanceof CasillaTrampa) {
            serializarCasillaTrampa(escritor, (CasillaTrampa) casilla);
        } else if (casilla instanceof CasillaTesoro) {
            serializarCasillaTesoro(escritor, (CasillaTesoro) casilla);
        } else if (casilla instanceof CasillaPista) {
            serializarCasillaPista(escritor, (CasillaPista) casilla);
        } else if (casilla instanceof CasillaEnemigos) {
            serializarCasillaEnemigos(escritor, (CasillaEnemigos) casilla);
        } else if (casilla instanceof CasillaEnergia) {
            serializarCasillaEnergia(escritor, (CasillaEnergia) casilla);
        } else if (casilla instanceof CasillaTeletransporte) {
            serializarCasillaTeletransporte(escritor, (CasillaTeletransporte) casilla);
        }
    }

    /**
     * Serializa una casilla trampa.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param casilla  Casilla a serializar
     */
    private void serializarCasillaTrampa(PrintWriter escritor, CasillaTrampa casilla) {
        escritor.println(casilla.getDaño());
        escritor.println(casilla.getTipoPenalizacion());
        escritor.println(casilla.isActivada());
    }

    /**
     * Serializa una casilla tesoro.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param casilla  Casilla a serializar
     */
    private void serializarCasillaTesoro(PrintWriter escritor, CasillaTesoro casilla) {
        escritor.println(casilla.isReclamado());
    }

    /**
     * Serializa una casilla pista.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param casilla  Casilla a serializar
     */
    private void serializarCasillaPista(PrintWriter escritor, CasillaPista casilla) {
        escritor.println(casilla.getTipoPista().name());
        escritor.println(casilla.isLeida());
    }

    /**
     * Serializa una casilla enemigos.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param casilla  Casilla a serializar
     */
    private void serializarCasillaEnemigos(PrintWriter escritor, CasillaEnemigos casilla) {
        escritor.println(casilla.getNivelEnemigo());
        escritor.println(casilla.isDerrotado());
        escritor.println(casilla.isPermiteHuida());
        escritor.println(casilla.isUsarReubicacion());

        if (casilla.isUsarReubicacion()) {
            escritor.println(casilla.getDestinoReubicacionFila());
            escritor.println(casilla.getDestinoReubicacionColumna());
        } else {
            escritor.println(casilla.getPenalizacion());
            escritor.println(casilla.getTipoPenalizacion());
            escritor.println(casilla.isEsPorcentaje());
        }
    }

    /**
     * Serializa una casilla teletransporte.
     * 
     * @param escritor Escritor donde se guardarán los datos
     * @param casilla  Casilla a serializar
     */
    private void serializarCasillaTeletransporte(PrintWriter escritor, CasillaTeletransporte casilla) {
        escritor.println(casilla.isTeletransporteAleatorio());
        if (!casilla.isTeletransporteAleatorio()) {
            escritor.println(casilla.getDestinoFila());
            escritor.println(casilla.getDestinoColumna());
        }
    }

    /**
     * Serializa una casilla energía.
     */
    private void serializarCasillaEnergia(PrintWriter escritor, CasillaEnergia casilla) {
        escritor.println(casilla.getCantidadRecuperacion());
        escritor.println(casilla.getTipoEnergia());
    }

    /**
     * Deserializa las casillas y las configura en el mapa.
     * Utiliza la fábrica de persistencia para crear casillas sin interacción del
     * usuario.
     * 
     * @param lector Lector de donde se cargarán los datos
     * @param mapa   Mapa donde se configurarán las casillas
     * @throws Exception Si hay problemas en la deserialización
     */
    public void deserializarYConfigurar(BufferedReader lector, Mapa mapa) throws Exception {
        Casilla[][] casillas = new Casilla[mapa.getFilas()][mapa.getColumnas()];

        for (int i = 0; i < mapa.getFilas(); i++) {
            for (int j = 0; j < mapa.getColumnas(); j++) {
                casillas[i][j] = deserializarCasilla(lector);
            }
        }

        mapa.setMatrizCasillas(casillas);

        for (int i = 0; i < mapa.getFilas(); i++) {
            for (int j = 0; j < mapa.getColumnas(); j++) {
                Casilla c = casillas[i][j];
                if (c instanceof CasillaTeletransporte f) {
                    (f).setMapa(mapa);
                } else if (c instanceof CasillaPista f) {
                    (f).setMapa(mapa);
                }
            }
        }
    }

    /**
     * Deserializa una casilla individual utilizando la fábrica de persistencia.
     * 
     * @param lector Lector de donde se cargarán los datos
     * @return Casilla reconstruida
     * @throws Exception Si hay problemas en la deserialización
     */
    private Casilla deserializarCasilla(BufferedReader lector) throws Exception {
        String tipoCasilla = lector.readLine();
        int fila = Integer.parseInt(lector.readLine());
        int columna = Integer.parseInt(lector.readLine());

        Casilla casilla = fabricaCasillaPersistencia.crearCasilla(tipoCasilla, fila, columna);

        if (casilla instanceof CasillaTrampa) {
            deserializarCasillaTrampa(lector, (CasillaTrampa) casilla);
        } else if (casilla instanceof CasillaTesoro) {
            deserializarCasillaTesoro(lector, (CasillaTesoro) casilla);
        } else if (casilla instanceof CasillaPista) {
            deserializarCasillaPista(lector, (CasillaPista) casilla);
        } else if (casilla instanceof CasillaEnemigos) {
            deserializarCasillaEnemigos(lector, (CasillaEnemigos) casilla);
        } else if (casilla instanceof CasillaEnergia) {
            deserializarCasillaEnergia(lector, (CasillaEnergia) casilla);
        } else if (casilla instanceof CasillaTeletransporte) {
            deserializarCasillaTeletransporte(lector, (CasillaTeletransporte) casilla);
        }

        return casilla;
    }

    private void deserializarCasillaTeletransporte(BufferedReader lector, CasillaTeletransporte casilla)
            throws Exception {
        casilla.setTeletransporteAleatorio(Boolean.parseBoolean(lector.readLine()));
        if (!casilla.isTeletransporteAleatorio()) {
            casilla.setDestinoFila(Integer.parseInt(lector.readLine()));
            casilla.setDestinoColumna(Integer.parseInt(lector.readLine()));
        }
    }

    /**
     * Deserializa una casilla trampa.
     */
    private void deserializarCasillaTrampa(BufferedReader lector, CasillaTrampa casilla) throws Exception {
        casilla.setDaño(Integer.parseInt(lector.readLine()));
        casilla.setTipoPenalizacion(lector.readLine());
        casilla.setActivada(Boolean.parseBoolean(lector.readLine()));
    }

    /**
     * Deserializa una casilla tesoro.
     */
    private void deserializarCasillaTesoro(BufferedReader lector, CasillaTesoro casilla) throws Exception {
        casilla.setReclamado(Boolean.parseBoolean(lector.readLine()));
    }

    /**
     * Deserializa una casilla pista.
     */
    private void deserializarCasillaPista(BufferedReader lector, CasillaPista casilla) throws Exception {
        try {
            String tipoPistaStr = lector.readLine();

            try {
                CasillaPista.TipoPista tipoPista = CasillaPista.TipoPista.valueOf(tipoPistaStr);
                casilla.setTipoPista(tipoPista);
                casilla.setLeida(Boolean.parseBoolean(lector.readLine()));
            } catch (IllegalArgumentException e) {
                VistaConsola.mostrarMensajeLinea(
                        "Detectado formato de pista incompatible. Convirtiendo pista al nuevo formato...");
                casilla.setTipoPista(CasillaPista.TipoPista.DISTANCIA);
                casilla.setLeida(Boolean.parseBoolean(lector.readLine()));
            }
        } catch (Exception e) {
            VistaConsola.mostrarMensajeLinea("Error al deserializar casilla pista: " + e.getMessage());
            casilla.setLeida(false);
        }
    }

    /**
     * Deserializa una casilla enemigos.
     * 
     * @param lector  Lector de donde se cargarán los datos
     * @param casilla Casilla a deserializar
     */
    private void deserializarCasillaEnemigos(BufferedReader lector, CasillaEnemigos casilla) throws Exception {
        casilla.setNivelEnemigo(Integer.parseInt(lector.readLine()));
        casilla.setDerrotado(Boolean.parseBoolean(lector.readLine()));
        casilla.setPermiteHuida(Boolean.parseBoolean(lector.readLine()));
        casilla.setUsarReubicacion(Boolean.parseBoolean(lector.readLine()));

        if (casilla.isUsarReubicacion()) {
            casilla.setDestinoReubicacionFila(Integer.parseInt(lector.readLine()));
            casilla.setDestinoReubicacionColumna(Integer.parseInt(lector.readLine()));
        } else {
            casilla.setPenalizacion(Integer.parseInt(lector.readLine()));
            casilla.setTipoPenalizacion(lector.readLine());
            casilla.setEsPorcentaje(Boolean.parseBoolean(lector.readLine()));
        }
    }

    /**
     * Deserializa una casilla energía.
     */
    private void deserializarCasillaEnergia(BufferedReader lector, CasillaEnergia casilla) throws Exception {
        casilla.setCantidadRecuperacion(Integer.parseInt(lector.readLine()));
        casilla.setTipoEnergia(lector.readLine());
    }
}

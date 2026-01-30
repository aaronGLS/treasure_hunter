package treasure_hunter.model.reportes;

import treasure_hunter.model.entidades.Personaje;

/**
 * Clase que genera reportes estadísticos del juego a partir de la información
 * de los Personajes.
 * Los reportes se generan en forma de cadenas de texto que pueden ser mostradas
 * en consola, y también provee métodos para obtener datos estructurados.
 */
public class ReporteJuego {

    /**
     * Enumeración para identificar los tipos de reporte disponibles.
     */
    public enum TipoReporte {
        POR_MOVIMIENTOS,
        POR_BATALLAS_GANADAS,
        DE_DERROTAS
    }

    /**
     * Obtiene los personajes filtrados y ordenados según el tipo de reporte.
     * 
     * @param personajes  Arreglo de todos los personajes.
     * @param tipoReporte Tipo de reporte que determina el filtro y ordenamiento.
     * @return Arreglo de personajes filtrados y ordenados.
     */
    public Personaje[] obtenerPersonajesFiltradosOrdenados(Personaje[] personajes, TipoReporte tipoReporte) {
        if (personajes == null || personajes.length == 0) {
            return new Personaje[0];
        }

        // Filtrar según el tipo de reporte
        Personaje[] filtrados = filtrarPersonajes(personajes, tipoReporte);

        // Ordenar según el tipo de reporte
        if (tipoReporte == TipoReporte.POR_MOVIMIENTOS) {
            ordenarPersonajesDesc(filtrados);
        } else if (tipoReporte == TipoReporte.POR_BATALLAS_GANADAS) {
            ordenarPersonajeAsc(filtrados);
        }
        // DE_DERROTAS no tiene ordenamiento específico

        return filtrados;
    }

    /**
     * Filtra los personajes según el tipo de reporte.
     * 
     * @param personajes  Arreglo de personajes a filtrar.
     * @param tipoReporte Tipo de reporte que determina el criterio de filtrado.
     * @return Arreglo con los personajes que cumplen el criterio.
     */
    private Personaje[] filtrarPersonajes(Personaje[] personajes, TipoReporte tipoReporte) {
        // Contar cuántos cumplen el criterio
        int contador = 0;
        for (Personaje p : personajes) {
            if (p != null && cumpleCriterio(p, tipoReporte)) {
                contador++;
            }
        }

        // Crear arreglo con el tamaño exacto
        Personaje[] resultado = new Personaje[contador];
        int indice = 0;
        for (Personaje p : personajes) {
            if (p != null && cumpleCriterio(p, tipoReporte)) {
                resultado[indice++] = p;
            }
        }

        return resultado;
    }

    /**
     * Verifica si un personaje cumple el criterio del tipo de reporte.
     * 
     * @param personaje   Personaje a verificar.
     * @param tipoReporte Tipo de reporte con su criterio.
     * @return true si cumple el criterio, false en caso contrario.
     */
    private boolean cumpleCriterio(Personaje personaje, TipoReporte tipoReporte) {
        if (tipoReporte == TipoReporte.DE_DERROTAS) {
            return !personaje.getHaEncontradoTesoro();
        } else {
            // POR_MOVIMIENTOS y POR_BATALLAS_GANADAS muestran solo ganadores
            return personaje.getHaEncontradoTesoro();
        }
    }

    /**
     * Calcula el total de movimientos de un arreglo de personajes.
     * 
     * @param personajes Arreglo de personajes.
     * @return Suma total de movimientos.
     */
    public int calcularTotalMovimientos(Personaje[] personajes) {
        int total = 0;
        for (Personaje p : personajes) {
            if (p != null) {
                total += p.getMovimientos();
            }
        }
        return total;
    }

    /**
     * Calcula el promedio de movimientos de un arreglo de personajes.
     * 
     * @param personajes Arreglo de personajes.
     * @return Promedio de movimientos, o 0 si no hay personajes.
     */
    public double calcularPromedioMovimientos(Personaje[] personajes) {
        if (personajes == null || personajes.length == 0) {
            return 0.0;
        }
        return (double) calcularTotalMovimientos(personajes) / personajes.length;
    }

    /**
     * Calcula el total de batallas ganadas de un arreglo de personajes.
     * 
     * @param personajes Arreglo de personajes.
     * @return Suma total de batallas ganadas.
     */
    public int calcularTotalBatallasGanadas(Personaje[] personajes) {
        int total = 0;
        for (Personaje p : personajes) {
            if (p != null) {
                total += p.getBatallasGanadas();
            }
        }
        return total;
    }

    /**
     * Calcula el total de batallas perdidas de un arreglo de personajes.
     * 
     * @param personajes Arreglo de personajes.
     * @return Suma total de batallas perdidas.
     */
    public int calcularTotalBatallasPerdidas(Personaje[] personajes) {
        int total = 0;
        for (Personaje p : personajes) {
            if (p != null) {
                total += p.getBatallasPerdidas();
            }
        }
        return total;
    }

    /**
     * Obtiene el título del reporte según su tipo.
     * 
     * @param tipoReporte Tipo de reporte.
     * @return Título descriptivo del reporte.
     */
    public String obtenerTituloReporte(TipoReporte tipoReporte) {
        switch (tipoReporte) {
            case POR_MOVIMIENTOS:
                return "REPORTE POR MOVIMIENTOS";
            case POR_BATALLAS_GANADAS:
                return "REPORTE POR BATALLAS GANADAS";
            case DE_DERROTAS:
                return "REPORTE DE DERROTAS";
            default:
                return "REPORTE";
        }
    }

    /**
     * Obtiene la descripción del criterio de ordenamiento según el tipo de reporte.
     * 
     * @param tipoReporte Tipo de reporte.
     * @return Descripción del criterio de ordenamiento.
     */
    public String obtenerDescripcionReporte(TipoReporte tipoReporte) {
        switch (tipoReporte) {
            case POR_MOVIMIENTOS:
                return "Ganadores ordenados por movimientos (mayor a menor)";
            case POR_BATALLAS_GANADAS:
                return "Ganadores ordenados por victorias (menor a mayor)";
            case DE_DERROTAS:
                return "Personajes que no encontraron el tesoro";
            default:
                return "";
        }
    }

    /**
     * Genera un reporte de personajes que han encontrado el tesoro, ordenados de
     * forma descendente según la cantidad de movimientos realizados.
     * 
     * @param personajes Arreglo de personajes.
     * @return Cadena con el reporte.
     */
    public String generarReportePorMovimientos(Personaje[] personajes) {
        Personaje[] arr = new Personaje[personajes.length];
        for (int i = 0; i < personajes.length; i++) {
            arr[i] = personajes[i];
        }

        ordenarPersonajesDesc(arr);

        StringBuilder reporte = new StringBuilder();
        reporte.append("Reporte por Movimientos (descendente):\n");
        reporte.append(
                "Nombre | Movimientos | Combates Realizados | Batallas Ganadas | Batallas Perdidas | Veces Huido\n");
        for (Personaje p : arr) {
            if (p.getHaEncontradoTesoro()) {
                reporte.append(p.getNombre() + " | " + p.getMovimientos() + " | " + p.getCombatesRealizados()
                        + " | " + p.getBatallasGanadas() + " | " + p.getBatallasPerdidas() + " | " + p.getVecesHuido()
                        + "\n");
            }
        }
        return reporte.toString();
    }

    /**
     * Ordena de forma descendente un arreglo de Personaje según sus movimientos,
     * utilizando un algoritmo de burbuja con un enfoque basado en un ciclo while.
     *
     * @param personajes Arreglo de Personaje a ordenar.
     */
    public void ordenarPersonajesDesc(Personaje[] personajes) {
        int cantidadPersonajes = personajes.length;
        boolean seRealizoIntercambio = true;

        while (seRealizoIntercambio) {
            seRealizoIntercambio = false;

            for (int indiceActual = 0; indiceActual < cantidadPersonajes - 1; indiceActual++) {
                if (personajes[indiceActual].getMovimientos() < personajes[indiceActual + 1].getMovimientos()) {
                    Personaje auxiliar = personajes[indiceActual];
                    personajes[indiceActual] = personajes[indiceActual + 1];
                    personajes[indiceActual + 1] = auxiliar;
                    seRealizoIntercambio = true;
                }
            }
            cantidadPersonajes--;
        }
    }

    /**
     * Genera un reporte de personajes que han encontrado el tesoro, ordenados de
     * forma ascendente según la cantidad de batallas ganadas.
     * 
     * @param personajes Arreglo de personajes.
     */
    public void ordenarPersonajeAsc(Personaje[] personajes) {
        int cantidadPersonajes = personajes.length;
        boolean seRealizoIntercambio = true;

        while (seRealizoIntercambio) {
            seRealizoIntercambio = false;

            for (int indiceActual = 0; indiceActual < cantidadPersonajes - 1; indiceActual++) {
                if (personajes[indiceActual].getBatallasGanadas() > personajes[indiceActual + 1].getBatallasGanadas()) {
                    Personaje auxiliar = personajes[indiceActual];
                    personajes[indiceActual] = personajes[indiceActual + 1];
                    personajes[indiceActual + 1] = auxiliar;
                    seRealizoIntercambio = true;
                }
            }
            cantidadPersonajes--;
        }
    }

    /**
     * Genera un reporte de personajes que han encontrado el tesoro, ordenados de
     * forma ascendente según la cantidad de batallas ganadas.
     * 
     * @param personajes Arreglo de personajes.
     * @return Cadena con el reporte.
     */
    public String generarReportePorBatallasGanadas(Personaje[] personajes) {
        Personaje[] arr = new Personaje[personajes.length];
        for (int i = 0; i < personajes.length; i++) {
            arr[i] = personajes[i];
        }

        ordenarPersonajeAsc(arr);

        StringBuilder reporte = new StringBuilder();
        reporte.append("Reporte por Batallas Ganadas (ascendente):\n");
        reporte.append(
                "Nombre | Movimientos | Combates Realizados | Batallas Ganadas | Batallas Perdidas | Veces Huido\n");
        for (Personaje p : arr) {
            if (p.getHaEncontradoTesoro()) {
                reporte.append(p.getNombre() + " | " + p.getMovimientos() + " | " + p.getCombatesRealizados()
                        + " | " + p.getBatallasGanadas() + " | " + p.getBatallasPerdidas() + " | " + p.getVecesHuido()
                        + "\n");
            }
        }
        return reporte.toString();
    }

    /**
     * Genera un reporte de personajes que han perdido la partida (no han encontrado
     * el tesoro).
     * 
     * @param personajes Arreglo de personajes.
     * @return Cadena con el reporte.
     */
    public String generarReporteDeDerrotas(Personaje[] personajes) {
        StringBuilder reporte = new StringBuilder();
        reporte.append("Reporte de Personajes Derrotados:\n");
        reporte.append(
                "Nombre | Movimientos | Combates Realizados | Batallas Ganadas | Batallas Perdidas | Veces Huido\n");
        for (Personaje p : personajes) {
            if (!p.getHaEncontradoTesoro()) {
                reporte.append(p.getNombre() + " | " + p.getMovimientos() + " | " + p.getCombatesRealizados()
                        + " | " + p.getBatallasGanadas() + " | " + p.getBatallasPerdidas() + " | " + p.getVecesHuido()
                        + "\n");
            }
        }
        return reporte.toString();
    }
}

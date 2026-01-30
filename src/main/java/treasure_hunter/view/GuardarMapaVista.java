package treasure_hunter.view;

import treasure_hunter.model.util.VistaConsola;

/**
 * Vista para la operación de guardado de un mapa diseñado.
 */
public class GuardarMapaVista {
    
    /**
     * Muestra el título del proceso de guardado de mapa.
     */
    public void mostrarTituloGuardarMapa() {
        VistaConsola.limpiarPantalla();
        VistaConsola.mostrarMensajeLinea("GUARDAR MAPA DISEÑADO");
    }
    
    /**
     * Solicita al usuario ingresar un nombre para el mapa.
     * 
     * @return Nombre del mapa elegido por el usuario
     */
    public String solicitarNombreMapa() {
        VistaConsola.mostrarMensajeLinea("Ingresa un nombre para el mapa:");
        return VistaConsola.leerCadena();
    }
    
    /**
     * Muestra un mensaje indicando que el mapa ya existe y pregunta si desea sobrescribirlo.
     * 
     * @param nombreMapa Nombre del mapa existente
     * @return true si el usuario desea sobrescribir, false en caso contrario
     */
    public boolean confirmarSobrescritura(String nombreMapa) {
        VistaConsola.mostrarMensajeLinea("¡Advertencia! Ya existe un mapa con el nombre '" + nombreMapa + "'.");
        VistaConsola.mostrarMensajeLinea("¿Deseas sobrescribirlo? (s/n):");
        String respuesta = VistaConsola.leerCadena().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
    }
    
    /**
     * Muestra un mensaje de éxito al guardar el mapa.
     * 
     * @param nombreMapa Nombre del mapa guardado
     */
    public void mostrarExitoGuardado(String nombreMapa) {
        VistaConsola.mostrarMensajeLinea("¡Mapa '" + nombreMapa + "' guardado con éxito!");
        VistaConsola.pausar();
    }
    
    /**
     * Muestra un mensaje de error al guardar el mapa.
     * 
     * @param error Mensaje de error
     */
    public void mostrarErrorGuardado(String error) {
        VistaConsola.mostrarMensaje("Error al guardar el mapa: " + error);
        VistaConsola.pausar();
    }
}

package treasure_hunter.model.util;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

/**
 * VistaConsola es una clase utilitaria que centraliza la entrada y salida de
 * datos por consola.
 * Proporciona métodos estáticos para mostrar mensajes y leer entradas de forma
 * robusta,
 * validando la entrada del usuario y manejando adecuadamente los errores y
 * recursos del sistema.
 */
public class VistaConsola {

    private static Scanner scanner;
    private static boolean scannerCerrado = false;

    static {
        try {
            scanner = new Scanner(System.in);
        } catch (Exception e) {
            System.err.println("Error crítico: No se pudo inicializar el sistema de entrada.");
            scannerCerrado = true;
        }
    }

    /**
     * Muestra un mensaje en la consola sin agregar salto de línea.
     *
     * @param mensaje el mensaje a mostrar; si es nulo, no se realiza ninguna
     *                acción.
     */
    public static void mostrarMensaje(String mensaje) {
        if (mensaje != null) {
            System.out.print(mensaje);
        }
    }

    /**
     * Muestra un mensaje en la consola seguido de un salto de línea.
     *
     * @param mensaje el mensaje a mostrar; si es nulo, no se realiza ninguna
     *                acción.
     */
    public static void mostrarMensajeLinea(String mensaje) {
        if (mensaje != null) {
            System.out.println(mensaje);
        }
    }

    /**
     * Muestra un mensaje en la consola seguido de un salto de línea.
     *
     * @param mensaje el mensaje a mostrar; si es nulo, no se realiza ninguna
     *                acción.
     */
    public static void mostrarMensajeLinea(String mensaje, String color) {
        if (mensaje != null) {
            System.out.println(color + mensaje + DiseñoConsola.ANSI_RESET);
        }
    }

    /**
     * Muestra un mensaje en la consola sin agregar salto de línea.
     *
     * @param mensaje el mensaje a mostrar; si es nulo, no se realiza ninguna
     *                acción.
     */
    public static void mostrarMensaje(String mensaje, String color) {
        if (mensaje != null) {
            System.out.print(color + mensaje + DiseñoConsola.ANSI_RESET);
        }
    }

    /**
     * Verifica si el scanner puede ser utilizado para operaciones de entrada.
     * 
     * @return true si el scanner está disponible, false en caso contrario.
     */
    private static boolean verificarScanner() {
        if (scannerCerrado || scanner == null) {
            mostrarMensajeLinea("Error: El sistema de entrada ha sido cerrado o no está disponible.");
            return false;
        }
        return true;
    }

    /**
     * Lee una línea de texto ingresada por el usuario, eliminando espacios
     * innecesarios al inicio y al final.
     * Si ocurre un error durante la lectura, se notifica al usuario y se intenta
     * limpiar el buffer.
     *
     * @return la línea de texto ingresada o un string vacío en caso de error.
     */
    public static String leerCadena() {
        String entrada = "";
        if (!verificarScanner()) {
            return entrada;
        }

        try {
            entrada = scanner.nextLine().trim();
        } catch (NoSuchElementException e) {
            mostrarMensajeLinea("Error: No hay más líneas disponibles para leer.");
            reiniciarScanner();
        } catch (IllegalStateException e) {
            mostrarMensajeLinea("Error: El sistema de entrada ha sido cerrado.");
            scannerCerrado = true;
        } catch (Exception e) {
            mostrarMensajeLinea("Error inesperado al leer la entrada: " + e.getMessage());
            reiniciarScanner();
        }
        return entrada;
    }

    /**
     * Intenta reiniciar el scanner si ha ocurrido algún problema.
     */
    private static void reiniciarScanner() {
        try {
            if (scanner != null) {
                scanner.close();
            }
            scanner = new Scanner(System.in);
            scannerCerrado = false;
        } catch (Exception e) {
            scannerCerrado = true;
            System.err.println("Error crítico: No se pudo reiniciar el sistema de entrada.");
        }
    }

    /**
     * Lee una línea de texto ingresada por el usuario y valida que sea un nombre
     * válido.
     * Un nombre válido contiene solo letras y espacios, sin caracteres especiales
     * ni números.
     * Si la entrada no es válida, se muestra un mensaje de error y se solicita una
     * nueva entrada.
     *
     * @return el nombre ingresado por el usuario o un string vacío en caso de error
     *         persistente.
     */
    public static String leerNombres() {
        if (!verificarScanner()) {
            return "";
        }

        int intentos = 0;
        final int MAX_INTENTOS = 5;

        while (intentos < MAX_INTENTOS) {
            try {
                String entrada = scanner.nextLine().trim();
                if (entrada.matches("^[a-zA-Z]+(\\s[a-zA-Z]+)*$")) {
                    return entrada;
                } else {
                    mostrarMensajeLinea("Error: Por favor ingrese un nombre válido (solo letras y espacios).");
                    intentos++;
                }
            } catch (NoSuchElementException e) {
                mostrarMensajeLinea("Error: No hay más líneas disponibles para leer.");
                reiniciarScanner();
                intentos++;
            } catch (IllegalStateException e) {
                mostrarMensajeLinea("Error: El sistema de entrada ha sido cerrado.");
                scannerCerrado = true;
                return "";
            } catch (Exception e) {
                mostrarMensajeLinea("Error inesperado al leer el nombre: " + e.getMessage());
                reiniciarScanner();
                intentos++;
            }
        }

        mostrarMensajeLinea("Se ha alcanzado el límite de intentos fallidos. Continuando con valor predeterminado.");
        return "";
    }

    /**
     * Solicita al usuario la entrada de un número entero y lo devuelve.
     * El método repite la solicitud mientras la entrada no sea un entero válido,
     * mostrando mensajes de error.
     *
     * @return el número entero validado ingresado por el usuario o 0 si hay un
     *         error persistente.
     */
    public static int leerEntero() {
        if (!verificarScanner()) {
            return 0;
        }

        int numero = 0;
        boolean entradaValida = false;
        int intentos = 0;
        final int MAX_INTENTOS = 5;

        do {
            try {
                numero = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                mostrarMensajeLinea("Error: Por favor ingrese un número entero válido.");
                scanner.nextLine();
                intentos++;
            } catch (NoSuchElementException e) {
                mostrarMensajeLinea("Error: No hay más líneas disponibles para leer.");
                reiniciarScanner();
                intentos++;
            } catch (IllegalStateException e) {
                mostrarMensajeLinea("Error: El sistema de entrada ha sido cerrado.");
                scannerCerrado = true;
                return 0;
            } catch (Exception e) {
                mostrarMensajeLinea("Error inesperado al leer el entero: " + e.getMessage());
                reiniciarScanner();
                intentos++;
            }

            if (intentos >= MAX_INTENTOS && !entradaValida) {
                mostrarMensajeLinea("Se ha alcanzado el límite de intentos fallidos. Usando valor predeterminado 0.");
                return 0;
            }
        } while (!entradaValida);

        try {
            scanner.nextLine();
        } catch (Exception e) {
            reiniciarScanner();
        }

        return numero;
    }

    /**
     * Solicita al usuario un número entero dentro de un rango específico.
     * Repite la solicitud hasta que se ingrese un valor dentro del rango.
     *
     * @param mensaje El mensaje a mostrar al solicitar el valor.
     * @param minimo  El valor mínimo aceptado (inclusive).
     * @param maximo  El valor máximo aceptado (inclusive).
     * @return Un número entero dentro del rango especificado o el valor mínimo en
     *         caso de error persistente.
     * @throws IllegalArgumentException Si el mínimo es mayor que el máximo.
     */
    public static int leerEnteroEnRango(String mensaje, int minimo, int maximo) {
        if (minimo > maximo) {
            throw new IllegalArgumentException("El valor mínimo no puede ser mayor que el máximo");
        }

        if (!verificarScanner()) {
            return minimo;
        }

        int numero;
        int intentos = 0;
        final int MAX_INTENTOS = 5;

        do {
            mostrarMensaje(mensaje);
            numero = leerEntero();
            if (numero < minimo || numero > maximo) {
                mostrarMensajeLinea("Error: El número debe estar entre " + minimo + " y " + maximo);
                intentos++;
            }

            if (intentos >= MAX_INTENTOS) {
                mostrarMensajeLinea(
                        "Se ha alcanzado el límite de intentos fallidos. Usando valor predeterminado " + minimo);
                return minimo;
            }
        } while (numero < minimo || numero > maximo);

        return numero;
    }

    /**
     * Solicita al usuario una opción de un conjunto de valores permitidos.
     *
     * @param mensaje         El mensaje a mostrar al solicitar la entrada.
     * @param opcionesValidas Array de strings con las opciones válidas.
     * @return La opción seleccionada (en minúsculas) o cadena vacía en caso de
     *         error.
     * @throws IllegalArgumentException Si el array de opciones es nulo o está
     *                                  vacío.
     */
    public static String leerOpcion(String mensaje, String[] opcionesValidas) {
        if (opcionesValidas == null || opcionesValidas.length == 0) {
            throw new IllegalArgumentException("Las opciones válidas no pueden ser nulas o vacías");
        }

        if (!verificarScanner()) {
            return "";
        }

        String opcion;
        boolean opcionValida;
        int intentos = 0;
        final int MAX_INTENTOS = 5;

        do {
            mostrarMensaje(mensaje);
            opcion = leerCadena().toLowerCase();
            opcionValida = false;

            for (String op : opcionesValidas) {
                if (op != null && op.toLowerCase().equals(opcion)) {
                    opcionValida = true;
                    break;
                }
            }

            if (!opcionValida) {
                mostrarMensajeLinea(
                        "Error: Opción no válida. Las opciones disponibles son: " + String.join(", ", opcionesValidas));
                intentos++;
            }

            if (intentos >= MAX_INTENTOS) {
                mostrarMensajeLinea(
                        "Se ha alcanzado el límite de intentos fallidos. Usando la primera opción disponible.");
                return opcionesValidas[0].toLowerCase();
            }
        } while (!opcionValida);

        return opcion;
    }

    /**
     * Cierra el recurso Scanner utilizado para leer la entrada de la consola.
     * Una vez cerrado, los métodos de lectura retornarán valores predeterminados.
     */
    public static void cerrarScanner() {
        if (scanner != null && !scannerCerrado) {
            try {
                scanner.close();
                scannerCerrado = true;
            } catch (Exception e) {
                System.err.println("Error al cerrar el scanner: " + e.getMessage());
            }
        }
    }

    /**
     * Limpia la pantalla de la consola usando secuencias ANSI.
     * Funciona en la mayoría de terminales (Linux, macOS y algunas de Windows).
     * Da la sensación de "borrar" la salida previa.
     */
    public static void limpiarPantalla() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    /**
     * Solicita un valor booleano al usuario hasta que se ingrese "v" o "f".
     * Maneja adecuadamente las excepciones que puedan surgir durante la lectura.
     *
     * @return Valor booleano ingresado (true para "v", false para "f") o false en
     *         caso de error persistente.
     */
    public static Boolean leerBoolean() {
        if (!verificarScanner()) {
            return false;
        }

        int intentos = 0;
        final int MAX_INTENTOS = 5;

        while (intentos < MAX_INTENTOS) {
            try {
                String input = scanner.nextLine().trim().toLowerCase();
                if (input.equalsIgnoreCase("v"))
                    return true;
                if (input.equalsIgnoreCase("f"))
                    return false;

                System.out.println("Error: Debe introducir 'v' o 'f'.");
                intentos++;
            } catch (NoSuchElementException e) {
                mostrarMensajeLinea("Error: No hay más líneas disponibles para leer.");
                reiniciarScanner();
                intentos++;
            } catch (IllegalStateException e) {
                mostrarMensajeLinea("Error: El sistema de entrada ha sido cerrado.");
                scannerCerrado = true;
                return false;
            } catch (Exception e) {
                mostrarMensajeLinea("Error inesperado al leer el valor booleano: " + e.getMessage());
                reiniciarScanner();
                intentos++;
            }
        }

        mostrarMensajeLinea("Se ha alcanzado el límite de intentos fallidos. Usando valor predeterminado 'false'.");
        return false;
    }

    /**
     * Pausa la ejecución del programa hasta que el usuario presione Enter.
     * Maneja adecuadamente las excepciones que puedan surgir durante la lectura.
     */
    public static void pausar() {
        if (!verificarScanner()) {
            mostrarMensajeLinea("Presione Enter para continuar...");
            try {
                while (System.in.read() != '\n') {
                }
                if (System.in.available() > 0) {
                    System.in.skip(System.in.available());
                }
            } catch (Exception e) {
            }
            return;
        }

        mostrarMensajeLinea("Presione Enter para continuar...");
        try {
            scanner.nextLine();
        } catch (NoSuchElementException e) {
            mostrarMensajeLinea("Error: No hay más líneas disponibles para leer.");
            reiniciarScanner();
        } catch (IllegalStateException e) {
            mostrarMensajeLinea("Error: El sistema de entrada ha sido cerrado.");
            scannerCerrado = true;
        } catch (Exception e) {
            mostrarMensajeLinea("Error inesperado al pausar: " + e.getMessage());
            reiniciarScanner();
        }
    }
}


package buscaminas.controlador;

import java.util.Scanner;
import java.util.InputMismatchException;

import buscaminas.vista.VistaConsola;
import buscaminas.excepciones.CoordenadaInvalidaException;

public class EntradaConsola {

    private final Scanner teclado;
    private final VistaConsola vista;

    public EntradaConsola(
            Scanner teclado, VistaConsola vista) {

        this.teclado = teclado;
        this.vista = vista;
    }

    // Leer un numero entero.
    public int leerEntero() {

        while (true) {

            try {

                int numero = teclado.nextInt();

                teclado.nextLine();

                return numero;

            } catch (InputMismatchException e) {

                teclado.nextLine();

                vista.mostrarError(
                        "Debes ingresar un numero entero.");

                vista.solicitarEntrada();
            }
        }
    }

    // Leer una opcion dentro de un rango.
    public int leerOpcion(int minimo, int maximo) {

        while (true) {

            int opcion = leerEntero();

            if (opcion >= minimo && opcion <= maximo) {

                return opcion;
            }

            vista.mostrarAdvertencia(
                    "Opcion fuera del rango permitido.");

            vista.solicitarEntrada();
        }
    }

    // Leer el nombre del jugador.
    public String leerNombre() {

        while (true) {

            vista.mostrarInformacion(
                    "Ingresa tu nombre de operador:");

            vista.solicitarEntrada();

            String nombre = teclado.nextLine().trim();

            if (!nombre.isEmpty()) {

                return nombre;
            }

            vista.mostrarError(
                    "El nombre no puede estar vacio.");
        }
    }

    // Leer una coordenada del tablero.
    public int leerCoordenada(
            String nombre, int limite) {

        while (true) {

            vista.mostrarInformacion(
                    "Ingresa " + nombre
                    + " (1-" + limite + "):");

            vista.solicitarEntrada();

            int valor = leerEntero();

            try {

                return convertirCoordenada(
                        valor, limite);

            } catch (CoordenadaInvalidaException e) {

                vista.mostrarError(e.getMessage());
            }
        }
    }

    // Convertir coordenadas humanas a indices Java.
    public static int convertirCoordenada(
            int valor, int limite)
            throws CoordenadaInvalidaException {

        if (valor < 1 || valor > limite) {

            throw new CoordenadaInvalidaException(
                    "Coordenada fuera del tablero.");
        }

        return valor - 1;
    }

    // Solicitar confirmacion.
    public boolean confirmar(String mensaje) {

        while (true) {

            vista.mostrarAdvertencia(
                    mensaje + " (S/N)");

            vista.solicitarEntrada();

            String respuesta =
                    teclado.nextLine().trim();

            if (respuesta.equalsIgnoreCase("S")) {

                return true;
            }

            if (respuesta.equalsIgnoreCase("N")) {

                return false;
            }

            vista.mostrarError(
                    "Ingresa S para aceptar o N para cancelar.");
        }
    }

    public void esperarEnter() {

        vista.mostrarInformacion(
                "Presiona ENTER para continuar.");

        teclado.nextLine();
    }
}

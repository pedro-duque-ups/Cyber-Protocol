
package buscaminas.vista;

import static buscaminas.vista.ColoresANSI.*;

public class VistaManual {

    public void mostrarManual() {

        mostrarTitulo("MANUAL DEL SISTEMA");

        mostrarSeccion("01. OBJETIVO");

        System.out.println(
                "Recuperar los 90 nodos seguros de la red");

        System.out.println(
                "sin activar ninguno de los 10 virus ocultos.");

        mostrarSeccion("02. EXPLORACION");

        System.out.println(
                "Selecciona una fila y una columna del 1 al 10.");

        System.out.println(
                "El primer nodo explorado siempre sera seguro.");

        System.out.println(
                "Los numeros indican cuantos virus hay cerca.");

        System.out.println(
                "Los nodos vacios expanden la exploracion.");

        mostrarSeccion("03. CORTAFUEGOS");

        System.out.println(
                "Dispones de 10 cortafuegos.");

        System.out.println(
                "Utilizalos para marcar posibles virus.");

        System.out.println(
                "Puedes retirarlos para recuperar su uso.");

        mostrarSeccion("04. ESCANER");

        System.out.println(
                "Dispones de 2 escaneos por operacion.");

        System.out.println(
                "Cada escaneo analiza un sector de 3x3.");

        System.out.println(
                "El escaner indica cuantos virus hay en el sector.");

        System.out.println(
                "Debes explorar un nodo antes de utilizarlo.");

        mostrarSeccion("05. PUNTUACION");

        System.out.println(
                "Cada nodo recuperado: +10 puntos.");

        System.out.println(
                "Victoria completa: +500 puntos adicionales.");

        System.out.println(
                "Puntuacion maxima: 1400 puntos.");

        mostrarSeccion("06. RANGOS");

        mostrarRango("Novato digital", "0 - 199");
        mostrarRango("Operador de red", "200 - 399");
        mostrarRango("Hacker avanzado", "400 - 699");
        mostrarRango("Cyber Elite", "700 - 999");
        mostrarRango("Ghost Protocol", "1000 - 1400");

        mostrarSeccion("07. GUARDADO");

        System.out.println(
                "Puedes guardar tu progreso y continuar despues.");

        System.out.println(
                "El sistema conserva el tablero y las estadisticas.");

        mostrarSeccion("08. VICTORIA Y DERROTA");

        System.out.println(VERDE
                + "VICTORIA: recuperar los 90 nodos seguros."
                + RESET);

        System.out.println(ROJO
                + "DERROTA: activar un virus."
                + RESET);

        System.out.println();

        System.out.println(CIAN
                + "Buena suerte, operador."
                + RESET);
    }

    private void mostrarTitulo(String titulo) {

        System.out.println(VERDE + NEGRITA
                + "\n==============================================");

        System.out.println("           " + titulo);

        System.out.println(
                "=============================================="
                + RESET);
    }

    private void mostrarSeccion(String titulo) {

        System.out.println(CIAN + NEGRITA
                + "\n[" + titulo + "]"
                + RESET);
    }

    private void mostrarRango(
            String rango, String puntos) {

        System.out.println(MORADO + rango + RESET
                + ": " + puntos + " PTS");
    }
}

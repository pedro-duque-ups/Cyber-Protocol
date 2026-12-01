
package buscaminas.vista;

import static buscaminas.vista.ColoresANSI.*;

import buscaminas.modelo.Casilla;
import buscaminas.modelo.CasillaSegura;
import buscaminas.modelo.Partida;
import buscaminas.modelo.Tablero;

public class VistaTablero {

    public void mostrarTablero(Partida partida) {

        Tablero tablero = partida.getTablero();

        System.out.println();

        System.out.println(CIAN + NEGRITA
                + "       MAPA DE LA RED DIGITAL"
                + RESET);

        System.out.print("     ");

        for (int c = 0; c < tablero.getColumnas(); c++) {

            System.out.printf(CIAN + "%2d " + RESET,
                    c + 1);
        }

        System.out.println();

        System.out.println(VERDE
                + "    +------------------------------+"
                + RESET);

        for (int f = 0; f < tablero.getFilas(); f++) {

            System.out.printf(CIAN + "%2d " + RESET,
                    f + 1);

            System.out.print(VERDE + " |" + RESET);

            for (int c = 0;
                    c < tablero.getColumnas(); c++) {

                Casilla casilla = tablero.getCasilla(f, c);

                System.out.print(
                        obtenerSimbolo(
                                casilla,
                                partida.haFinalizado()));
            }

            System.out.println(VERDE + "|" + RESET);
        }

        System.out.println(VERDE
                + "    +------------------------------+"
                + RESET);

        mostrarLeyenda();
    }

    private String obtenerSimbolo(
            Casilla casilla, boolean finalizada) {

        if (finalizada && casilla.esMina()) {

            return ROJO + " V " + RESET;
        }

        if (casilla.isMarcada()) {

            return AMARILLO + " F " + RESET;
        }

        if (!casilla.isDescubierta()) {

            return GRIS + " # " + RESET;
        }

        if (casilla.esMina()) {

            return ROJO + " V " + RESET;
        }

        CasillaSegura segura = (CasillaSegura) casilla;

        int cantidad = segura.getMinasAdyacentes();

        if (cantidad == 0) {

            return VERDE + " . " + RESET;
        }

        return obtenerColorNumero(cantidad)
                + " " + cantidad + " " + RESET;
    }

    private String obtenerColorNumero(int cantidad) {

        switch (cantidad) {

            case 1:
                return CIAN;

            case 2:
                return VERDE;

            case 3:
                return AMARILLO;

            case 4:
                return MORADO;

            default:
                return ROJO;
        }
    }

    public void mostrarEstadisticas(Partida partida) {

        System.out.println();

        System.out.println(CIAN + NEGRITA
                + "       ESTADO DE LA OPERACION"
                + RESET);

        System.out.println(VERDE
                + "----------------------------------------------"
                + RESET);

        System.out.println("Operador     : "
                + CIAN + partida.getJugador() + RESET);

        System.out.println("Puntuacion   : "
                + VERDE
                + partida.getPuntuacion().getPuntos()
                + " PTS" + RESET);

        System.out.println("Rango        : "
                + MORADO
                + partida.getPuntuacion().getRango()
                + RESET);

        System.out.println("Tiempo       : "
                + CIAN
                + partida.getCronometro()
                    .getTiempoFormateado()
                + RESET);

        System.out.println("Cortafuegos  : "
                + AMARILLO
                + partida.getCortafuegos().getDisponibles()
                + "/10" + RESET);

        System.out.println("Escaneos     : "
                + CIAN
                + partida.getEscaner().getUsosRestantes()
                + "/2" + RESET);

        System.out.println("Virus totales: "
                + ROJO
                + partida.getTablero().getCantidadMinas()
                + RESET);

        mostrarProgreso(partida);
    }

    public void mostrarProgreso(Partida partida) {

        Tablero tablero = partida.getTablero();

        int recuperados = tablero.getCasillasDescubiertas();

        int total = tablero.getFilas()
                * tablero.getColumnas()
                - tablero.getCantidadMinas();

        int porcentaje = recuperados * 100 / total;

        int bloques = porcentaje / 5;

        String barra = VERDE + "=".repeat(bloques)
                + GRIS + "-".repeat(20 - bloques)
                + RESET;

        System.out.println();

        System.out.println("Recuperacion de la red: "
                + recuperados + "/" + total);

        System.out.println("[" + barra + "] "
                + porcentaje + "%");
    }

    public void mostrarLeyenda() {

        System.out.println();

        System.out.println(
                GRIS + "# Oculto   " + RESET
                + VERDE + ". Seguro   " + RESET
                + AMARILLO + "F Cortafuegos   " + RESET
                + ROJO + "V Virus" + RESET);

        System.out.println(CIAN
                + "Numeros: cantidad de virus cercanos."
                + RESET);
    }

    public void mostrarPartida(Partida partida) {

        mostrarEstadisticas(partida);

        mostrarTablero(partida);
    }
}


package buscaminas.vista;

import static buscaminas.vista.ColoresANSI.*;

import java.time.format.DateTimeFormatter;
import java.util.List;

import buscaminas.modelo.Historial;
import buscaminas.modelo.Partida;
import buscaminas.modelo.RegistroPartida;

public class VistaResultados {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void mostrarResultado(Partida partida) {

        if (partida.getTablero().hayVictoria()) {

            mostrarVictoria();

        } else if (partida.getTablero().hayDerrota()) {

            mostrarDerrota();

        } else {

            return;
        }

        System.out.println("Operador: "
                + partida.getJugador());

        System.out.println("Puntuacion final: "
                + partida.getPuntuacion().getPuntos()
                + " PTS");

        System.out.println("Rango obtenido: "
                + MORADO
                + partida.getPuntuacion().getRango()
                + RESET);

        System.out.println("Tiempo total: "
                + partida.getCronometro()
                    .getTiempoFormateado());

        System.out.println("Nodos recuperados: "
                + partida.getTablero()
                    .getCasillasDescubiertas()
                + "/90");
    }

    private void mostrarVictoria() {

        System.out.println(VERDE + NEGRITA);

        System.out.println(
                "==============================================");

        System.out.println(
                "           MISSION COMPLETE");

        System.out.println(
                "         OPERACION EXITOSA");

        System.out.println(
                "==============================================");

        System.out.println(
                "[OK] Red digital recuperada.");

        System.out.println(
                "[OK] Amenazas contenidas.");

        System.out.println(
                "[BONUS] +500 puntos de victoria.");

        System.out.println(RESET);
    }

    private void mostrarDerrota() {

        System.out.println(ROJO + NEGRITA);

        System.out.println(
                "==============================================");

        System.out.println(
                "             SYSTEM FAILURE");

        System.out.println(
                "          OPERACION FALLIDA");

        System.out.println(
                "==============================================");

        System.out.println(
                "[ERROR] Virus activado.");

        System.out.println(
                "[ERROR] Seguridad comprometida.");

        System.out.println(
                "[ALERTA] Conexion interrumpida.");

        System.out.println(RESET);
    }

    public void mostrarRanking(Historial historial) {

        System.out.println(CIAN + NEGRITA
                + "\n===== RANKING DE OPERADORES ====="
                + RESET);

        mostrarRegistros(historial.getRanking());
    }

    public void mostrarHistorial(Historial historial) {

        System.out.println(CIAN + NEGRITA
                + "\n===== HISTORIAL DE OPERACIONES ====="
                + RESET);

        mostrarRegistros(historial.getRegistros());
    }

    private void mostrarRegistros(
            List<RegistroPartida> registros) {

        if (registros.isEmpty()) {

            System.out.println(AMARILLO
                    + "[INFO] No existen operaciones registradas."
                    + RESET);

            return;
        }

        int posicion = 1;

        for (RegistroPartida registro : registros) {

            System.out.println(VERDE
                    + "----------------------------------------------"
                    + RESET);

            System.out.printf("[%02d] Operador: %s%n",
                    posicion, registro.getJugador());

            System.out.println("Puntuacion: "
                    + registro.getPuntos() + " PTS");

            System.out.println("Rango: "
                    + MORADO + registro.getRango()
                    + RESET);

            System.out.println("Tiempo: "
                    + registro.getTiempoFormateado());

            String color = registro.isVictoria()
                    ? VERDE : ROJO;

            System.out.println("Resultado: "
                    + color + registro.getResultado()
                    + RESET);

            System.out.println("Fecha: "
                    + registro.getFecha()
                        .format(FORMATO_FECHA));

            posicion++;
        }

        System.out.println(VERDE
                + "----------------------------------------------"
                + RESET);

        System.out.println("Total de operaciones: "
                + registros.size());
    }
}

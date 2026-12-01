
package buscaminas.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Historial implements Serializable {

    private static final long serialVersionUID = 1L;

    private final List<RegistroPartida> registros =
            new ArrayList<>();

    public void registrar(Partida partida) {

        RegistroPartida registro =
                new RegistroPartida(partida);

        if (!existeRegistro(partida)) {

            registros.add(registro);
        }
    }

    public boolean existeRegistro(Partida partida) {

        if (partida == null || partida.getId() == null) {

            return false;
        }

        for (RegistroPartida registro : registros) {

            if (partida.getId().equals(
                    registro.getIdPartida())) {

                return true;
            }
        }

        return false;
    }

    public List<RegistroPartida> getRegistros() {

        return new ArrayList<>(registros);
    }

    public List<RegistroPartida> getRanking() {

        List<RegistroPartida> ranking =
                new ArrayList<>(registros);

        ranking.sort(
                Comparator.comparingInt(
                        RegistroPartida::getPuntos)
                        .reversed()
                        .thenComparingLong(
                                RegistroPartida::getSegundos)
                        .thenComparing(
                                RegistroPartida::getFecha));

        return ranking;
    }

    public int getCantidad() {

        return registros.size();
    }

    public boolean estaVacio() {

        return registros.isEmpty();
    }

    public void limpiar() {

        registros.clear();
    }
}

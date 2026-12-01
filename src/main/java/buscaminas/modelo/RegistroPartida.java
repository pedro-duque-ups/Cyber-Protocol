
package buscaminas.modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public class RegistroPartida implements Serializable {

    private static final long serialVersionUID = 1L;

    private final UUID idPartida;
    private final String jugador;
    private final int puntos;
    private final String rango;
    private final long segundos;
    private final boolean victoria;
    private final LocalDateTime fecha;

    public RegistroPartida(Partida partida) {

        if (partida == null) {
            throw new IllegalArgumentException(
                    "La partida no puede ser nula.");
        }

        if (!partida.haFinalizado()) {
            throw new IllegalArgumentException(
                    "La partida debe estar finalizada.");
        }

        this.idPartida = partida.getId();

        this.jugador = partida.getJugador();

        this.puntos = partida.getPuntuacion()
                .getPuntos();

        this.rango = partida.getPuntuacion()
                .getRango();

        this.segundos = partida.getCronometro()
                .getSegundos();

        this.victoria = partida.getTablero()
                .hayVictoria();

        this.fecha = LocalDateTime.now();
    }

    public UUID getIdPartida() {
        return idPartida;
    }

    public String getJugador() {
        return jugador;
    }

    public int getPuntos() {
        return puntos;
    }

    public String getRango() {
        return rango;
    }

    public long getSegundos() {
        return segundos;
    }

    public boolean isVictoria() {
        return victoria;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getTiempoFormateado() {
        return Cronometro.formatearTiempo(segundos);
    }

    public String getResultado() {
        return victoria ? "VICTORIA" : "DERROTA";
    }
}

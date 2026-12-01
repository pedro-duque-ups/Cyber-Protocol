
package buscaminas.modelo;

import java.io.Serializable;

public class Cronometro implements Serializable {

    private static final long serialVersionUID = 1L;

    private long tiempoInicio;
    private long tiempoAcumulado;
    private boolean activo;

    public Cronometro() {

        tiempoInicio = 0;
        tiempoAcumulado = 0;
        activo = false;
    }

    // Iniciar o reanudar el cronometro.
    public void iniciar() {

        if (!activo) {

            tiempoInicio = System.nanoTime();
            activo = true;
        }
    }

    // Detener y conservar el tiempo acumulado.
    public void detener() {

        if (activo) {

            tiempoAcumulado +=
                    System.nanoTime() - tiempoInicio;

            tiempoInicio = 0;
            activo = false;
        }
    }

    // Reiniciar el cronometro.
    public void reiniciar() {

        tiempoInicio = 0;
        tiempoAcumulado = 0;
        activo = false;
    }

    // Obtener el tiempo total en segundos.
    public long getSegundos() {

        long tiempoTotal = tiempoAcumulado;

        if (activo) {

            tiempoTotal +=
                    System.nanoTime() - tiempoInicio;
        }

        return tiempoTotal / 1_000_000_000L;
    }

    // Convertir segundos al formato HH:MM:SS.
    public static String formatearTiempo(long segundos) {

        long horas = segundos / 3600;
        long minutos = (segundos % 3600) / 60;
        long segundosRestantes = segundos % 60;

        return String.format("%02d:%02d:%02d",
                horas, minutos, segundosRestantes);
    }

    public String getTiempoFormateado() {

        return formatearTiempo(getSegundos());
    }

    public boolean isActivo() {
        return activo;
    }
}

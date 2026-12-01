
package buscaminas.controlador;

import java.io.IOException;
import java.util.Scanner;

import buscaminas.modelo.Historial;
import buscaminas.modelo.Partida;

import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.EscanerAgotadoException;

import buscaminas.persistencia.RepositorioPartida;
import buscaminas.persistencia.RepositorioHistorial;

import buscaminas.vista.VistaConsola;
import buscaminas.vista.VistaTablero;
import buscaminas.vista.VistaResultados;
import buscaminas.vista.VistaManual;

public class ControladorJuego {

    private final VistaConsola vista;
    private final VistaTablero vistaTablero;
    private final VistaResultados vistaResultados;
    private final VistaManual vistaManual;

    private final EntradaConsola entrada;

    private final RepositorioPartida repositorioPartida;
    private final RepositorioHistorial repositorioHistorial;

    private Historial historial;
    private Partida partida;

    public ControladorJuego(
            Scanner teclado,
            RepositorioPartida repositorioPartida,
            RepositorioHistorial repositorioHistorial) {

        this.repositorioPartida = repositorioPartida;
        this.repositorioHistorial = repositorioHistorial;

        vista = new VistaConsola();
        vistaTablero = new VistaTablero();
        vistaResultados = new VistaResultados();
        vistaManual = new VistaManual();

        entrada = new EntradaConsola(teclado, vista);

        historial = new Historial();
    }

    // Iniciar el programa.
    public void iniciar() {

        vista.mostrarBienvenida();

        cargarHistorial();

        boolean ejecutando = true;

        while (ejecutando) {

            vista.mostrarMenuPrincipal();

            int opcion = entrada.leerOpcion(1, 6);

            switch (opcion) {

                case 1:
                    nuevaPartida();
                    break;

                case 2:
                    continuarPartida();
                    break;

                case 3:
                    vistaResultados.mostrarRanking(historial);
                    entrada.esperarEnter();
                    break;

                case 4:
                    vistaResultados.mostrarHistorial(historial);
                    entrada.esperarEnter();
                    break;

                case 5:
                    vistaManual.mostrarManual();
                    entrada.esperarEnter();
                    break;

                case 6:
                    ejecutando = false;
                    break;
            }
        }

        vista.mostrarDespedida();
    }

    // Crear una nueva partida.
    private void nuevaPartida() {

        if (repositorioPartida.existePartida()) {

            boolean confirmar = entrada.confirmar(
                    "Existe una partida guardada. "
                    + "Deseas reemplazarla?");

            if (!confirmar) {
                return;
            }

            try {

                repositorioPartida.eliminar();

            } catch (IOException e) {

                vista.mostrarError(
                        "No se pudo eliminar la partida anterior.");

                return;
            }
        }

        String jugador = entrada.leerNombre();

        partida = new Partida(jugador);

        vista.mostrarExito(
                "Operador identificado: " + jugador);

        vista.mostrarInformacion(
                "Nueva operacion iniciada.");

        ejecutarPartida();
    }

    // Recuperar una partida guardada.
    private void continuarPartida() {

        if (!repositorioPartida.existePartida()) {

            vista.mostrarAdvertencia(
                    "No existe una partida guardada.");

            return;
        }

        try {

            partida = repositorioPartida.cargar();

            partida.reanudar();

            vista.mostrarExito(
                    "Operacion recuperada correctamente.");

            ejecutarPartida();

        } catch (IOException | ClassNotFoundException e) {

            vista.mostrarError(
                    "No se pudo recuperar la partida.");

            vista.mostrarError(e.getMessage());
        }
    }

    // Ejecutar el menu de operaciones.
    private void ejecutarPartida() {

        boolean continuar = true;

        while (continuar && !partida.haFinalizado()) {

            vistaTablero.mostrarPartida(partida);

            vista.mostrarMenuPartida();

            int opcion = entrada.leerOpcion(1, 6);

            try {

                switch (opcion) {

                    case 1:
                        explorarNodo();
                        break;

                    case 2:
                        marcarNodo();
                        break;

                    case 3:
                        escanearSector();
                        break;

                    case 4:
                        guardarPartida();
                        break;

                    case 5:

                        if (guardarPartida()) {

                            partida.pausar();

                            continuar = false;
                        }

                        break;

                    case 6:

                        if (abandonarPartida()) {

                            continuar = false;
                        }

                        break;
                }

            } catch (CasillaYaDescubiertaException
                    | CasillaMarcadaException
                    | EscanerAgotadoException e) {

                vista.mostrarAdvertencia(e.getMessage());

            } catch (ArrayIndexOutOfBoundsException e) {

                vista.mostrarError(
                        "Coordenadas fuera del tablero.");

            } catch (IllegalStateException e) {

                vista.mostrarAdvertencia(e.getMessage());
            }
        }

        if (partida.haFinalizado()) {

            finalizarPartida();
        }
    }

    // Explorar una casilla.
    private void explorarNodo()
            throws CasillaYaDescubiertaException,
                   CasillaMarcadaException {

        int fila = leerFila();
        int columna = leerColumna();

        int anteriores =
                partida.getTablero()
                    .getCasillasDescubiertas();

        partida.explorar(fila, columna);

        int recuperados =
                partida.getTablero()
                    .getCasillasDescubiertas()
                - anteriores;

        if (!partida.getTablero().hayDerrota()) {

            vista.mostrarExito(
                    recuperados + " nodo(s) recuperado(s).");

            vista.mostrarExito(
                    "+" + (recuperados * 10) + " puntos.");
        }
    }

    // Colocar o retirar un cortafuegos.
    private void marcarNodo()
            throws CasillaYaDescubiertaException {

        int fila = leerFila();
        int columna = leerColumna();

        partida.marcar(fila, columna);

        boolean marcada = partida.getTablero()
                .getCasilla(fila, columna)
                .isMarcada();

        if (marcada) {

            vista.mostrarExito(
                    "Cortafuegos desplegado.");

        } else {

            vista.mostrarExito(
                    "Cortafuegos retirado.");
        }
    }

    // Escanear un sector de la red.
    private void escanearSector()
            throws EscanerAgotadoException {

        int fila = leerFila();
        int columna = leerColumna();

        int amenazas = partida.escanear(fila, columna);

        vista.mostrarInformacion(
                "Escaneo completado.");

        vista.mostrarAdvertencia(
                "Virus detectados en el sector: "
                + amenazas);

        vista.mostrarInformacion(
                "Escaneos restantes: "
                + partida.getEscaner().getUsosRestantes());
    }

    // Guardar el progreso.
    private boolean guardarPartida() {

        try {

            repositorioPartida.guardar(partida);

            vista.mostrarExito(
                    "Operacion guardada correctamente.");

            return true;

        } catch (IOException e) {

            vista.mostrarError(
                    "No se pudo guardar la operacion.");

            vista.mostrarError(e.getMessage());

            return false;
        }
    }

    // Abandonar la operacion actual.
    private boolean abandonarPartida() {

        boolean confirmar = entrada.confirmar(
                "Deseas abandonar la operacion "
                + "y eliminar el progreso guardado?");

        if (!confirmar) {

            return false;
        }

        try {

            repositorioPartida.eliminar();

            partida.pausar();

            vista.mostrarAdvertencia(
                    "Operacion abandonada.");

            return true;

        } catch (IOException e) {

            vista.mostrarError(
                    "No se pudo eliminar el progreso.");

            return false;
        }
    }

    // Procesar victoria o derrota.
    private void finalizarPartida() {

        partida.pausar();

        vistaTablero.mostrarPartida(partida);

        vistaResultados.mostrarResultado(partida);

        historial.registrar(partida);

        try {

            repositorioHistorial.guardar(historial);

            repositorioPartida.eliminar();

            vista.mostrarExito(
                    "Resultado registrado en el historial.");

        } catch (IOException e) {

            vista.mostrarError(
                    "Error al almacenar el resultado.");

            vista.mostrarError(e.getMessage());
        }

        entrada.esperarEnter();
    }

    // Recuperar el historial al iniciar.
    private void cargarHistorial() {

        try {

            historial = repositorioHistorial.cargar();

            vista.mostrarExito(
                    "Historial de operaciones cargado.");

        } catch (IOException | ClassNotFoundException e) {

            vista.mostrarError(
                    "No se pudo cargar el historial.");

            historial = new Historial();
        }
    }

    // Lectura reutilizable de coordenadas.
    private int leerFila() {

        return entrada.leerCoordenada(
                "fila",
                partida.getTablero().getFilas());
    }

    private int leerColumna() {

        return entrada.leerCoordenada(
                "columna",
                partida.getTablero().getColumnas());
    }
}

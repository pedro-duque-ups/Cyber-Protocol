
package buscaminas;

import java.nio.file.Path;
import java.util.Scanner;
import java.util.NoSuchElementException;

import buscaminas.controlador.ControladorJuego;

import buscaminas.persistencia.RepositorioPartida;
import buscaminas.persistencia.RepositorioPartidaBinario;
import buscaminas.persistencia.RepositorioHistorial;
import buscaminas.persistencia.RepositorioHistorialBinario;

public class Main {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {

            RepositorioPartida repositorioPartida =
                    new RepositorioPartidaBinario(
                            Path.of("datos", "cyber_protocol.dat"));

            RepositorioHistorial repositorioHistorial =
                    new RepositorioHistorialBinario(
                            Path.of("datos", "historial.dat"));

            ControladorJuego controlador =
                    new ControladorJuego(
                            teclado,
                            repositorioPartida,
                            repositorioHistorial);

            controlador.iniciar();

        } catch (NoSuchElementException e) {

            System.out.println(
                    "\n[ALERTA] Entrada de consola interrumpida.");

            System.out.println(
                    "[INFO] Sistema desconectado.");
        }
    }
}

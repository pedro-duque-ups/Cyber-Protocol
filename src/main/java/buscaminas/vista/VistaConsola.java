
package buscaminas.vista;

import static buscaminas.vista.ColoresANSI.*;

public class VistaConsola {

    public void mostrarBienvenida() {

        System.out.println(VERDE + NEGRITA);

        System.out.println(
                "==============================================");

        System.out.println(
                "           C Y B E R   P R O T O C O L");

        System.out.println(
                "       DIGITAL THREAT CONTAINMENT SYSTEM");

        System.out.println(
                "==============================================");

        System.out.println(RESET);

        mostrarExito("Sistema inicializado.");
        mostrarExito("Protocolos de seguridad cargados.");

        System.out.println(CIAN
                + "[INFO] Esperando instrucciones..."
                + RESET);
    }

    public void mostrarMenuPrincipal() {

        mostrarSeparador();

        System.out.println(CIAN + NEGRITA
                + "           MENU PRINCIPAL"
                + RESET);

        mostrarSeparador();

        mostrarOpcion(1, "Iniciar nueva operacion");
        mostrarOpcion(2, "Continuar operacion");
        mostrarOpcion(3, "Ranking de operadores");
        mostrarOpcion(4, "Historial de operaciones");
        mostrarOpcion(5, "Manual del sistema");
        mostrarOpcion(6, "Desconectar del sistema");

        mostrarSeparador();

        solicitarEntrada();
    }

    public void mostrarMenuPartida() {

        mostrarSeparador();

        System.out.println(CIAN + NEGRITA
                + "          PANEL DE OPERACIONES"
                + RESET);

        mostrarOpcion(1, "Explorar nodo");
        mostrarOpcion(2, "Colocar o retirar cortafuegos");
        mostrarOpcion(3, "Escanear sector");
        mostrarOpcion(4, "Guardar partida");
        mostrarOpcion(5, "Guardar y salir al menu");
        mostrarOpcion(6, "Abandonar operacion");

        mostrarSeparador();

        solicitarEntrada();
    }

    private void mostrarOpcion(
            int numero, String descripcion) {

        System.out.printf(
                VERDE + "[%02d] " + RESET
                + BLANCO + "%s%n" + RESET,
                numero, descripcion);
    }

    public void mostrarSeparador() {

        System.out.println(VERDE
                + "----------------------------------------------"
                + RESET);
    }

    public void mostrarExito(String mensaje) {

        System.out.println(VERDE
                + "[OK] " + mensaje + RESET);
    }

    public void mostrarError(String mensaje) {

        System.out.println(ROJO
                + "[ERROR] " + mensaje + RESET);
    }

    public void mostrarAdvertencia(String mensaje) {

        System.out.println(AMARILLO
                + "[ALERTA] " + mensaje + RESET);
    }

    public void mostrarInformacion(String mensaje) {

        System.out.println(CIAN
                + "[INFO] " + mensaje + RESET);
    }

    public void solicitarEntrada() {

        System.out.print(VERDE
                + "root@cyber-protocol:~$ "
                + RESET);
    }

    public void mostrarDespedida() {

        mostrarSeparador();

        mostrarInformacion("Cerrando conexiones...");
        mostrarExito("Sistema desconectado.");

        System.out.println(VERDE + NEGRITA
                + "HASTA LA PROXIMA, OPERADOR."
                + RESET);
    }
}

/* CC2008 – Introducción a la Programación Orientada a Objetos 
Semestre II, 2025 Autor: Juan Jose Herrarte 
Descripción: juego de memoria
Fechas: Creación 2025-09-05 | Última modificación 2025-09-05 */
import java.util.Scanner;

public class Principal {

    // Solo Scanner e impresiones aqui (I/O en Main)
    private Scanner scanner = new Scanner(System.in);
    private boolean enEjecucion = true;

    public static void main(String[] args) {
        // Crear y ejecutar menu
        Principal app = new Principal();
        app.loopMenu();
    }

    // Ciclo de menu sin while(true)
    private void loopMenu() {
        int opcion = 0;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            if (opcion == 1) {
                ejecutarPartida();
            } else if (opcion == 2) {
                System.out.println("Hasta pronto.");
                enEjecucion = false;
            } else {
                System.out.println("Opcion invalida.");
            }
        } while (enEjecucion);
    }

    // Menu simple
    private void mostrarMenu() {
        System.out.println("==== Juego de Memoria ====");
        System.out.println("1) Nueva partida");
        System.out.println("2) Salir");
        System.out.print("Elige una opcion: ");
    }

    private int leerOpcion() {
        String linea = scanner.nextLine();
        try {
            return Integer.parseInt(linea.trim());
        } catch (Exception ex) {
            return -1;
        }
    }

    // Flujo de una partida
    private void ejecutarPartida() {
        System.out.print("Nombre del Jugador 1: ");
        String j1 = scanner.nextLine().trim();
        if (j1.isEmpty()) j1 = "Jugador 1";

        System.out.print("Nombre del Jugador 2: ");
        String j2 = scanner.nextLine().trim();
        if (j2.isEmpty()) j2 = "Jugador 2";

        int filas = 0, columnas = 0;
        int[] tam = solicitarTamanoTablero();
        filas = tam[0];
        columnas = tam[1];

        Partida partida = new Partida();
        try {
            partida.iniciar(filas, columnas, j1, j2);
        } catch (IllegalArgumentException ex) {
            System.out.println("No se pudo crear el tablero: " + ex.getMessage());
            return;
        }

        // Bucle de turnos hasta terminar
        while (!partida.hayFin()) {
            System.out.println();
            System.out.println(partida.estadoTurnoComoString());
            System.out.println(partida.marcadorComoString());
            System.out.println(partida.getTablero().render());

            // Leer dos posiciones validas
            int[] pos1 = leerPosicion(filas, columnas, "Primera casilla");
            String r1 = partida.seleccionar(pos1[0], pos1[1]);
            System.out.println(r1);
            if (r1.startsWith("Posicion") || r1.startsWith("No puedes") || r1.startsWith("Esa casilla")) {
                // Si fue invalida, seguir al siguiente ciclo sin contar como seleccion
                continue;
            }
            System.out.println(partida.getTablero().render());

            int[] pos2 = leerPosicion(filas, columnas, "Segunda casilla");
            String r2 = partida.seleccionar(pos2[0], pos2[1]);
            System.out.println(r2);
            if (r2.startsWith("Posicion") || r2.startsWith("No puedes") || r2.startsWith("Esa casilla")) {
                // Si segunda fue invalida, ocultar la primera para no dejarla abierta
                // y reiniciar el intento de turno completo
                // (simplificacion: resolvemos como si no hubieran dos selecciones validas)
                partida.getTablero().ocultar(pos1[0], pos1[1]);
                continue;
            }

            // Resolver el turno y mostrar resultado
            System.out.println(partida.getTablero().render());
            String resultado = partida.resolverTurno();
            System.out.println(resultado);
        }

        // Fin de partida
        System.out.println();
        System.out.println("=== Fin de la partida ===");
        System.out.println(partida.getTablero().render());
        System.out.println(partida.marcadorComoString());
        String g = partida.ganador();
        if ("Empate".equals(g)) {
            System.out.println("Resultado: Empate");
        } else {
            System.out.println("Ganador: " + g);
        }
        System.out.println();
    }

    // Pedir tamaño con validaciones basicas
    private int[] solicitarTamanoTablero() {
        int f = 0, c = 0;
        boolean ok = false;
        do {
            System.out.print("Filas (2..10): ");
            f = leerEnteroEnRango(2, 10);
            System.out.print("Columnas (2..10): ");
            c = leerEnteroEnRango(2, 10);
            if (((f * c) % 2) == 0) {
                ok = true;
            } else {
                System.out.println("El producto filas*columnas debe ser par. Intenta de nuevo.");
            }
        } while (!ok);
        return new int[] { f, c };
    }

    // Leer entero con limites
    private int leerEnteroEnRango(int min, int max) {
        int valor = min - 1;
        boolean valido = false;
        do {
            String linea = scanner.nextLine();
            try {
                valor = Integer.parseInt(linea.trim());
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.print("Fuera de rango [" + min + "-" + max + "], intenta de nuevo: ");
                }
            } catch (Exception ex) {
                System.out.print("No es un numero valido, intenta de nuevo: ");
            }
        } while (!valido);
        return valor;
    }

    // Leer posicion (1-based al usuario), convertir a 0-based internamente
    private int[] leerPosicion(int filas, int columnas, String etiqueta) {
        System.out.println(etiqueta + " (formato: fila columna).");
        int f = -1, c = -1;
        boolean valido = false;
        do {
            System.out.print("Ingresa fila y columna separadas por espacio: ");
            String linea = scanner.nextLine().trim();
            String[] partes = linea.split("\\s+");
            if (partes.length != 2) {
                System.out.println("Formato invalido. Ejemplo: 2 3");
                continue;
            }
            try {
                f = Integer.parseInt(partes[0]) - 1;
                c = Integer.parseInt(partes[1]) - 1;
                if (f >= 0 && f < filas && c >= 0 && c < columnas) {
                    valido = true;
                } else {
                    System.out.println("Fuera de rango. Intenta de nuevo.");
                }
            } catch (Exception ex) {
                System.out.println("Debes escribir numeros. Intenta de nuevo.");
            }
        } while (!valido);
        return new int[] { f, c };
    }
}

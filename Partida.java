/* CC2008 – Introducción a la Programación Orientada a Objetos 
Semestre II, 2025 Autor: Juan Jose Herrarte 
Descripción: juego de memoria
Fechas: Creación 2025-09-05 | Última modificación 2025-09-05 */
public class Partida {
    // Estado general de la partida
    private Tablero tablero;
    private Jugador[] jugadores;
    private int turnoIndex;

    // Seleccion actual (hasta 2 casillas)
    private int selCount;
    private int f1, c1, f2, c2;

    public Partida() {
        jugadores = new Jugador[2];
        turnoIndex = 0;
        selCount = 0;
    }

    // Crear todo para empezar
    public void iniciar(int filas, int columnas, String nombre1, String nombre2) {
        this.tablero = new Tablero(filas, columnas);
        jugadores[0] = new Jugador(nombre1);
        jugadores[1] = new Jugador(nombre2);
        turnoIndex = 0;
        selCount = 0;
    }

    // Quien juega
    public Jugador jugadorActual() {
        return jugadores[turnoIndex];
    }

    // Intentar seleccionar una casilla (retorna texto de estado)
    public String seleccionar(int f, int c) {
        // Validar basico
        if (!tablero.dentroRango(f, c)) {
            return "Posicion fuera de rango.";
        }
        // Evitar seleccionar dos veces la misma casilla
        if (selCount == 1 && f == f1 && c == c1) {
            return "No puedes elegir la misma casilla dos veces.";
        }
        if (!tablero.revelar(f, c)) {
            return "Esa casilla no se puede revelar (ya esta visible o emparejada).";
        }

        if (selCount == 0) {
            f1 = f; c1 = c; selCount = 1;
            return "Primera casilla revelada.";
        } else {
            f2 = f; c2 = c; selCount = 2;
            return "Segunda casilla revelada.";
        }
    }

    // Resolver cuando hay dos selecciones (retorna texto de resultado)
    public String resolverTurno() {
        if (selCount < 2) {
            return "Aun falta una casilla.";
        }
        Ficha a = tablero.getFicha(f1, c1);
        Ficha b = tablero.getFicha(f2, c2);
        String msg;
        if (a.getSimbolo().equals(b.getSimbolo())) {
            // Es par: sumar punto y fijar
            tablero.marcarPar(f1, c1, f2, c2);
            jugadores[turnoIndex].sumarPar();
            msg = "¡Par encontrado! " + jugadorActual().getNombre() + " mantiene el turno.";
            // Mantiene turno
        } else {
            // No es par: ocultar y cambiar turno
            tablero.ocultar(f1, c1);
            tablero.ocultar(f2, c2);
            turnoIndex = (turnoIndex + 1) % 2;
            msg = "No coinciden. Turno para " + jugadorActual().getNombre() + ".";
        }
        // Limpiar seleccion
        selCount = 0;
        return msg;
    }

    // Ver fin de juego
    public boolean hayFin() {
        return tablero.todasEmparejadas();
    }

    // Ganador simple (o empate)
    public String ganador() {
        int p0 = jugadores[0].getPares();
        int p1 = jugadores[1].getPares();
        if (p0 > p1) return jugadores[0].getNombre();
        if (p1 > p0) return jugadores[1].getNombre();
        return "Empate";
    }

    // Texto marcador
    public String marcadorComoString() {
        return jugadores[0].getNombre() + ": " + jugadores[0].getPares() + "  |  " +
               jugadores[1].getNombre() + ": " + jugadores[1].getPares();
    }

    // Texto del estado de turno
    public String estadoTurnoComoString() {
        return "Turno de: " + jugadorActual().getNombre();
    }

    public Tablero getTablero() {
        return tablero;
    }
}

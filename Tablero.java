/* CC2008 – Introducción a la Programación Orientada a Objetos 
Semestre II, 2025 Autor: Juan Jose Herrarte 
Descripción: juego de memoria
Fechas: Creación 2025-09-05 | Última modificación 2025-09-05 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Tablero {
    // Tamaño del tablero
    private int filas;
    private int columnas;
    // Matriz de fichas (arreglo de objetos)
    private Ficha[][] celdas;

    // Algunos simbolos base (emojis simples). Se usaran solo los necesarios.
    private static final String[] BASE = new String[]{
        "🍎","🍌","🍇","🍓","🍒","🍍","🥝","🍑","🍉","🍋","🥥","🥕","🌽","🍆","🍅",
        "🍈","🥔","🥦","🧀","🥨","🍪","🍩","🍰","🍫","🍭","🍬","🍯","☕","🍵","🥤",
        "🍔","🍟","🌭","🍕","🥪","🥗","🍣","🍤","🍜","🍝"
    };

    public Tablero(int filas, int columnas) {
        // Validar dimensiones simples
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("Tamanos invalidos");
        }
        if (((filas * columnas) % 2) != 0) {
            throw new IllegalArgumentException("El numero de celdas debe ser par");
        }
        this.filas = filas;
        this.columnas = columnas;
        this.celdas = new Ficha[filas][columnas];
        inicializar();
    }

    // Crea pares y los mezcla en el tablero
    private void inicializar() {
        int total = filas * columnas;
        int pares = total / 2;

        // Construir la lista de simbolos repetidos dos veces
        List<String> pool = new ArrayList<>();
        for (int i = 0; i < pares; i++) {
            String simbolo;
            if (i < BASE.length) {
                simbolo = BASE[i];
            } else {
                // Si faltan, usar letras A, B, C...
                char letra = (char) ('A' + (i - BASE.length) % 26);
                simbolo = String.valueOf(letra);
            }
            pool.add(simbolo);
            pool.add(simbolo);
        }

        // Mezclar el pool
        Collections.shuffle(pool, new Random());

        // Llenar la matriz en orden
        int idx = 0;
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                celdas[f][c] = new Ficha(pool.get(idx));
                idx++;
            }
        }
    }

    // Validar limites de la matriz
    public boolean dentroRango(int f, int c) {
        return f >= 0 && f < filas && c >= 0 && c < columnas;
    }

    // Obtener una ficha
    public Ficha getFicha(int f, int c) {
        if (!dentroRango(f, c)) return null;
        return celdas[f][c];
    }

    // Revelar una ficha si es valido
    public boolean revelar(int f, int c) {
        if (!dentroRango(f, c)) return false;
        Ficha x = celdas[f][c];
        if (x.esEmparejada() || x.esRevelada()) return false;
        x.revelar();
        return true;
    }

    // Ocultar una ficha si no fue par
    public void ocultar(int f, int c) {
        if (dentroRango(f, c)) {
            celdas[f][c].ocultar();
        }
    }

    // Ver si ya no quedan fichas pendientes
    public boolean todasEmparejadas() {
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (!celdas[f][c].esEmparejada()) return false;
            }
        }
        return true;
    }

    // Marcar un par como emparejado
    public void marcarPar(int f1, int c1, int f2, int c2) {
        celdas[f1][c1].marcarEmparejada();
        celdas[f2][c2].marcarEmparejada();
    }

    // Render del tablero para imprimir en consola (string)
    public String render() {
        StringBuilder sb = new StringBuilder();
        // Numeros de columna (1-based)
        sb.append("    ");
        for (int c = 0; c < columnas; c++) {
            if (c + 1 < 10) sb.append(" ").append(c + 1).append("  ");
            else sb.append(c + 1).append("  ");
        }
        sb.append("\n");

        // Separador
        sb.append("   ");
        for (int c = 0; c < columnas; c++) {
            sb.append("---");
        }
        sb.append("-\n");

        // Filas
        for (int f = 0; f < filas; f++) {
            // Numero de fila (1-based)
            if (f + 1 < 10) sb.append(" ").append(f + 1).append("| ");
            else sb.append(f + 1).append("| ");
            for (int c = 0; c < columnas; c++) {
                Ficha x = celdas[f][c];
                if (x.esRevelada() || x.esEmparejada()) {
                    // Mostrar simbolo si esta visible o fija
                    String s = x.getSimbolo();
                    sb.append(s).append(" ");
                } else {
                    // Oculto
                    sb.append("## ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
}

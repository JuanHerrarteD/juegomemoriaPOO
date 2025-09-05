/* CC2008 – Introducción a la Programación Orientada a Objetos 
Semestre II, 2025 Autor: Juan Jose Herrarte 
Descripción: juego de memoria
Fechas: Creación 2025-09-05 | Última modificación 2025-09-05 */
public class Jugador {
    // Nombre simple del jugador
    private String nombre;
    // Cantidad de pares ganados
    private int pares;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.pares = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPares() {
        return pares;
    }

    // Sumar un par al marcador
    public void sumarPar() {
        pares = pares + 1;
    }
}

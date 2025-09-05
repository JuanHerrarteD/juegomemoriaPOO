/* CC2008 – Introducción a la Programación Orientada a Objetos 
Semestre II, 2025 Autor: Juan Jose Herrarte 
Descripción: juego de memoria
Fechas: Creación 2025-09-05 | Última modificación 2025-09-05 */
public class Ficha {
    // Simbolo de la ficha (emoji o letra)
    private String simbolo;
    // true si esta visible en este momento
    private boolean revelada;
    // true si ya fue ganada como parte de un par
    private boolean emparejada;

    // Constructor sencillo
    public Ficha(String simbolo) {
        this.simbolo = simbolo;
        this.revelada = false;
        this.emparejada = false;
    }

    // Obtener el simbolo
    public String getSimbolo() {
        return simbolo;
    }

    // Saber si esta revelada
    public boolean esRevelada() {
        return revelada;
    }

    // Saber si ya esta emparejada
    public boolean esEmparejada() {
        return emparejada;
    }

    // Mostrar temporalmente
    public void revelar() {
        if (!emparejada) {
            revelada = true;
        }
    }

    // Ocultar de nuevo si no fue par
    public void ocultar() {
        if (!emparejada) {
            revelada = false;
        }
    }

    // Marcar como par encontrado (queda fija)
    public void marcarEmparejada() {
        emparejada = true;
        revelada = true;
    }
}

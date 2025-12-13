package Calculo;

public class Calculo {

    // Atributos
    private int precio;
    private int puntuacion;
    private int total;

    // Constructor
    public Calculo() {
        this.precio = 0;
        this.puntuacion = 0;
        this.total = 1000;
    }

    // 1. Metodo setPrecio() → MUTADOR
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    // 2. Metodo getPrecio() → ACCESOR
    public int getPrecio() {   // accesor
        return this.precio;
    }

    // 3. Metodo incrementar
    public void incrementar(int puntos) {
        this.puntuacion += puntos;
    }

    // Accesor de puntuacion
    public int getPuntuacion() {
        return this.puntuacion;
    }

    // Metodo descontar
    public void descontar(int cantidad) {
        this.total -= cantidad;
    }

    // Accesor de total
    public int getTotal() {
        return this.total;
    }
}



package Calculo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Crear objeto de la clase Calculo
        Calculo calculo = new Calculo();

        // 1. Introducir precio
        System.out.print("Introduce un precio de coste: ");
        int precioUsuario = sc.nextInt();
        calculo.setPrecio(precioUsuario);
        System.out.println("El precio es: " + calculo.getPrecio());

        // 2. Introducir puntos
        System.out.print("Introduce el número de puntos: ");
        int puntosUsuario = sc.nextInt();
        calculo.incrementar(puntosUsuario);
        System.out.println("La puntuación es: " + calculo.getPuntuacion());

        // 3. Introducir cantidad a descontar
        System.out.print("Introduce la cantidad: ");
        int cantidadUsuario = sc.nextInt();
        calculo.descontar(cantidadUsuario);
        System.out.println("El total es: " + calculo.getTotal());

        sc.close();
    }
}


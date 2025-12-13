import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       /* System.out.print("Introduce un número: ");
        int numero = sc.nextInt();

        if (numero == 1) {
            System.out.println("El número es uno");
        } else if (numero == 2) {
            System.out.println("El número es dos");
        } else {
            System.out.println("Es otro número distinto de uno y dos");
        }
        //2
        System.out.print("introduce mi edad");
        int miEdad=sc.nextInt();
        System.out.println("Introduce la edad de mi compañero");
        int edadCompañero= sc.nextInt();
        if (miEdad<edadCompañero){
            System.out.println("Soy mas joven que mi compañero");
        } else if(miEdad>edadCompañero){
            System.out.println("mi compañero es mas joven que yo");


        }else {
            System.out.println("Somos de la misma edad");
        }
        //3

        // Pedir la presión (float)
        System.out.print("Introduce la presión de la caldera: ");
        float presion = sc.nextFloat();

        // Comprobar si supera 2
        if (presion > 2) {
            System.out.println("Abrir válvula de seguridad.");
            presion = presion - 1; // Disminuir presión en 1
            System.out.println("La presión ahora es: " + presion);
        } else {
            sc.nextLine(); // Limpiar el salto de línea pendiente
            System.out.print("Introduce tu nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Tod está bien " + nombre + ".");
        }
        //4
        System.out.print("Intorducir la temperatura de ayer");
        double tempAyer= sc.nextDouble();
        System.out.print("Intorducir la temperatura de hoy");
        double tempHoy= sc.nextDouble();
        String clima=sc.next().toLowerCase();
        if (tempHoy>20&&clima.equals("lluve")){
            System.out.println("hace calor pero esta lloviedo");
            System.out.println("entre ayer y hpy la temperatura fue de:"+(tempAyer+tempHoy));
            System.out.println("Mañana habra"+(tempHoy+5)+"grados");

        } else if (tempHoy<=20){
            System.out.println("parece que llega otoño");
          if (clima.equals("sol")){
              System.out.println("pero luce el sol");
          }else {
              System.out.println("y lluve");
          }
        }*/


                // Leer temperaturas
                System.out.print("Introduce la temperatura de ayer: ");
                float tempAyer = sc.nextFloat();

                System.out.print("Introduce la temperatura de hoy: ");
                float tempHoy = sc.nextFloat();

                sc.nextLine(); // limpiar salto de línea

                // Preguntar si hoy llueve o hace sol
                System.out.print("¿Hoy llueve o hace sol? (llueve/sol): ");
                String climaHoy = sc.nextLine().toLowerCase();

                if (tempHoy > 20 && climaHoy.equals("llueve")) {

                    System.out.println("Hace calor pero está lloviendo.");

                    System.out.println("Entre ayer y hoy la temperatura fue de: "
                            + (tempAyer + tempHoy));

                    System.out.println("Mañana habrá: " + (tempHoy + 5) + " grados.");

                } else if (tempHoy <= 20) {

                    System.out.println("Parece que llega el otoño.");

                    if (climaHoy.equals("sol")) {
                        System.out.println("Pero luce el sol.");
                    } else {
                        System.out.println("Y llueve.");
                    }
                }

                sc.close();
            }
        }









import java.util.Scanner;

public class CalculadoraBasica {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        boolean continuar = true;

        do {
            System.out.println("\nSeleccione una operacion:");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            int Opcion = teclado.nextInt();

            
            if (Opcion == 5) {
                continuar = false;
                System.out.println("Saliendo del programa...");
            } else if (Opcion >= 1 && Opcion <= 4) {
                System.out.print("Escribe el primer numero: ");
                int numero = teclado.nextInt();
                System.out.print("Escribe el segundo numero: ");
                int numero2 = teclado.nextInt();

                switch (Opcion) {
                    case 1:
                        System.out.println("Resultado de la Suma: " + (numero + numero2));
                        break;
                    case 2:
                        System.out.println("Resultado de la Resta: " + (numero - numero2));
                        break;
                    case 3:
                        System.out.println("Resultado de la Multiplicacion: " + (numero * numero2));
                        break;
                    case 4:
                        if (numero2 != 0) {
                            System.out.println("Resultado de la Division: " + ((double) numero / numero2));
                        } else {
                            System.out.println("Error: No es posible dividir por cero (TODAVIA).");
                        }
                        break;
                }
            } else {
                System.out.println("Opcion no valida");
            }
        } while (continuar); 

        teclado.close(); 
        System.out.println("Gracias por usar la calculadora");
    }
}
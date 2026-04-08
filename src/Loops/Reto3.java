package Loops;

import java.util.Scanner;
import java.util.Random;

public class Reto3 {
    public static void main(String[] args) {
        /* Crear un programa donde el usuario debe adivinar un número:
            1. El programa debe declarar un número al azar del 1 al 10 (Class Random)
            2. Mientras no se haya adivinado el número, el usuario puede seguir ingresando números
            3. Avisar al usuario si el número que ingresó es mayor o menor al declarado
            4. El programa debe terminar cuando el usuario adivine el número */

        Random genRandom = new Random();
        // (max - min + 1) + min
        int numRandom = genRandom.nextInt(10 - 1 + 1) + 1;
        System.out.println(numRandom);

        Scanner sc = new Scanner(System.in);
        System.out.println("\t\t\nAdivina el numero\n");
        System.out.print("Ingresa un numero entre el 1 y 10: ");
        int num;

        do {
        num = sc.nextInt();

            if (num > numRandom) {
                System.out.println("Casi! ingresaste un numero mayor");
            } else if (num < numRandom) {
                System.out.println("Casi! ingresaste un numero menor");
            } else {
                System.out.println("Adivinaste el numero");
            }

        }while(num != numRandom);

    }
}

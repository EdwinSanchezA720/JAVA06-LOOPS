package Loops;

import java.util.Scanner;
import java.util.Random;

public class Reto1 {
    public static void main(String[] args) {
        /* Crear un programa que simule un generador de numero ganador al azar
        * El usuario debe ingresar el numero total de participantes y el programa
        * debe mostrar por consola dicho numero ganador */

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numero de participantes: ");
        int num = sc.nextInt();

        Random random = new Random();
        int win = random.nextInt(num);

        System.out.println("El ganador es el participante numero: " + win);





    }
}

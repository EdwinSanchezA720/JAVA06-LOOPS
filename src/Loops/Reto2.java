package Loops;

import java.util.Locale;
import java.util.Scanner;

public class Reto2 {
    public static void main(String[] args){
        /* Crear un programa que solicite al usuario un texto y determine si dicho texto es
        * un palidromo.
        * Debe mostrarle al usuario la salida:
        * "Es un palindromo"
        * "No es un palindromo" */

        Scanner sc = new Scanner(System.in);

            System.out.println("\nEste programa evalua si una palabra es palindromo o no.\n");

            System.out.print("Ingrese una palabra: ");
            String word = sc.next();

            // Logica
            String wordLC = word.toLowerCase();
            // System.out.println(wordLC);

            // Invirtiendo la palabra
            String invert = "";
            for (int i = wordLC.length() - 1; i >= 0; i--) {
                invert += wordLC.charAt(i);
            }

            // System.out.println(invert);

            if (wordLC.equals(invert)) {
                System.out.println("Es un palindromo");
            } else {
                System.out.println("No es un palindromo");
            }


    }
}

package Loops;

import java.util.Scanner;

public class Reto4 {
    public static void main(String[] args) {

        System.out.println("\n\t\tCalculo de la prima mensual de seguro");

        Scanner sc = new Scanner(System.in);

        int age;

        do {

            System.out.print("\nIngresa la edad del cliente: ");
            age = sc.nextInt();
            // System.out.println(age);


            // Logica
            if (age > 70) {
                System.out.println("La prima es de $500.00");
            } else if (age >= 50 && age <= 69) {
                System.out.println("La prima es de $400.00");
            } else if (age >= 30 && age <= 49) {
                System.out.println("La prima es de $250.00");
            } else {
                System.out.println("La prima es de $100");
            }
        }while(age != 0);


    }
}

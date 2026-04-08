package Loops;

import java.util.Scanner;

public class Reto5 {
    public static void main(String[] args) {

        String user = "ed555";
        String password = "eloteenvaso555";

        Scanner sc = new Scanner(System.in);

        System.out.println("\n\t\tBanca en linea\n");
        System.out.println("\tIngrese");


            // Requerimiento de usuario
            System.out.print("Usuario: ");
            String userIn = sc.next();


            // Requerimiento de password
            System.out.print("Contraseña: ");
            String passwordIn = sc.next();

            if (userIn.equals(user) && passwordIn.equals(password)) {
                System.out.println("\n\t\tBienvenido");
                int opcion;

                do {
                    System.out.println("\nMenu:\n1. Consultar saldo\n2. Ingresar dinero\n3. Retirar dinero\n4. Consultar ultimos movimientos\n5. Convertir divisas\n6. Salir (presione 0)");

                    // Elección
                    System.out.print("\nSeleccione una opcion: ");
                    opcion = sc.nextInt();
                    switch (opcion) {
                        case 1:
                            System.out.println("Eligio: Consultar saldo");
                            break;
                        case 2:
                            System.out.println("Eligio: Ingresar dinero");
                            break;
                        case 3:
                            System.out.println("Eligio: Retirar dinero");
                            break;
                        case 4:
                            System.out.println("Eligio: Consultar ultimos movimientos");
                            break;
                        case 5:
                            System.out.println("Eligio: Convertir divisas\n Conversiones disponibles:\n- MXN <-> USD\n- MXN <-> EUR\n- USD <-> EUR");
                            System.out.print("\nIngrese la divisa original: ");
                            String divisaOg = sc.next();

                            if (divisaOg.equals("MXN")){
                                System.out.print("\nIngrese la divisa requerida: ");
                                String divisaRe = sc.next();
                                if(divisaRe.equals("USD")){
                                    System.out.print("Ingrese el monto en MXN: ");
                                    double monto = sc.nextDouble();
                                    double conversion = monto / 17.51;
                                    System.out.println(monto + "MXN equivale a " + conversion + "USD");
                                }
                                if(divisaRe.equals("EUR")){
                                    System.out.print("Ingrese el monto en MXN: ");
                                    double monto = sc.nextDouble();
                                    double conversion = monto / 20.45;
                                    System.out.println(monto + "MXN equivale a " + conversion + "EUR");
                                }
                            }

                            if (divisaOg.equals("USD")) {
                                System.out.print("\nIngrese la divisa requerida: ");
                                String divisaRe = sc.next();
                                if (divisaRe.equals("MXN")) {
                                    System.out.print("Ingrese el monto en USD: ");
                                    double monto = sc.nextDouble();
                                    double conversion = monto * 17.51;
                                    System.out.println(monto + "USD equivale a " + conversion + "MXN");
                                }
                                if (divisaRe.equals("EUR")) {
                                    System.out.print("Ingrese el monto en USD: ");
                                    double monto = sc.nextDouble();
                                    double conversion = monto / 1.17;
                                    System.out.println(monto + "USD equivale a " + conversion + "EUR");
                                }
                            }

                            if (divisaOg.equals("EUR")) {
                                System.out.print("\nIngrese la divisa requerida: ");
                                String divisaRe = sc.next();
                                if (divisaRe.equals("MXN")) {
                                    System.out.print("Ingrese el monto en EUR: ");
                                    double monto = sc.nextDouble();
                                    double conversion = monto * 20.45;
                                    System.out.println(monto + "EUR equivale a " + conversion + "MXN");
                                }
                                if (divisaRe.equals("USD")) {
                                    System.out.print("Ingrese el monto en EUR: ");
                                    double monto = sc.nextDouble();
                                    double conversion = monto * 1.17;
                                    System.out.println(monto + "EUR equivale a " + conversion + "USD");
                                }
                            }

                            break;

                        case 0:
                            System.out.println("Vuelva pronto");
                            break;

                        default:
                            System.out.println("Opción invalida");
                            break;
                    }


                    }while(opcion != 0);
            } else {
                System.out.println("Usuario o contraseña incorrectos");
            }

    }
}

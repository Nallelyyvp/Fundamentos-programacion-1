import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double saldo = 1000;
        int operaciones = 0;
        int intentos = 0;
        int nip;
        boolean entro = false;

        while (intentos < 3) {
            System.out.print("Ingresa tu NIP: ");
            nip = teclado.nextInt();
            intentos = intentos + 1;

            if (nip == 1234) {
                entro = true;
                intentos = 3;
            } else {
                System.out.println("NIP incorrecto");
            }
        }

        if (entro == false) {
            System.out.println("Cuenta bloqueada");
        } else {
            int opcion;
            do {
                System.out.println("Menu");
                System.out.println("1. Consultar saldo");
                System.out.println("2. Depositar");
                System.out.println("3. Retirar");
                System.out.println("4. Salir");
                System.out.print("Elige una opcion: ");
                opcion = teclado.nextInt();

                if (opcion == 1) {
                    System.out.println("Saldo: $" + saldo);
                    operaciones = operaciones + 1;
                } else if (opcion == 2) {
                    System.out.print("Cantidad a depositar: $");
                    double deposito = teclado.nextDouble();
                    saldo = saldo + deposito;
                    operaciones = operaciones + 1;
                    System.out.println("Saldo: $" + saldo);
                } else if (opcion == 3) {
                    System.out.print("Cantidad a retirar: $");
                    double retiro = teclado.nextDouble();
                    double comision = 0;

                    if (retiro > 500) {
                        comision = 10;
                    }

                    double total = retiro + comision;

                    if (total > saldo) {
                        System.out.println("Fondos insuficientes");
                    } else {
                        saldo = saldo - total;
                        operaciones = operaciones + 1;
                        System.out.println("Saldo: $" + saldo);
                    }
                } else if (opcion == 4) {
                    System.out.println("Saldo final: $" + saldo);
                    System.out.println("Operaciones realizadas: " + operaciones);
                } else {
                    System.out.println("Opcion no valida");
                }
            } while (opcion != 4);
        }
    }
}
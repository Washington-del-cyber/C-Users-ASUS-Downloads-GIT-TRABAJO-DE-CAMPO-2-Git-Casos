import java.util.Scanner;
public class CuentaBancariaMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre del titular: ");
        String titular = sc.nextLine();
        System.out.print("Número de cuenta: ");
        String numero = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double inicial = Double.parseDouble(sc.nextLine());
        CuentaBancaria cuenta = new CuentaBancaria(titular, numero, inicial);
        boolean salir = false;
        while (!salir) {
            System.out.println("\n *** MENU DE OPCIONES ***");
            System.out.println("1) Consultar saldo");
            System.out.println("2) Depositar");
            System.out.println("3) Retirar");
            System.out.println("4) informacion de cuenta");
            System.out.println("0) Salir");
            System.out.print("Elija una opción: ");
            int opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: " + cuenta.getSaldo());
                    break;
                case 2:
                    System.out.print("Monto a depositar: ");
                    double m = Double.parseDouble(sc.nextLine());
                    try {
                        cuenta.depositar(m);
                        System.out.println("Depósito realizado. Saldo: " + cuenta.getSaldo());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Monto a retirar: ");
                    double r = Double.parseDouble(sc.nextLine());
                    try {
                        boolean ok = cuenta.retirar(r);
                        if (ok) {
                            System.out.println("Retiro exitoso. Saldo: " + cuenta.getSaldo());
                        } else {
                            System.out.println("Monto insuficiente. Saldo: " + cuenta.getSaldo());
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println(cuenta);
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción Invalida.");
            }
        }
        sc.close();
        System.out.println(" *** FINALIZADO ***");
    }
}

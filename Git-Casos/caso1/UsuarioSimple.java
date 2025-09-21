import java.util.Scanner;
public class UsuarioSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresar nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingresar edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingresar correo electrónico: ");
        String email = sc.nextLine();
        System.out.println("\n*** Datos ingresados ***");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Email: " + email);
        sc.close();
    }
}

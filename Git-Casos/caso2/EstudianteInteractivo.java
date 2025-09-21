import java.util.Scanner;
public class EstudianteInteractivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre del estudiante: ");
        String nombre = sc.nextLine();
        System.out.print("Código del estudiante: ");
        String codigo = sc.nextLine();
        System.out.print("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());
        System.out.print("Promedio: ");
        double promedio = Double.parseDouble(sc.nextLine());
        Estudiante est = new Estudiante(nombre, codigo, edad, promedio);
        System.out.println("\n***** Estudiante creado *****");
        System.out.println(est);
        sc.close();
    }
}

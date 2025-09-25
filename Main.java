import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Personaje personaje1 = new Fuerte(null, null, null);

        System.out.println("Él es fuerte");

        System.out.print("Nombre: ");
        personaje1.setNombre(scan.nextLine());

        System.out.print("Edad: ");
        personaje1.setEdad(scan.nextInt());
        scan.nextLine();

        System.out.print("Cuánto puede levantar el personaje: ");
        personaje1.setHabilidad(scan.nextLine());

        Personaje personaje2 = new Inteligente(null, null, null);

        System.out.println("\nÉl es inteligente");

        System.out.print("Nombre: ");
        personaje2.setNombre(scan.nextLine());

        System.out.print("Edad: ");
        personaje2.setEdad(scan.nextInt());
        scan.nextLine();

        System.out.print("Qué cálculos puede hacer el personaje: ");
        personaje2.setHabilidad(scan.nextLine());

        Personaje personaje3 = new Veloz(null, null, null);

        System.out.println("\nÉl es veloz");

        System.out.print("Nombre: ");
        personaje3.setNombre(scan.nextLine());

        System.out.print("Edad: ");
        personaje3.setEdad(scan.nextInt());
        scan.nextLine();

        System.out.print("Cuánto puede correr el personaje: ");
        personaje3.setHabilidad(scan.nextLine());

        personaje1.mostrarInfo();
        personaje2.mostrarInfo();
        personaje3.mostrarInfo();

        scan.close();
    }
}
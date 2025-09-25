public class Veloz extends Personaje {

    public Veloz(String nombre, Integer edad, String habilidad) {
        super(nombre, edad, habilidad);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\nSoy " + getNombre() + " hace poco cumplí " + getEdad() + " años y nací con super velocidad un poder heredado por generaciones, por eso soy capaz de correr " + getHabilidad());
        System.out.println("Ese el secreto de porque decidí ser guerrero.");
    }
}

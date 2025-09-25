public class Fuerte extends Personaje {

    public Fuerte(String nombre, Integer edad, String habilidad) {
        super(nombre, edad, habilidad);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\nMe llamo " + getNombre() + " tengo " + getEdad() + " años y soy super fuerte, puedo puede levantar " + getHabilidad());
        System.out.println("El secreto de toda mi fuerza es que trabajo de minero.");      
    }
}
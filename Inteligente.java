public class Inteligente extends Personaje {

    public Inteligente(String nombre, Integer edad, String habilidad) {
        super(nombre, edad, habilidad);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\nMe llamó " + getNombre() + " tengo " + getEdad() + " años y soy muy inteligente, dicen que puedo hacer cálculos como " + getHabilidad());
        System.out.println("El secreto de mi inteligencia es que fui criado por poderosos magos.");
    }
}
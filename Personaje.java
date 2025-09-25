public class Personaje {
    private String nombre;
    private Integer edad;
    private String habilidad;

    public Personaje(String nombre, Integer edad, String habilidad) {
        this.nombre = nombre;
        this.edad = edad;
        this.habilidad = habilidad;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Habilidad: " + habilidad);
    }

    public String getNombre() {
        return this.nombre;
    }

    public Integer getEdad() {
        return this.edad;
    }

    public String getHabilidad() {
        return this.habilidad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }
}
public class Paciente {

    private int id;
    private String nombre;
    private int edad;

    public Paciente(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Paciente #" + id +
                " | Nombre: " + nombre +
                " | Edad: " + edad;
    }
}
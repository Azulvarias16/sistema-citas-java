public class Doctor {

    private int id;
    private String nombre;
    private String especialidad;

    public Doctor(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Doctor #" + id +
                " | Nombre: " + nombre +
                " | Especialidad: " + especialidad;
    }
}
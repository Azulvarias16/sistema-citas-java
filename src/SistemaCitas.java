import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaCitas {

    static ArrayList<Doctor> doctores = new ArrayList<>();
    static ArrayList<Paciente> pacientes = new ArrayList<>();
    static ArrayList<Cita> citas = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Administrador admin = new Administrador("admin", "1234");

        System.out.print("Usuario: ");
        String u = sc.nextLine();

        System.out.print("Contraseña: ");
        String c = sc.nextLine();

        if (!admin.validar(u, c)) {
            System.out.println("Acceso denegado.");
            return;
        }

        System.out.println("Acceso concedido ✔");

        // Aquí luego va el menú
    }
}
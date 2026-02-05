public class Administrador {

    private String usuario;
    private String contrasena;

    public Administrador(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public boolean validar(String u, String c) {
        return usuario.equals(u) && contrasena.equals(c);
    }
}
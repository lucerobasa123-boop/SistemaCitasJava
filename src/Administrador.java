public class Administrador extends Persona {

    private String usuario;
    private String contrasena;

    public Administrador(String id, String nombreCompleto,
                         String usuario, String contrasena) {
        super(id, nombreCompleto);
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public boolean validarCredenciales(String usuario, String contrasena) {
        return this.usuario.equals(usuario)
                && this.contrasena.equals(contrasena);
    }

    public String getUsuario() {
        return usuario;
    }
}
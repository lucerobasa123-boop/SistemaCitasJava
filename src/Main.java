public class Main {

    public static void main(String[] args) {

        SistemaClinico sistema = new SistemaClinico();

        if (sistema.iniciarSesion()) {

            sistema.mostrarMenu();

        } else {

            System.out.println("Acceso denegado.");
        }
    }
}
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaClinico {

    private ArrayList<Doctor> doctores;
    private ArrayList<Paciente> pacientes;
    private ArrayList<Cita> citas;
    private Administrador administrador;
    private Scanner scanner;

    public SistemaClinico() {

        doctores = new ArrayList<>();
        pacientes = new ArrayList<>();
        citas = new ArrayList<>();
        administrador = new Administrador(
                "A001",
                "Administrador Principal",
                "admin",
                "1234"
        );
        scanner = new Scanner(System.in);

        ArchivoUtil.crearCarpetaDB();

        ArchivoUtil.crearArchivoSiNoExiste("db/doctores.csv");
        ArchivoUtil.crearArchivoSiNoExiste("db/pacientes.csv");
        ArchivoUtil.crearArchivoSiNoExiste("db/citas.csv");
    }
    public boolean iniciarSesion() {

        System.out.println("===== INICIO DE SESIÓN =====");

        System.out.print("Usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();

        if (administrador.validarCredenciales(usuario, contrasena)) {

            System.out.println("Acceso concedido.");
            return true;

        } else {

            System.out.println("Usuario o contraseña incorrectos.");
            return false;
        }
    }
    public void mostrarMenu() {

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE CITAS =====");
            System.out.println("1. Registrar doctor");
            System.out.println("2. Registrar paciente");
            System.out.println("3. Crear cita");
            System.out.println("4. Mostrar citas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    registrarDoctor();
                    break;

                case 2:
                    registrarPaciente();
                    break;

                case 3:
                    crearCita();
                    break;

                case 4:
                    mostrarCitas();
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }
    private void registrarDoctor() {

        System.out.println("\n--- REGISTRO DE DOCTOR ---");

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        Doctor doctor = new Doctor(id, nombre, especialidad);

        doctores.add(doctor);

        ArchivoUtil.guardarLinea(
                "db/doctores.csv",
                id + "," + nombre + "," + especialidad
        );

        System.out.println("Doctor registrado correctamente.");
    }

    private void registrarPaciente() {

        System.out.println("\n--- REGISTRO DE PACIENTE ---");

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        Paciente paciente = new Paciente(id, nombre);

        pacientes.add(paciente);

        ArchivoUtil.guardarLinea(
                "db/pacientes.csv",
                id + "," + nombre
        );

        System.out.println("Paciente registrado correctamente.");
    }

    private void crearCita() {

        if (doctores.isEmpty() || pacientes.isEmpty()) {

            System.out.println("Debe existir al menos un doctor y un paciente.");
            return;
        }

        System.out.println("\n--- CREAR CITA ---");

        System.out.print("ID de la cita: ");
        String id = scanner.nextLine();

        System.out.print("Fecha y hora: ");
        String fechaHora = scanner.nextLine();

        System.out.print("Motivo: ");
        String motivo = scanner.nextLine();

        Doctor doctor = doctores.get(0);
        Paciente paciente = pacientes.get(0);

        Cita cita = new Cita(
                id,
                fechaHora,
                motivo,
                doctor,
                paciente
        );

        citas.add(cita);

        ArchivoUtil.guardarLinea(
                "db/citas.csv",
                id + "," +
                        fechaHora + "," +
                        motivo + "," +
                        doctor.getId() + "," +
                        paciente.getId()
        );

        System.out.println("Cita creada correctamente.");
    }

    private void mostrarCitas() {

        System.out.println("\n--- LISTA DE CITAS ---");

        if (citas.isEmpty()) {

            System.out.println("No hay citas registradas.");
            return;
        }

        for (Cita cita : citas) {

            System.out.println(cita);
        }
    }
}
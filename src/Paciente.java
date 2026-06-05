public class Paciente extends Persona {

    public Paciente(String id, String nombreCompleto) {
        super(id, nombreCompleto);
    }

    @Override
    public String toString() {
        return "Paciente: " + id +
                " | Nombre: " + nombreCompleto;
    }
}
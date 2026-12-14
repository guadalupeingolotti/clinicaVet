import java.util.ArrayList;
import java.util.List;

public class Mascota {
    private String id;
    private String nombre;
    private String tipo;
    private List<RegistroMedico> historialMedico;
    private List<RegistroTratamiento> vacunasYMedicamentos;

    public Mascota(String id, String nombre, String tipo) throws ClinicaException {
        if (esVacio(id)) {
            throw new ClinicaException("El id de la mascota es obligatorio.");
        }
        if (esVacio(nombre)) {
            throw new ClinicaException("El nombre de la mascota es obligatorio.");
        }
        if (tipo == null) {
            throw new ClinicaException("El tipo de la mascota no puede ser nulo.");
        }
        this.id = id.trim();
        this.nombre = nombre.trim();
        this.tipo = tipo.trim();
        this.historialMedico = new ArrayList<>();
        this.vacunasYMedicamentos = new ArrayList<>();
    }

    private void asegurarListas() {
        if (historialMedico == null) {
            historialMedico = new ArrayList<>();
        }
        if (vacunasYMedicamentos == null) {
            vacunasYMedicamentos = new ArrayList<>();
        }
    }

    private static boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    public boolean repOK() {
        if (esVacio(id) || esVacio(nombre) || tipo == null) {
            return false;
        }
        asegurarListas();
        for (RegistroMedico r : historialMedico) {
            if (r == null || !r.repOK()) return false;
        }
        for (RegistroTratamiento t : vacunasYMedicamentos) {
            if (t == null || !t.repOK()) return false;
        }
        return true;
    }

    public void agregarRegistroMedico(RegistroMedico registro) throws ClinicaException {
        if (registro == null) {
            throw new ClinicaException("El registro médico no puede ser nulo.");
        }
        asegurarListas();
        historialMedico.add(registro);
    }

    public void agregarTratamiento(RegistroTratamiento tratamiento) throws ClinicaException {
        if (tratamiento == null) {
            throw new ClinicaException("El registro de vacuna o medicamento no puede ser nulo.");
        }
        asegurarListas();
        vacunasYMedicamentos.add(tratamiento);
    }

    public List<RegistroMedico> getHistorialMedico() {
        asegurarListas();
        return historialMedico;
    }

    public List<RegistroTratamiento> getVacunasYMedicamentos() {
        asegurarListas();
        return vacunasYMedicamentos;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }

    @Override
    public String toString() {
        return nombre + " (" + tipo + ", id " + id + ")";
    }
}
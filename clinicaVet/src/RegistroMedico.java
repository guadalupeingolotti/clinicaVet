public class RegistroMedico {
    private String fecha;
    private String diagnostico;
    private String observaciones;

    public RegistroMedico(String fecha, String diagnostico, String observaciones) throws ClinicaException {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new ClinicaException("La fecha del registro médico es obligatoria.");
        }
        if (diagnostico == null || diagnostico.trim().isEmpty()) {
            throw new ClinicaException("El diagnóstico o motivo es obligatorio.");
        }
        this.fecha = fecha.trim();
        this.diagnostico = diagnostico.trim();
        this.observaciones = (observaciones == null) ? "" : observaciones.trim();
    }

    public boolean repOK() {
        return fecha != null && !fecha.trim().isEmpty()
                && diagnostico != null && !diagnostico.trim().isEmpty()
                && observaciones != null;
    }

    public String getFecha() { return fecha; }
    public String getDiagnostico() { return diagnostico; }
    public String getObservaciones() { return observaciones; }

    @Override
    public String toString() {
        String obs = observaciones.isEmpty() ? "" : " - Obs: " + observaciones;
        return "[" + fecha + "] " + diagnostico + obs;
    }
}

public class RegistroTratamiento {
    private String tipo; // "VACUNA" o "MEDICAMENTO"
    private String nombre;
    private String fecha;
    private String detalle; // Ej: dosis, frecuencia o próxima aplicación

    public RegistroTratamiento(String tipo, String nombre, String fecha, String detalle) throws ClinicaException {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new ClinicaException("El tipo (vacuna o medicamento) es obligatorio.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ClinicaException("El nombre de la vacuna o medicamento es obligatorio.");
        }
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new ClinicaException("La fecha de aplicación es obligatoria.");
        }
        this.tipo = tipo.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.fecha = fecha.trim();
        this.detalle = (detalle == null) ? "" : detalle.trim();
    }

    public boolean repOK() {
        return tipo != null && !tipo.trim().isEmpty()
                && nombre != null && !nombre.trim().isEmpty()
                && fecha != null && !fecha.trim().isEmpty()
                && detalle != null;
    }

    public String getTipo() { return tipo; }
    public String getNombre() { return nombre; }
    public String getFecha() { return fecha; }
    public String getDetalle() { return detalle; }

    @Override
    public String toString() {
        String det = detalle.isEmpty() ? "" : " (" + detalle + ")";
        return "[" + fecha + "] " + tipo + ": " + nombre + det;
    }
}

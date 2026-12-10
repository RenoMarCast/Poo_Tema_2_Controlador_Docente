package Modelo;

// MODELO - Superclase (padre) abstracta
// Concentra lo que comparten todos los tipos de docente
public abstract class Empleado {

    protected String numeroEmpleado;
    protected String nombreCompleto;

    public Empleado(String numeroEmpleado, String nombreCompleto) {
        setNumeroEmpleado(numeroEmpleado);
        setNombreCompleto(nombreCompleto);
    }

    public String getNumeroEmpleado() {
        return numeroEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNumeroEmpleado(String numeroEmpleado) {
        if (numeroEmpleado == null || numeroEmpleado.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de empleado no puede estar vacío.");
        }
        this.numeroEmpleado = numeroEmpleado.trim();
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    // POLIMORFISMO: cada hija calcula su pago de forma distinta
    public abstract float calcularPagoMensual();

    @Override
    public String toString() {
        return "Número de empleado: " + numeroEmpleado
                + "\nNombre completo: " + nombreCompleto;
    }
}
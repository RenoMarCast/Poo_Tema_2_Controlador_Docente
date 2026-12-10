package Modelo;

// MODELO - Subclase (hija) de Empleado
// Calcula el pago a partir del trabajo registrado
public class DocentePorHoras extends Empleado {

    private static final float BONO = 50;

    private byte horasImpartidas;
    private float pagoPorHora;

    public DocentePorHoras(String numeroEmpleado, String nombreCompleto,
                           byte horasImpartidas, float pagoPorHora) {
        super(numeroEmpleado, nombreCompleto);
        setHorasImpartidas(horasImpartidas);
        setPagoPorHora(pagoPorHora);
    }

    public byte getHorasImpartidas() {
        return horasImpartidas;
    }

    public float getPagoPorHora() {
        return pagoPorHora;
    }

    public void setHorasImpartidas(byte horasImpartidas) {
        if (horasImpartidas < 0) {
            throw new IllegalArgumentException("Las horas impartidas no pueden ser negativas.");
        }
        this.horasImpartidas = horasImpartidas;
    }

    public void setPagoPorHora(float pagoPorHora) {
        if (pagoPorHora < 0) {
            throw new IllegalArgumentException("El pago por hora no puede ser negativo.");
        }
        this.pagoPorHora = pagoPorHora;
    }

    // Pago = horas x pago por hora + 50 de bono
    @Override
    public float calcularPagoMensual() {
        return (horasImpartidas * pagoPorHora) + BONO;
    }

    @Override
    public String toString() {
        return "Tipo: Docente por horas\n"
                + super.toString()
                + "\nHoras impartidas: " + horasImpartidas
                + "\nPago por hora: $" + pagoPorHora
                + "\nBono: $" + BONO;
    }
}
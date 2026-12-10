package Modelo;

// MODELO - Subclase (hija) de Empleado
// Agrega una cantidad fija al sueldo base
public class DocenteTiempoCompleto extends Empleado {

    private float sueldoBase;
    private float bonoDesempeno;

    public DocenteTiempoCompleto(String numeroEmpleado, String nombreCompleto,
                                 float sueldoBase, float bonoDesempeno) {
        super(numeroEmpleado, nombreCompleto);
        setSueldoBase(sueldoBase);
        setBonoDesempeno(bonoDesempeno);
    }

    public float getSueldoBase() {
        return sueldoBase;
    }

    public float getBonoDesempeno() {
        return bonoDesempeno;
    }

    public void setSueldoBase(float sueldoBase) {
        if (sueldoBase < 0) {
            throw new IllegalArgumentException("El sueldo base no puede ser negativo.");
        }
        this.sueldoBase = sueldoBase;
    }

    public void setBonoDesempeno(float bonoDesempeno) {
        if (bonoDesempeno < 0) {
            throw new IllegalArgumentException("El bono por desempeño no puede ser negativo.");
        }
        this.bonoDesempeno = bonoDesempeno;
    }

    // Pago = sueldo base + bono
    @Override
    public float calcularPagoMensual() {
        return sueldoBase + bonoDesempeno;
    }

    @Override
    public String toString() {
        return "Tipo: Docente de tiempo completo\n"
                + super.toString()
                + "\nSueldo base mensual: $" + sueldoBase
                + "\nBono por desempeño: $" + bonoDesempeno;
    }
}
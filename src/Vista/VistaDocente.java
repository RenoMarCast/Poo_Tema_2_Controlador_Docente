package Vista;

import Tools.TJOption;

// VISTA - solo pide y muestra datos con TJOption, sin reglas del negocio
public class VistaDocente {

    public String mostrarMenu() {
        return TJOption.listaDesplegable(
                "Registrar docente tiempo completo,Registrar docente por horas,"
                        + "Ver datos del empleado,Salir");
    }

    // ---------- datos comunes ----------
    public String pedirNumeroEmpleado() {
        return TJOption.leerAlfanumerico("Número de empleado");
    }

    public String pedirNombre() {
        return TJOption.leerNombre("Nombre completo");
    }

    // ---------- tiempo completo ----------
    public float pedirSueldoBase() {
        return TJOption.leerFloat("Sueldo base mensual");
    }

    public float pedirBonoDesempeno() {
        return TJOption.leerFloat("Bono por desempeño");
    }

    // ---------- por horas ----------
    public byte pedirHorasImpartidas() {
        return TJOption.leerByteRango("Horas impartidas del mes", (byte) 0, Byte.MAX_VALUE);
    }

    public float pedirPagoPorHora() {
        return TJOption.leerFloat("Pago por hora");
    }

    // ---------- salidas ----------
    public void mostrarMensaje(String mensaje) {
        TJOption.imprimirDatos(mensaje);
    }

    public void mostrarError(String mensaje) {
        TJOption.imprimeError(mensaje);
    }
}
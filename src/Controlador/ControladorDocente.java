package Controlador;

import Modelo.DocentePorHoras;
import Modelo.DocenteTiempoCompleto;
import Modelo.Empleado;
import Vista.VistaDocente;

// CONTROLADOR - coordina la vista y el modelo
public class ControladorDocente {

    private VistaDocente vista;
    private Empleado empleado; // POLIMORFISMO: puede ser de tiempo completo o por horas

    public ControladorDocente(VistaDocente vista) {
        this.vista = vista;
    }

    public void iniciar() {
        String opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case "Registrar docente tiempo completo":
                    registrarTiempoCompleto();
                    break;
                case "Registrar docente por horas":
                    registrarPorHoras();
                    break;
                case "Ver datos del empleado":
                    verDatos();
                    break;
                case "Salir":
                    vista.mostrarMensaje("Programa terminado.");
                    break;
            }
        } while (!opcion.equals("Salir"));
    }

    private void registrarTiempoCompleto() {
        // objeto temporal con datos de relleno; se llenan uno por uno con los setters
        DocenteTiempoCompleto temporal = new DocenteTiempoCompleto("0", "temporal", 0, 0);
        boolean correcto;

        // numero de empleado
        do {
            try {
                temporal.setNumeroEmpleado(vista.pedirNumeroEmpleado());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        // nombre completo
        do {
            try {
                temporal.setNombreCompleto(vista.pedirNombre());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        // sueldo base
        do {
            try {
                temporal.setSueldoBase(vista.pedirSueldoBase());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        // bono por desempeño
        do {
            try {
                temporal.setBonoDesempeno(vista.pedirBonoDesempeno());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        empleado = temporal;
        vista.mostrarMensaje("Docente de tiempo completo registrado correctamente.");
    }

    private void registrarPorHoras() {
        DocentePorHoras temporal = new DocentePorHoras("0", "temporal", (byte) 0, 0);
        boolean correcto;

        // numero de empleado
        do {
            try {
                temporal.setNumeroEmpleado(vista.pedirNumeroEmpleado());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        // nombre completo
        do {
            try {
                temporal.setNombreCompleto(vista.pedirNombre());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        // horas impartidas
        do {
            try {
                temporal.setHorasImpartidas(vista.pedirHorasImpartidas());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        // pago por hora
        do {
            try {
                temporal.setPagoPorHora(vista.pedirPagoPorHora());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        empleado = temporal;
        vista.mostrarMensaje("Docente por horas registrado correctamente.");
    }

    private void verDatos() {
        if (empleado == null) {
            vista.mostrarError("Primero debes registrar un docente.");
        } else {
            // POLIMORFISMO: toString() y calcularPagoMensual() son de la clase real
            vista.mostrarMensaje("===== DATOS DEL EMPLEADO =====\n"
                    + empleado.toString()
                    + "\n\nPAGO MENSUAL TOTAL: $" + empleado.calcularPagoMensual());
        }
    }
}
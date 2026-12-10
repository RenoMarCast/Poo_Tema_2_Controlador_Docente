package Ejecutador;

import Controlador.ControladorDocente;
import Vista.VistaDocente;

public class Main {
    public static void main(String[] args) {
        VistaDocente vista = new VistaDocente();
        ControladorDocente controlador = new ControladorDocente(vista);
        controlador.iniciar();
    }
}
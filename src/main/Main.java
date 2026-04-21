package main;

import controlador.GestorIMC;
import vista.FormularioEntrada;
public class Main {

    public static void main(String[] args) {
        FormularioEntrada ventanaPrincipal = new FormularioEntrada();
        new GestorIMC(ventanaPrincipal);
        ventanaPrincipal.setVisible(true);
    }
}

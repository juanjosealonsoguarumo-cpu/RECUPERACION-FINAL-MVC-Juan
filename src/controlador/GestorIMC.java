package controlador;

import modelo.Usuario;
import vista.FormularioEntrada;
import vista.VentanaResultados;

import javax.swing.*;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

public class GestorIMC {

    private final FormularioEntrada formulario;
    private VentanaResultados ventanaResultados;
    private Usuario usuarioActual;
    private final List<Usuario> registros;

    public GestorIMC(FormularioEntrada formulario) {
        this.formulario    = formulario;
        this.usuarioActual = new Usuario();
        this.registros     = new ArrayList<>();

        formulario.btnCalcular.addActionListener(e  -> procesarCalculo());
        formulario.btnConsultar.addActionListener(e -> abrirResultados());
        formulario.btnHistorial.addActionListener(e -> verHistorial());
        formulario.btnLimpiar.addActionListener(e   -> vaciarFormulario());
        formulario.btnAcerca.addActionListener(e    -> mostrarInfo());
    }

    private void procesarCalculo() {
        try {
            String nombre   = formulario.txtNombre.getText().trim();
            int    edad     = Integer.parseInt(formulario.txtEdad.getText().trim());
            double peso     = Double.parseDouble(formulario.txtPeso.getText().trim());
            double altura   = Double.parseDouble(formulario.txtEstatura.getText().trim());

            if (nombre.isEmpty() || edad <= 0 || peso <= 0 || altura <= 0) {
                mostrarAviso("Por favor, complete todos los campos con valores válidos.",
                        "Campos incompletos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            usuarioActual.setNombreCompleto(nombre);
            usuarioActual.setAnios(edad);
            usuarioActual.setPesoKg(peso);
            usuarioActual.setAlturaMetros(altura);
            usuarioActual.calcularIndiceMasaCorporal();


            registros.add(usuarioActual);
            Usuario calculado = usuarioActual;
            usuarioActual = new Usuario();

            mostrarAviso(
                "¡Cálculo completado!\n\nIMC: " + String.format("%.2f", calculado.getIndiceMasaCorporal()) +
                "\nCategoría: " + calculado.getCategoriaIMC(),
                "Resultado", JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {
            mostrarAviso("Verifica que Edad, Peso y Estatura sean números válidos.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            mostrarAviso("Ocurrió un error inesperado: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void abrirResultados() {
        if (registros.isEmpty()) {
            mostrarAviso("Primero debes calcular el IMC de alguien.",
                    "Sin datos", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Usuario ultimo = registros.get(registros.size() - 1);

        ventanaResultados = new VentanaResultados();
        ventanaResultados.lblNombre.setText(ultimo.getNombreCompleto());
        ventanaResultados.lblEdad.setText(ultimo.getAnios() + " años");
        ventanaResultados.lblPeso.setText(ultimo.getPesoKg() + " kg");
        ventanaResultados.lblEstatura.setText(ultimo.getAlturaMetros() + " m");
        ventanaResultados.lblIMC.setText(String.format("%.2f", ultimo.getIndiceMasaCorporal()));
        ventanaResultados.lblClasificacion.setText(ultimo.getCategoriaIMC());
        ventanaResultados.lblPesoIdeal.setText(String.format("%.1f kg", ultimo.calcularPesoIdeal()));

        ventanaResultados.setVisible(true);
    }
    private void verHistorial() {
        if (registros.isEmpty()) {
            mostrarAviso("El historial está vacío. Realiza al menos un cálculo.",
                    "Historial vacío", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder contenido = new StringBuilder("╔══ HISTORIAL DE CÁLCULOS ══╗\n\n");
        for (int i = 0; i < registros.size(); i++) {
            Usuario u = registros.get(i);
            contenido.append(String.format("%2d. %-20s IMC: %5.2f  → %s\n",
                    i + 1,
                    u.getNombreCompleto(),
                    u.getIndiceMasaCorporal(),
                    u.getCategoriaIMC()));
        }

        JTextArea area = new JTextArea(contenido.toString());
        area.setEditable(false);
        area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(450, 300));

        JOptionPane.showMessageDialog(formulario, scroll,
                "Historial (" + registros.size() + " registros)", JOptionPane.PLAIN_MESSAGE);
    }
    private void vaciarFormulario() {
        formulario.txtNombre.setText("");
        formulario.txtEdad.setText("");
        formulario.txtPeso.setText("");
        formulario.txtEstatura.setText("");
        formulario.txtNombre.requestFocus();
    }
    private void mostrarInfo() {
        mostrarAviso(
            "Sistema Calculadora de IMC\n\n" +
            "Desarrollador : Alejandro Tamayo\n" +
            "Programa      : ADSO\n" +
            "Año           : 2026\n\n" +
            "Versión mejorada con historial y peso ideal.",
            "Acerca de", JOptionPane.INFORMATION_MESSAGE
        );
    }
    private void mostrarAviso(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(formulario, mensaje, titulo, tipo);
    }
}

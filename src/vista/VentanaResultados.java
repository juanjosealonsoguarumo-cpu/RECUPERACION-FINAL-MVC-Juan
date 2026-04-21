package vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class VentanaResultados extends JFrame {

    public JLabel lblNombre  = new JLabel("—");
    public JLabel lblEdad  = new JLabel("—");
    public JLabel lblPeso = new JLabel("—");
    public JLabel lblEstatura  = new JLabel("—");
    public JLabel lblIMC = new JLabel("—");
    public JLabel lblClasificacion = new JLabel("—");
    public JLabel lblPesoIdeal   = new JLabel("—");

    public VentanaResultados() {
        configurarVentana();
        construirContenido();
    }

    private void configurarVentana() {
        setTitle("Resultados Cálculo IMC");
        setSize(430, 390);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void construirContenido() {
        Font fuenteTitulo = new Font("Segoe UI", Font.PLAIN, 14);
        Font fuenteValor  = new Font("Segoe UI", Font.BOLD, 14);

        JPanel contenedor = new JPanel(new GridLayout(7, 2, 14, 13));
        contenedor.setBackground(Color.WHITE);
        contenedor.setBorder(new CompoundBorder(
            new EmptyBorder(22, 22, 22, 22),
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(25, 118, 210), 1, true),
                " Resumen del Paciente "
            )
        ));

        agregarFila(contenedor, "Nombre:", lblNombre,        fuenteTitulo, fuenteValor);
        agregarFila(contenedor, "Edad:",  lblEdad,          fuenteTitulo, fuenteValor);
        agregarFila(contenedor, "Peso:",  lblPeso,          fuenteTitulo, fuenteValor);
        agregarFila(contenedor, "Estatura:", lblEstatura,      fuenteTitulo, fuenteValor);
        agregarFila(contenedor, "IMC:",   lblIMC,           fuenteTitulo, fuenteValor);
        agregarFila(contenedor, "Clasificación:", lblClasificacion, fuenteTitulo, fuenteValor);
        agregarFila(contenedor, "Peso ideal aprox.:", lblPesoIdeal,     fuenteTitulo, fuenteValor);

        add(contenedor);
    }

    private void agregarFila(JPanel panel, String textoEtiqueta, JLabel campoValor,
        Font fuenteEtiqueta, Font fuenteValor) {
        JLabel etiqueta = new JLabel(textoEtiqueta);
        etiqueta.setFont(fuenteEtiqueta);
        etiqueta.setForeground(new Color(80, 80, 80));

        campoValor.setFont(fuenteValor);
        campoValor.setForeground(new Color(25, 118, 210));

        panel.add(etiqueta);
        panel.add(campoValor);
    }
}

package vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class FormularioEntrada extends JFrame {

    public JTextField txtNombre  = new JTextField(20);
    public JTextField txtEdad  = new JTextField(20);
    public JTextField txtPeso  = new JTextField(20);
    public JTextField txtEstatura = new JTextField(20);

    public JButton btnCalcular  = new JButton("Calcular IMC");
    public JButton btnConsultar = new JButton("Ver Resultados");
    public JButton btnHistorial = new JButton("Historial");
    public JButton btnLimpiar = new JButton("Limpiar");
    public JButton btnAcerca  = new JButton("Acerca de");

    public FormularioEntrada() {
        configurarVentana();
        construirInterfaz();
    }

    private void configurarVentana() {
        setTitle("Sistema IMC Calculadora Profesional");
        setSize(490, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void construirInterfaz() {
        Color fondoPrincipal = new Color(245, 247, 250);
        Color azulPrincipal  = new Color(25, 118, 210);


        JPanel raiz = new JPanel(new BorderLayout(10, 12));
        raiz.setBorder(new EmptyBorder(18, 18, 18, 18));
        raiz.setBackground(fondoPrincipal);


        JLabel encabezado = new JLabel("SISTEMA CALCULADORA IMC", JLabel.CENTER);
        encabezado.setFont(new Font("Segoe UI", Font.BOLD, 22));
        encabezado.setForeground(azulPrincipal);
        encabezado.setBorder(new EmptyBorder(0, 0, 8, 0));

        JPanel panelDatos = construirPanelDatos(azulPrincipal);

        JPanel panelAcciones = construirPanelBotones(fondoPrincipal);

        raiz.add(encabezado, BorderLayout.NORTH);
        raiz.add(panelDatos,  BorderLayout.CENTER);
        raiz.add(panelAcciones, BorderLayout.SOUTH);

        add(raiz);
    }
    private JPanel construirPanelDatos(Color colorBorde) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 14, 13));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(colorBorde, 1, true),
            " Datos del Paciente "
        ));

        Font fuenteLabel = new Font("Segoe UI", Font.PLAIN, 14);

        panel.add(crearEtiqueta("Nombre completo:", fuenteLabel));
        panel.add(txtNombre);

        panel.add(crearEtiqueta("Edad (años):", fuenteLabel));
        panel.add(txtEdad);

        panel.add(crearEtiqueta("Peso (kg):", fuenteLabel));
        panel.add(txtPeso);

        panel.add(crearEtiqueta("Estatura (m):", fuenteLabel));
        panel.add(txtEstatura);

        return panel;
    }

    private JPanel construirPanelBotones(Color fondo) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(fondo);

        aplicarEstilo(btnCalcular,  new Color(30, 142, 62));
        aplicarEstilo(btnConsultar, new Color(25, 118, 210));
        aplicarEstilo(btnHistorial, new Color(123, 31, 162));
        aplicarEstilo(btnLimpiar,   new Color(198, 40, 40));
        aplicarEstilo(btnAcerca,    new Color(96, 125, 139));

        panel.add(btnCalcular);
        panel.add(btnConsultar);
        panel.add(btnHistorial);
        panel.add(btnLimpiar);
        panel.add(btnAcerca);

        return panel;
    }


    private JLabel crearEtiqueta(String texto, Font fuente) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(fuente);
        return lbl;
    }
    private void aplicarEstilo(JButton boton, Color color) {
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        boton.setPreferredSize(new Dimension(115, 36));
        boton.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
    }
}

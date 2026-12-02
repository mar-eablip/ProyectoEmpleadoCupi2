package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;

public class PanelConsultas extends JPanel {
    private InterfazEmpleado principal;
    private JTextField txtEdad, txtAntiguedad, txtPrestaciones;
    private JButton btnEdad, btnAntiguedad, btnPrestaciones;

    public PanelConsultas(InterfazEmpleado pPrincipal) {
        this.principal = pPrincipal;
        setLayout(new GridLayout(3, 3, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Consultas y Cálculos"));

        btnEdad = new JButton("Calcular Edad");
        btnEdad.addActionListener(e -> principal.calcularEdadEmpleado());
        txtEdad = new JTextField(); txtEdad.setEditable(false);
        add(btnEdad); add(new JLabel("Años:")); add(txtEdad);

        btnAntiguedad = new JButton("Calcular Antigüedad");
        btnAntiguedad.addActionListener(e -> principal.calcularAntiguedadEmpleado());
        txtAntiguedad = new JTextField(); txtAntiguedad.setEditable(false);
        add(btnAntiguedad); add(new JLabel("Años:")); add(txtAntiguedad);

        btnPrestaciones = new JButton("Calcular Prestaciones");
        btnPrestaciones.addActionListener(e -> principal.calcularPrestacionesEmpleado());
        txtPrestaciones = new JTextField(); txtPrestaciones.setEditable(false);
        add(btnPrestaciones); add(new JLabel("$:")); add(txtPrestaciones);
    }

    public void mostrarEdad(int edad) { txtEdad.setText(String.valueOf(edad)); }
    public void mostrarAntiguedad(int antiguedad) { txtAntiguedad.setText(String.valueOf(antiguedad)); }
    public void mostrarPrestaciones(double prestaciones) { txtPrestaciones.setText(String.valueOf(prestaciones)); }
    public void limpiar() { txtEdad.setText(""); txtAntiguedad.setText(""); txtPrestaciones.setText(""); }
}

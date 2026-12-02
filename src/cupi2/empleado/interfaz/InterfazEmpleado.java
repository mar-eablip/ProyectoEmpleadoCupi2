package cupi2.empleado.interfaz;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;

import cupi2.empleado.mundo.Empleado;
import cupi2.empleado.mundo.Fecha;

@SuppressWarnings("serial")
public class InterfazEmpleado extends JFrame {
    private Empleado empleado;
    private PanelImagen panelImagen;
    private PanelDatos panelDatos;
    private PanelConsultas panelConsultas;
    private PanelOpciones panelOpciones;

    public InterfazEmpleado() {
        setTitle("Sistema de un empleado - Cupi2");
        setSize(600, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        empleado = new Empleado();
        
        panelDatos = new PanelDatos(this);
        panelConsultas = new PanelConsultas(this);
        panelOpciones = new PanelOpciones(this);
        panelImagen = new PanelImagen();

        JPanel panelCentral = new JPanel();
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panelImagen, BorderLayout.NORTH);
        getContentPane().add(panelCentral, BorderLayout.CENTER);
        getContentPane().add(panelOpciones, BorderLayout.SOUTH);

        panelCentral.setLayout(new BorderLayout());
        panelCentral.add(panelDatos, BorderLayout.CENTER);
        panelCentral.add(panelConsultas, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setResizable(false);
        actualizar();
    }

    public void calcularEdadEmpleado() {
        panelConsultas.mostrarEdad(empleado.calcularEdad());
    }

    public void calcularAntiguedadEmpleado() {
        panelConsultas.mostrarAntiguedad(empleado.calcularAntiguedad());
    }

    public void calcularPrestacionesEmpleado() {
        panelConsultas.mostrarPrestaciones(empleado.calcularPrestaciones());
    }

    public void modificarSalario() {
        try {
            String input = JOptionPane.showInputDialog(this, "Ingrese el nuevo salario:");
            if (input != null && !input.isEmpty()) {
                double nuevoSalario = Double.parseDouble(input);
                if (nuevoSalario > 0) {
                    empleado.cambiarSalario(nuevoSalario);
                    actualizar();
                } else {
                    JOptionPane.showMessageDialog(this, "El salario debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor numérico válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizar() {
        panelDatos.actualizar(empleado);
        panelImagen.actualizarImagen(empleado.darImagen());
        panelConsultas.limpiar();
    }

    public void cambiarEmpleado(String pNombre, String pApellido, int pGenero, Fecha pFechaNacimiento, Fecha pFechaIngreso, double pSalario, String pImagen) {
        empleado.cambiarEmpleado(pNombre, pApellido, pGenero, pFechaNacimiento, pFechaIngreso, pSalario, pImagen);
        actualizar();
    }

    public void mostrarDialogoCambiarEmpleado() {
        DialogoCambiarEmpleado dialogo = new DialogoCambiarEmpleado(this);
        dialogo.setVisible(true);
    }

    public static void main(String[] pArgs) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            InterfazEmpleado interfaz = new InterfazEmpleado();
            interfaz.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
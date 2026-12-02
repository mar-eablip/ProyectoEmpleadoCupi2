package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;
import cupi2.empleado.mundo.Empleado;

public class PanelDatos extends JPanel {
    private InterfazEmpleado principal;
    private JTextField txtNombre, txtApellido, txtGenero, txtFecNac, txtFecIng, txtSalario;
    private JButton btnModificarSalario;

    public PanelDatos(InterfazEmpleado pPrincipal) {
        this.principal = pPrincipal;
        setLayout(new GridLayout(7, 2, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Datos del Empleado"));

        add(new JLabel("Nombre:")); txtNombre = new JTextField(); txtNombre.setEditable(false); add(txtNombre);
        add(new JLabel("Apellido:")); txtApellido = new JTextField(); txtApellido.setEditable(false); add(txtApellido);
        add(new JLabel("Género:")); txtGenero = new JTextField(); txtGenero.setEditable(false); add(txtGenero);
        add(new JLabel("F. Nacimiento:")); txtFecNac = new JTextField(); txtFecNac.setEditable(false); add(txtFecNac);
        add(new JLabel("F. Ingreso:")); txtFecIng = new JTextField(); txtFecIng.setEditable(false); add(txtFecIng);
        add(new JLabel("Salario:")); txtSalario = new JTextField(); txtSalario.setEditable(false); add(txtSalario);
        
        btnModificarSalario = new JButton("Modificar Salario");
        btnModificarSalario.addActionListener(e -> principal.modificarSalario());
        add(new JLabel("")); add(btnModificarSalario);
    }

    public void actualizar(Empleado emp) {
        txtNombre.setText(emp.darNombre());
        txtApellido.setText(emp.darApellido());
        txtGenero.setText(emp.darGenero() == 0 ? "Femenino" : "Masculino");
        txtFecNac.setText(emp.darFechaNacimiento().toString());
        txtFecIng.setText(emp.darFechaIngreso().toString());
        txtSalario.setText(String.valueOf(emp.darSalario()));
    }
}

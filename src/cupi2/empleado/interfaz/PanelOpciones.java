package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;

public class PanelOpciones extends JPanel {
    private InterfazEmpleado principal;

    public PanelOpciones(InterfazEmpleado pPrincipal) {
        this.principal = pPrincipal;
        setLayout(new FlowLayout(FlowLayout.CENTER));
        
        JButton btnCambiarEmpleado = new JButton("Cambiar Empleado");
        btnCambiarEmpleado.addActionListener(e -> principal.mostrarDialogoCambiarEmpleado());
        
        add(btnCambiarEmpleado);
    }
}

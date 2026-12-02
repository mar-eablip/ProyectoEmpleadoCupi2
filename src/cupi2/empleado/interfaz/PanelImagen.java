package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;

public class PanelImagen extends JPanel {
    private JLabel lblImagen;

    public PanelImagen() {
        setLayout(new BorderLayout());
        setBackground(Color.GRAY);
        lblImagen = new JLabel("Sin Imagen", SwingConstants.CENTER);
        lblImagen.setForeground(Color.WHITE);
        add(lblImagen, BorderLayout.CENTER);
    }

    public void actualizarImagen(String ruta) {
        if (ruta != null && !ruta.isEmpty()) {
            lblImagen.setText("Imagen: " + ruta);
        } else {
            lblImagen.setText("Sin Imagen");
        }
    }
}

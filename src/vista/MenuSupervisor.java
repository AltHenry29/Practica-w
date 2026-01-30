package src.vista;

import src.modelo.Usuario;
import javax.swing.*;

public class MenuSupervisor extends JFrame {
    private JPanel panel;
    private JButton venderButton;
    private JButton editarProductosButton;

    public MenuSupervisor(Usuario u) {
        setTitle("Supervisor - Tienda Mascotas");
        setContentPane(panel);
        setSize(400,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        venderButton.addActionListener(e -> new MenuVendedor(u).setVisible(true));
        editarProductosButton.addActionListener(e -> new GestionProductosForm().setVisible(true));
    }
}

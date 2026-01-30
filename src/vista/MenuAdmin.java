package src.vista;

import src.modelo.Usuario;
import javax.swing.*;

public class MenuAdmin extends JFrame {
    private JPanel panel;
    private JButton gestionarProductosButton;
    private JButton reportesButton;
    private JButton gestionarUsuariosButton;
    private JButton venderButton;

    public MenuAdmin(Usuario u) {
        setTitle("Administrador - Tienda Mascotas");
        setContentPane(panel);
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        venderButton.addActionListener(e -> new MenuVendedor(u).setVisible(true));
        gestionarProductosButton.addActionListener(e -> new GestionProductosForm().setVisible(true));
        gestionarUsuariosButton.addActionListener(e -> new GestionUsuariosForm().setVisible(true));
        reportesButton.addActionListener(e -> new ReportesForm().setVisible(true));
    }
}

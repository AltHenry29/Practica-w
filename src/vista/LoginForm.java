package src.vista;

import src.servicio.AuthService;
import src.modelo.Usuario;
import javax.swing.*;

public class LoginForm extends JFrame {
    private JPanel panel;
    private JTextField txtUsuario;
    private JPasswordField txtPass;
    private JButton btnIngresar;

    public LoginForm() {
        setTitle("Login - Tienda de Mascotas");
        setContentPane(panel);
        setSize(300,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnIngresar.addActionListener(e -> {
            Usuario u = AuthService.login(txtUsuario.getText(), new String(txtPass.getPassword()));

            if (u == null) {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
                return;
            }

            JOptionPane.showMessageDialog(this, "Bienvenido " + u.getNombre());

            switch (u.getRol()) {
                case "ADMIN" -> new MenuAdmin(u).setVisible(true);
                case "SUPERVISOR" -> new MenuSupervisor(u).setVisible(true);
                case "VENTAS" -> new MenuVendedor(u).setVisible(true);
            }
            dispose();
        });
    }
}


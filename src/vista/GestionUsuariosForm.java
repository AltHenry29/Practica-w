package src.vista;

import src.servicio.AuthService;
import src.modelo.Usuario;
import javax.swing.*;

public class GestionUsuariosForm extends JFrame {
    private JPanel panel;
    private JTextField txtUsuario;
    private JButton ascenderButton;
    private JButton degradarButton;
    private JButton eliminarButton;

    public GestionUsuariosForm() {
        setTitle("Gestión de Usuarios");
        setContentPane(panel);
        setSize(400,200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ascenderButton.addActionListener(e -> cambiarRol("SUPERVISOR"));
        degradarButton.addActionListener(e -> cambiarRol("VENTAS"));
        eliminarButton.addActionListener(e -> eliminarUsuario());
    }

    private void cambiarRol(String rol) {
        for (Usuario u : AuthService.usuarios) {
            if (u.getUsuario().equals(txtUsuario.getText())) {
                u.setRol(rol);
                JOptionPane.showMessageDialog(this, "Rol cambiado a " + rol);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Usuario no encontrado");
    }

    private void eliminarUsuario() {
        Usuario eliminar = null;

        for (Usuario u : AuthService.usuarios) {
            if (u.getUsuario().equals(txtUsuario.getText())) {
                eliminar = u;
                break;
            }
        }

        if (eliminar != null) {
            AuthService.usuarios.remove(eliminar);
            JOptionPane.showMessageDialog(this, "Usuario eliminado");
        } else {
            JOptionPane.showMessageDialog(this, "No existe");
        }
    }
}


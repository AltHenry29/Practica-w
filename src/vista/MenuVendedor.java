package src.vista;

import src.modelo.Usuario;
import javax.swing.*;

public class MenuVendedor extends JFrame {
    private JPanel panel;
    private JButton buscarProductoButton;
    private JButton carritoButton;

    public MenuVendedor(Usuario u) {
        setTitle("Vendedor - Tienda Mascotas");
        setContentPane(panel);
        setSize(400,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buscarProductoButton.addActionListener(e -> new CarritoForm(u).setVisible(true));
        carritoButton.addActionListener(e -> new CarritoForm(u).setVisible(true));
    }
}


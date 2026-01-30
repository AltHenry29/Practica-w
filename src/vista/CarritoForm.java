package src.vista;

import src.modelo.Producto;
import src.modelo.Usuario;
import src.modelo.Venta;
import src.servicio.ProductoService;
import src.servicio.VentaService;

import javax.swing.*;

public class CarritoForm extends JFrame {
    private JPanel panel;
    private JTextField txtCodigo;
    private JLabel lblNombre;
    private JLabel lblPrecio;
    private JLabel lblStock;
    private JButton agregarButton;
    private JButton finalizarButton;

    Venta carrito;

    public CarritoForm(Usuario u) {
        setTitle("Carrito de Compras");
        setContentPane(panel);
        setSize(400,300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        carrito = new Venta(u.getUsuario());

        txtCodigo.addActionListener(e -> {
            Producto p = ProductoService.buscarPorCodigo(txtCodigo.getText());
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado");
                return;
            }
            lblNombre.setText(p.getNombre());
            lblPrecio.setText("$" + p.getPrecio());
            lblStock.setText("" + p.getStock());
        });

        agregarButton.addActionListener(e -> {
            Producto p = ProductoService.buscarPorCodigo(txtCodigo.getText());
            if (p == null || p.getStock() <= 0) {
                JOptionPane.showMessageDialog(this, "Sin stock");
                return;
            }

            carrito.agregarProducto(p);
            p.setStock(p.getStock() - 1);
            JOptionPane.showMessageDialog(this, "Producto agregado");
        });

        finalizarButton.addActionListener(e -> {
            VentaService.registrarVenta(carrito);
            JOptionPane.showMessageDialog(this, "Venta completada. Total: $" + carrito.getTotal());
        });
    }
}

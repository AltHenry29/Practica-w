package src.vista;

import src.servicio.ReporteService;
import javax.swing.*;

public class ReportesForm extends JFrame {
    private JPanel panel;
    private JLabel lblTotal;

    public ReportesForm() {
        setTitle("Reportes de Ventas");
        setContentPane(panel);
        setSize(300,150);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        double total = ReporteService.ventasTotales();
        lblTotal.setText("Total Vendido: $" + total);
    }
}


package src.servicio;

import src.modelo.Venta;

public class ReporteService {

    public static double ventasTotales() {
        double total = 0;
        for (Venta v : VentaService.historial) {
            total += v.getTotal();
        }
        return total;
    }

    public static int ventasPorUsuario(String usuario) {
        int n = 0;
        for (Venta v : VentaService.historial) {
            if (v.getUsuario().equals(usuario)) {
                n++;
            }
        }
        return n;
    }
}


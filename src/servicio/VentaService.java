package src.servicio;

import src.modelo.Venta;
import java.util.ArrayList;

public class VentaService {

    public static ArrayList<Venta> historial = new ArrayList<>();

    public static void registrarVenta(Venta v) {
        historial.add(v);
    }
}


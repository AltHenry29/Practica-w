package src.modelo;

import java.util.ArrayList;

public class Venta {
    private ArrayList<Producto> productos = new ArrayList<>();
    private double total;
    private String usuario;

    public Venta(String usuario) {
        this.usuario = usuario;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        total += p.getPrecio();
    }

    public double getTotal() {
        return total;
    }

    public String getUsuario() {
        return usuario;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }
}


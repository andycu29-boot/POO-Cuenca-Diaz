package ec.edu.epn.poo.lab5;

public class LineaVenta {
    private final Producto producto;
    private final int cantidad;

    public LineaVenta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.calcularSubtotal(cantidad);
    }
}
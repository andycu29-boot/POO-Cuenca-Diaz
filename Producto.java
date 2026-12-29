package poo.proyecto.Cuenca.Diaz;

public abstract class Producto {

    public static final double IVA = 0.15;
    private static int creados = 0;

    private final int codigo;
    private String nombre;
    private String categoria;
    private double precio;

    protected Producto(int codigo, String nombre, String categoria, double precio) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("El codigo debe ser positivo.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoria no puede estar vacia.");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.codigo = codigo;
        this.nombre = nombre.trim();
        this.categoria = categoria.trim();
        this.precio = precio;
        creados++;
    }

    public static int getCreados() {
        return creados;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean setPrecio(double precio) {
        if (precio < 0) {
            return false;
        }
        this.precio = precio;
        return true;
    }

    public abstract String evaluarAccion(int diasAnticipacion);

    public abstract String resumenDiagnostico(int diasAnticipacion);

    public abstract boolean vender(int cantidad);

    public abstract boolean isAgotado();

    public double calcularValorLote(int cantidad) {
        if (cantidad <= 0) {
            return 0.0;
        }
        return Math.round(precio * cantidad * 100.0) / 100.0;
    }

    public double calcularValorLote(int cantidad, double descuentoPorcentaje) {
        double base = calcularValorLote(cantidad);
        double factor = Math.max(0.0, 1.0 - descuentoPorcentaje / 100.0);
        return Math.round(base * factor * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo
            + "\nNombre: " + nombre
            + "\nCategoria: " + categoria
            + "\nPrecio: $" + String.format("%.2f", precio);
    }
}

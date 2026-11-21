package ec.edu.epn.poo.lab5;

import java.util.Locale;

public class Producto {
    public static final double IVA = 0.15;   // constante de la clase
    private static int creados = 0;          // contador de la clase

    private final String nombre;
    private double precio;
    private int stock;
    private final String categoria;

    // Constructor principal (4 parámetros)
    public Producto(String nombre, double precio, int stock, String categoria) {
        if (precio <= 0 || stock < 0) {
            throw new IllegalArgumentException(
                    "Datos inválidos: " + precio + ", " + stock);
        }
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        creados++;
    }

    // Constructor sobrecargado (3 parámetros)
    public Producto(String nombre, double precio, int stock) {
        this(nombre, precio, stock, "General");
    }

    // Constructor sobrecargado (2 parámetros, sin stock inicial)
    public Producto(String nombre, double precio) {
        this(nombre, precio, 0, "General");
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public static int getCreados() {
        return creados;
    }

    public boolean isAgotado() {
        return stock == 0;
    }

    public boolean setPrecio(double precio) {
        if (precio <= 0) {
            return false;
        }
        this.precio = precio;
        return true;
    }

    public boolean vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            return false;
        }
        stock -= cantidad;
        return true;
    }

    public boolean reponer(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        stock += cantidad;
        return true;
    }

    public double calcularSubtotal(int cantidad) {
        return precio * cantidad;
    }

    public double calcularSubtotal(int cantidad, double descuento) {
        return calcularSubtotal(cantidad) * (1 - descuento);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s) ($%.2f, stock %d)",
                nombre, categoria, precio, stock);
    }
}
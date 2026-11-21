package ec.edu.epn.poo.lab5;

import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        Producto[] catalogo = {
            new Producto("Cuaderno", 2.50, 10, "Papelería"),
            new Producto("Esfero", 0.75, 50, "Escritura"),
            new Producto("Borrador", 0.40, 30, "Escritura"),
            new Producto("Regla", 1.20),
            new Producto("Carpeta", 3.10, 8, "Oficina")
        };

        LineaVenta[] lineas = new LineaVenta[20];
        int n = 0;

        System.out.println("Catálogo cargado: " + Producto.getCreados()
                + " productos");

        int opcion;
        do {
            System.out.println();
            System.out.println("=== CAJA REGISTRADORA ===");
            System.out.println("1. Ver catálogo");
            System.out.println("2. Agregar producto");
            System.out.println("3. Ver recibo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número de opción: ");
                sc.next();
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> mostrarCatalogo(catalogo);
                case 2 -> {
                    int codigo;
                    do {
                        System.out.print("Código (1 a " + catalogo.length + "): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("No es un entero. Código: ");
                            sc.next();
                        }
                        codigo = sc.nextInt();
                    } while (codigo < 1 || codigo > catalogo.length);
                    int k = codigo - 1;
                    int cantidad;
                    do {
                        System.out.print("Cantidad: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("No es un entero. Cantidad: ");
                            sc.next();
                        }
                        cantidad = sc.nextInt();
                    } while (cantidad <= 0);

                    Producto p = catalogo[k];
                    if (p.vender(cantidad)) {
                        lineas[n] = new LineaVenta(p, cantidad);
                        n++;
                        System.out.println("Agregado: " + cantidad
                                + " x " + p.getNombre());
                    } else {
                        System.out.println("Stock insuficiente (disponible: "
                                + p.getStock() + ")");
                    }
                }
                case 3 -> {
                    double subtotal = 0;
                    System.out.println("------------ RECIBO ------------");
                    for (int i = 0; i < n; i++) {
                        LineaVenta lv = lineas[i];
                        Producto prod = lv.getProducto();
                        double linea = lv.calcularSubtotal();
                        subtotal += linea;
                        System.out.printf(Locale.US, "%-10s %3d x %5.2f %8.2f%n",
                                prod.getNombre(), lv.getCantidad(),
                                prod.getPrecio(), linea);
                    }
                    double porcentaje;
                    if (subtotal >= 100) {
                        porcentaje = 0.10;
                    } else if (subtotal >= 50) {
                        porcentaje = 0.05;
                    } else {
                        porcentaje = 0.0;
                    }
                    double descuento = subtotal * porcentaje;
                    double iva = (subtotal - descuento) * Producto.IVA;
                    double total = subtotal - descuento + iva;
                    System.out.println("--------------------------------");
                    System.out.printf(Locale.US, "%-23s %8.2f%n", "Subtotal", subtotal);
                    System.out.printf(Locale.US, "%-23s %8.2f%n", "Descuento", descuento);
                    System.out.printf(Locale.US, "%-23s %8.2f%n", "IVA 15 %", iva);
                    System.out.printf(Locale.US, "%-23s %8.2f%n", "TOTAL", total);
                }
                case 0 -> System.out.println("Gracias por su compra.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    private static void mostrarCatalogo(Producto[] catalogo) {
        System.out.printf("%-4s %-10s %-12s %7s %6s%n",
                "Cód", "Producto", "Categoría", "Precio", "Stock");
        for (int i = 0; i < catalogo.length; i++) {
            System.out.printf(Locale.US, "%-4d %-10s %-12s %7.2f %6d%n",
                    i + 1, catalogo[i].getNombre(), catalogo[i].getCategoria(),
                    catalogo[i].getPrecio(), catalogo[i].getStock());
        }
    }
}
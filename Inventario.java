package poo.proyecto.Cuenca.Diaz;

public class Inventario {

    private Producto[] productos;
    private int cantidad;

    public Inventario(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        productos = new Producto[capacidad];
        cantidad = 0;
    }

    public boolean registrarProducto(Producto producto) {
        if (producto == null || buscarProducto(producto.getCodigo()) != null || cantidad >= productos.length) {
            return false;
        }
        productos[cantidad] = producto;
        cantidad++;
        return true;
    }

    public Producto buscarProducto(int codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (productos[i].getCodigo() == codigo) {
                return productos[i];
            }
        }
        return null;
    }

    public void mostrarProductos() {
        if (cantidad == 0) {
            System.out.println("No existen productos registrados.");
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nProducto " + (i + 1));
            System.out.println(productos[i]);
            System.out.println("-------------------------");
        }
    }

    public int getCantidad() { return cantidad; }
    public int getCapacidad() { return productos.length; }

    public Producto obtenerProducto(int posicion) {
        if (posicion < 0 || posicion >= cantidad) {
            return null;
        }
        return productos[posicion];
    }
}


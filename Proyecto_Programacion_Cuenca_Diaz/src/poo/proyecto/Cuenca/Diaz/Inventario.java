package poo.proyecto.Cuenca.Diaz;

public class Inventario {

    // Arreglo privado que almacena los objetos Producto y contador de registros actuales
    private Producto[] productos;
    private int cantidad;

    // Constructor que crea el arreglo del inventario con la capacidad maxima indicada
    public Inventario(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException(
                "La capacidad debe ser mayor que cero."
            );
        }
        productos = new Producto[capacidad];
        cantidad = 0;
    }

    // Registra un nuevo producto comprobando que no sea nulo, no este repetido y exista espacio
    public boolean registrarProducto(Producto producto) {
        if (producto == null) {
            return false;
        }
        if (buscarProducto(producto.getCodigo()) != null) {
            return false;
        }
        if (cantidad >= productos.length) {
            return false;
        }

        productos[cantidad] = producto;
        cantidad++;
        return true;
    }

    // Recorre los productos registrados y devuelve el que coincida con el codigo buscado
    public Producto buscarProducto(int codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (productos[i].getCodigo() == codigo) {
                return productos[i];
            }
        }
        return null;
    }

    // Imprime en consola todos los productos almacenados actualmente en el inventario
    public void mostrarProductos() {
        if (cantidad == 0) {
            System.out.println(
                "No existen productos registrados."
            );
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nProducto " + (i + 1));
            System.out.println(productos[i]);
            System.out.println("-------------------------");
        }
    }

    // Devuelve la cantidad actual de productos registrados
    public int getCantidad() {
        return cantidad;
    }

    // Devuelve la capacidad maxima del arreglo de inventario
    public int getCapacidad() {
        return productos.length;
    }

    // Devuelve el producto ubicado en una posicion especifica sin exponer el arreglo completo
    public Producto obtenerProducto(int posicion) {
        if (posicion < 0 || posicion >= cantidad) {
            return null;
        }
        return productos[posicion];
    }
}
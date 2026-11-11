
package poo.proyecto.Cuenca.Diaz;

public class Inventario {

    // ATRIBUTOS PRIVADOS

    // ENCAPSULAMIENTO:
    // El arreglo no puede modificarse directamente
    // desde otras clases.
    private Producto[] productos;

    // Guarda la cantidad de productos registrados.
    private int cantidad;

    // 2. CONSTRUCTOR

    // Crea un inventario con una capacidad determinada.
    public Inventario(int capacidad) {

        if (capacidad <= 0) {

            throw new IllegalArgumentException(
                "La capacidad debe ser mayor que cero."
            );

        }

        productos = new Producto[capacidad];
        cantidad = 0;

    }

    // REGISTRAR PRODUCTO

    // Agrega un producto al inventario.
    // Comprueba que no sea nulo, que exista espacio
    // y que su codigo no este repetido.
    public boolean registrarProducto(Producto producto) {

        // Verifica que el producto no sea nulo.
        if (producto == null) {
            return false;
        }

        // Comprueba si el codigo ya esta registrado.
        if (buscarProducto(producto.getCodigo()) != null) {
            return false;
        }

        // Comprueba si existe espacio disponible.
        if (cantidad >= productos.length) {
            return false;
        }

        // Guarda el producto en el inventario.
        productos[cantidad] = producto;

        cantidad++;

        return true;
    }

    // BUSCAR PRODUCTO

    // Busca un producto utilizando su codigo.
    public Producto buscarProducto(int codigo) {

        for (int i = 0; i < cantidad; i++) {

            if (productos[i].getCodigo() == codigo) {
                return productos[i];
            }

        }

        return null;
    }

    // MOSTRAR PRODUCTOS

    // Muestra todos los productos registrados.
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

    // GETTERS

    // Permiten consultar la cantidad de productos
    // y la capacidad del inventario.
    public int getCantidad() {

        return cantidad;

    }

    public int getCapacidad() {

        return productos.length;

    }

    // Obtiene un producto según su posición en el arreglo.
    // Se utiliza para recorrer todos los productos registrados.
    public Producto obtenerProducto(int posicion) {

        if (posicion < 0 || posicion >= cantidad) {

            return null;

        }

        return productos[posicion];

    }

}

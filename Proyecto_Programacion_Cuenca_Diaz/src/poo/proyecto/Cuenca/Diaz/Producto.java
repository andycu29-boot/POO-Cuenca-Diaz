
package poo.proyecto.Cuenca.Diaz;

public class Producto {

    // 1. ATRIBUTOS PRIVADOS

    // ENCAPSULAMIENTO:
    // Los atributos son privados para proteger
    // la informacion y evitar modificaciones directas.
    private int codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    // Fecha de caducidad del producto.
    private int dia;
    private int mes;
    private int anio;

    // CONSTRUCTOR
    // Inicializa un producto con sus datos.
    // Antes de asignarlos comprueba que sean validos.
    public Producto(int codigo, String nombre, String categoria,
                    double precio, int stock,
                    int dia, int mes, int anio) {

        if (codigo <= 0) {
            throw new IllegalArgumentException(
                "El codigo debe ser positivo."
            );
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre no puede estar vacio."
            );
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La categoria no puede estar vacia."
            );
        }
        if (precio < 0) {
            throw new IllegalArgumentException(
                "El precio no puede ser negativo."
            );
        }
        if (stock < 0) {
            throw new IllegalArgumentException(
                "El stock no puede ser negativo."
            );
        }
        if (!fechaValida(dia, mes, anio)) {
            throw new IllegalArgumentException(
                "La fecha de caducidad no es valida."
            );
        }
        // this identifica los atributos del objeto.
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }
    // VALIDAR FECHA
    // Comprueba que la fecha exista en el calendario.
    // Es private porque solo se utiliza dentro de esta clase.
    private boolean fechaValida(int dia, int mes, int anio) {

        if (anio < 1 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }
        int diasMes;
        if (mes == 2) {
            // Comprueba si el año es bisiesto.
            boolean bisiesto =
                (anio % 4 == 0 && anio % 100 != 0)
                || (anio % 400 == 0);
            diasMes = bisiesto ? 29 : 28;
        } else if (mes == 4 || mes == 6 ||
                   mes == 9 || mes == 11) {
            diasMes = 30;
        } else {
            diasMes = 31;
        }
        return dia <= diasMes;
    }
    //  METODOS GETTERS
    // ENCAPSULAMIENTO:
    // Permiten consultar los atributos privados
    // sin entregar acceso directo para modificarlos.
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
    public int getStock() {
        return stock;
    }
    public int getDia() {
        return dia;
    }
    public int getMes() {
        return mes;
    }
    public int getAnio() {
        return anio;
    }
    //  METODOS SETTERS
    // ENCAPSULAMIENTO:
    // Permiten modificar los atributos privados,
    // pero verifican primero las reglas de negocio.
    // Devuelven true si el cambio se realiza
    // y false si el valor no es valido.

    public boolean setNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        this.nombre = nombre;
        return true;
    }
    public boolean setCategoria(String categoria) {

        if (categoria == null || categoria.trim().isEmpty()) {
            return false;
        }
        this.categoria = categoria;
        return true;
    }
    public boolean setPrecio(double precio) {
        if (precio < 0) {
            return false;
        }
        this.precio = precio;
        return true;
    }

    // CONTROL DEL STOCK
    // Permite vender productos si existe suficiente stock.
    // No permite cantidades negativas ni cero.
    public boolean vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            return false;
        }
        stock = stock - cantidad;
        return true;
    }
    // Permite aumentar el stock del producto.
    public boolean reponer(int cantidad) {

        if (cantidad <= 0 ||
            cantidad > Integer.MAX_VALUE - stock) {
            return false;
        }
        stock = stock + cantidad;
        return true;
    }
    // METODO TOSTRING

    // Devuelve los datos del producto en forma de texto.
    // Facilita mostrar la informacion en consola.
    @Override
    public String toString() {
        return "Codigo: " + codigo
            + "\nNombre: " + nombre
            + "\nCategoria: " + categoria
            + "\nPrecio: $" + precio
            + "\nStock: " + stock
            + "\nFecha de caducidad: "
            + dia + "/" + mes + "/" + anio;
    }
}

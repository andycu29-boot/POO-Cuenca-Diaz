package poo.proyecto.Cuenca.Diaz;

public class Producto {

    // Atributos privados para proteger los datos del producto
    private int codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
    private int dia;
    private int mes;
    private int anio;

    // Constructor que inicializa el producto comprobando todas las reglas de negocio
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

        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    // Metodo privado que verifica si el dia, mes y anio forman una fecha real del calendario
    private boolean fechaValida(int dia, int mes, int anio) {
        if (anio < 1 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }
        int diasMes;
        if (mes == 2) {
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

    // Metodos getters para consultar de forma segura los atributos privados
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

    // Metodos setters que modifican los atributos solo si cumplen las reglas de negocio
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

    // Actualiza la fecha de caducidad validando que sea una fecha correcta
    public boolean setFechaCaducidad(int dia, int mes, int anio) {
        if (!fechaValida(dia, mes, anio)) {
            return false;
        }
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        return true;
    }

    // Reduce el stock cuando se realiza una venta valida
    public boolean vender(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            return false;
        }
        stock = stock - cantidad;
        return true;
    }

    // Aumenta el stock cuando ingresan nuevas unidades evitando desbordamiento
    public boolean reponer(int cantidad) {
        if (cantidad <= 0 ||
            cantidad > Integer.MAX_VALUE - stock) {
            return false;
        }
        stock = stock + cantidad;
        return true;
    }

    // Devuelve toda la informacion del producto formateada en texto para mostrar en consola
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
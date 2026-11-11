
package poo.proyecto.Cuenca.Diaz;

import java.util.Scanner;

public class SistemaInventario {

    // ATRIBUTOS PRIVADOS

    // ENCAPSULAMIENTO:
    // Estos objetos son privados para evitar que
    // otras clases los modifiquen directamente.
    private Inventario inventario;
    private AlertaCaducidad alerta;
    private Scanner teclado;

    // CONSTRUCTOR

    // Inicializa el inventario, las alertas
    // y el teclado para ingresar informacion.
    public SistemaInventario() {

        inventario = new Inventario(100);

        // Se genera una alerta cuando faltan 7 dias
        // o menos para la fecha de caducidad.
        alerta = new AlertaCaducidad(7);

        teclado = new Scanner(System.in);

    }

    // METODO PARA REGISTRAR PRODUCTOS

    // Solicita los datos del producto al usuario
    // y utiliza la clase Producto para crearlo.
    public void registrarProducto() {

        System.out.println("\n--- REGISTRAR PRODUCTO ---");

        try {

            System.out.print("Codigo: ");
            int codigo = leerEntero();

            // Verifica inmediatamente si el codigo ya existe.
            if (inventario.buscarProducto(codigo) != null) {

                System.out.println(
                    "Error: ya existe un producto con ese codigo."
                );

                return;
            }

            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Categoria: ");
            String categoria = teclado.nextLine();

            System.out.print("Precio: ");
            double precio = leerDouble();

            System.out.print("Stock: ");
            int stock = leerEntero();

            System.out.print("Dia de caducidad: ");
            int dia = leerEntero();

            System.out.print("Mes de caducidad: ");
            int mes = leerEntero();

            System.out.print("Anio de caducidad: ");
            int anio = leerEntero();

            // Se crea el objeto Producto.
            Producto producto = new Producto(
                codigo, nombre, categoria,
                precio, stock, dia, mes, anio
            );

            // Se intenta registrar en el inventario.
            if (inventario.registrarProducto(producto)) {

                System.out.println(
                    "Producto registrado correctamente."
                );

            } else {

                System.out.println(
                    "No se pudo registrar. "
                    + "Codigo repetido o inventario lleno."
                );

            }

        } catch (IllegalArgumentException e) {

            // Captura los errores de validacion del producto.
            System.out.println("Error: " + e.getMessage());

        }

    }

    // METODO PARA BUSCAR PRODUCTOS

    // Solicita el codigo y busca el producto
    // mediante el metodo de la clase Inventario.
    public void buscarProducto() {

        System.out.println("\n--- BUSCAR PRODUCTO ---");

        System.out.print("Ingrese el codigo: ");
        int codigo = leerEntero();

        Producto producto = inventario.buscarProducto(codigo);

        if (producto != null) {

            System.out.println("\nProducto encontrado:");
            System.out.println(producto);

        } else {

            System.out.println(
                "No existe un producto con ese codigo."
            );

        }

    }

    // METODO PARA MOSTRAR INVENTARIO

    // Utiliza el metodo mostrarProductos()
    // de la clase Inventario.
    public void mostrarInventario() {

        System.out.println("\n--- INVENTARIO GENERAL ---");

        inventario.mostrarProductos();

    }

    // METODO PARA REVISAR CADUCIDAD

    // Revisa todos los productos registrados
    // y muestra su estado de caducidad.
    public void revisarCaducidad() {

        System.out.println("\n--- ALERTAS DE CADUCIDAD ---");

        if (inventario.getCantidad() == 0) {

            System.out.println(
                "No existen productos registrados."
            );

            return;
        }

        for (int i = 1; i <= inventario.getCantidad(); i++) {

            // Se obtiene el producto buscando su posicion.
            Producto producto = obtenerProductoPorPosicion(i - 1);

            if (producto != null) {

                alerta.mostrarAlerta(producto);

                System.out.println("-------------------------");

            }

        }

    }

    // METODO AUXILIAR PARA OBTENER PRODUCTOS

    // Permite obtener un producto por su posicion.
    // Se utiliza para recorrer el inventario.
    private Producto obtenerProductoPorPosicion(int posicion) {

        // Se utiliza el metodo de Inventario
        // para mantener el arreglo privado.
        return inventario.obtenerProducto(posicion);

    }

    // MODIFICAR PRECIO

    // Busca un producto y permite cambiar su precio.
    // El setter comprueba que el precio sea valido.
    public void modificarPrecio() {

        System.out.println("\n--- MODIFICAR PRECIO ---");

        System.out.print("Codigo del producto: ");
        int codigo = leerEntero();

        Producto producto = inventario.buscarProducto(codigo);

        if (producto == null) {

            System.out.println("Producto no encontrado.");

            return;
        }

        System.out.print("Ingrese el nuevo precio: ");
        double nuevoPrecio = leerDouble();

        if (producto.setPrecio(nuevoPrecio)) {

            System.out.println(
                "Precio actualizado correctamente."
            );

        } else {

            System.out.println(
                "Error: el precio no puede ser negativo."
            );

        }

    }

    // VENDER PRODUCTOS

    // Busca el producto y solicita la cantidad que se desea vender.
    // El metodo vender() comprueba que exista suficiente stock.
    public void venderProducto() {

        System.out.println("\n--- VENDER PRODUCTO ---");

        System.out.print("Codigo del producto: ");
        int codigo = leerEntero();

        Producto producto = inventario.buscarProducto(codigo);

        if (producto == null) {

            System.out.println("Producto no encontrado.");

            return;
        }

        System.out.print("Cantidad que desea vender: ");
        int cantidad = leerEntero();

        if (producto.vender(cantidad)) {

            System.out.println(
                "Venta realizada correctamente."
            );

        } else {

            System.out.println(
                "Error: cantidad no valida o stock insuficiente."
            );

        }

        System.out.println(
            "Stock actual: " + producto.getStock()
        );

    }

    // REPONER PRODUCTOS

    // Aumenta la cantidad de productos disponibles.
    public void reponerProducto() {

        System.out.println("\n--- REPONER PRODUCTO ---");

        System.out.print("Codigo del producto: ");
        int codigo = leerEntero();

        Producto producto = inventario.buscarProducto(codigo);

        if (producto == null) {

            System.out.println("Producto no encontrado.");

            return;
        }

        System.out.print("Cantidad que desea reponer: ");
        int cantidad = leerEntero();

        if (producto.reponer(cantidad)) {

            System.out.println(
                "Stock actualizado correctamente."
            );

        } else {

            System.out.println(
                "No se pudo reponer el producto."
            );

        }

        System.out.println(
            "Stock actual: " + producto.getStock()
        );

    }

    // CONFIGURAR DIAS DE ALERTA

    // Permite modificar los dias de anticipacion
    // para generar alertas de caducidad.
    public void configurarAlerta() {

        System.out.println("\n--- CONFIGURAR ALERTAS ---");

        System.out.println(
            "Dias actuales: " + alerta.getDiasAnticipacion()
        );

        System.out.print("Nuevos dias de anticipacion: ");
        int dias = leerEntero();

        if (alerta.setDiasAnticipacion(dias)) {

            System.out.println(
                "Configuracion actualizada."
            );

        } else {

            System.out.println(
                "Error: los dias no pueden ser negativos."
            );

        }

    }

    // METODOS PARA LEER DATOS

    // Lee numeros enteros y evita que el programa
    // termine cuando el usuario ingresa texto incorrecto.
    private int leerEntero() {

        while (true) {

            try {

                int numero = Integer.parseInt(teclado.nextLine());

                return numero;

            } catch (NumberFormatException e) {

                System.out.print(
                    "Ingrese un numero entero valido: "
                );

            }

        }

    }

    // Lee numeros decimales.
    // Acepta el punto y la coma como separador decimal.
    private double leerDouble() {

        while (true) {

            try {

                double numero = Double.parseDouble(
                    teclado.nextLine().replace(',', '.')
                );

                if (Double.isNaN(numero) ||
                    Double.isInfinite(numero)) {

                    System.out.print(
                        "Ingrese un numero valido: "
                    );

                } else {

                    return numero;

                }

            } catch (NumberFormatException e) {

                System.out.print(
                    "Ingrese un numero decimal valido: "
                );

            }

        }

    }

    // MENU PRINCIPAL

    // Presenta las opciones disponibles del sistema.
    public void iniciar() {

        int opcion;

        do {

            System.out.println("\n================================");
            System.out.println("     SISTEMA DE INVENTARIO");
            System.out.println("================================");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Buscar producto");
            System.out.println("4. Revisar caducidad");
            System.out.println("5. Modificar precio");
            System.out.println("6. Vender producto");
            System.out.println("7. Reponer producto");
            System.out.println("8. Configurar dias de alerta");
            System.out.println("0. Salir");
            System.out.println("================================");

            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    registrarProducto();
                    break;

                case 2:
                    mostrarInventario();
                    break;

                case 3:
                    buscarProducto();
                    break;

                case 4:
                    revisarCaducidad();
                    break;

                case 5:
                    modificarPrecio();
                    break;

                case 6:
                    venderProducto();
                    break;

                case 7:
                    reponerProducto();
                    break;

                case 8:
                    configurarAlerta();
                    break;

                case 0:
                    System.out.println(
                        "Gracias por utilizar el sistema."
                    );
                    break;

                default:
                    System.out.println(
                        "Opcion incorrecta. Intente nuevamente."
                    );

            }

        } while (opcion != 0);

    }

    // METODO MAIN

    // Es el punto de inicio del programa.
    public static void main(String[] args) {

        SistemaInventario sistema = new SistemaInventario();

        sistema.iniciar();

    }

}

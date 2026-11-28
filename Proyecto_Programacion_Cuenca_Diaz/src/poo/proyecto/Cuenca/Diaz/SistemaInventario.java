package poo.proyecto.Cuenca.Diaz;

import java.util.Scanner;

public class SistemaInventario {

    // Atributos privados que coordinan el inventario, las alertas y la lectura por teclado
    private Inventario inventario;
    private AlertaCaducidad alerta;
    private Scanner teclado;

    // Constructor que prepara el inventario con capacidad para cien productos y alerta de siete dias
    public SistemaInventario() {
        inventario = new Inventario(100);
        alerta = new AlertaCaducidad(7);
        teclado = new Scanner(System.in);
    }

    // Solicita los datos por consola y registra un nuevo producto validando que el codigo no exista
    public void registrarProducto() {
        System.out.println("\n--- REGISTRAR PRODUCTO ---");

        try {
            System.out.print("Codigo: ");
            int codigo = leerEntero();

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

            Producto producto = new Producto(
                codigo, nombre, categoria,
                precio, stock, dia, mes, anio
            );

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
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Busca un producto por su codigo y muestra sus datos en pantalla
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

    // Muestra el listado completo de productos almacenados en el inventario
    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO GENERAL ---");
        inventario.mostrarProductos();
    }

    // Recorre los productos registrados y muestra sus alertas de caducidad y descuentos
    public void revisarCaducidad() {
        System.out.println("\n--- ALERTAS DE CADUCIDAD ---");

        if (inventario.getCantidad() == 0) {
            System.out.println(
                "No existen productos registrados."
            );
            return;
        }

        for (int i = 1; i <= inventario.getCantidad(); i++) {
            Producto producto = obtenerProductoPorPosicion(i - 1);

            if (producto != null) {
                alerta.mostrarAlerta(producto);
                System.out.println("-------------------------");
            }
        }
    }

    // Metodo auxiliar privado que obtiene un producto segun su indice en el inventario
    private Producto obtenerProductoPorPosicion(int posicion) {
        return inventario.obtenerProducto(posicion);
    }

    // Permite actualizar el precio de un producto existente respetando la validacion no negativa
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

    // Realiza la venta de un producto verificando primero que no este caducado y tenga stock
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

        if (alerta.calcularDiasRestantes(producto) < 0) {
            System.out.println("ERROR: PRODUCTO CADUCADO. No se puede realizar la venta.");
            return;
        }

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

    // Aumenta las unidades disponibles en stock de un producto registrado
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

    // Permite cambiar la cantidad de dias de anticipacion para las alertas de caducidad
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

    // Lee un numero entero desde consola repitiendo la solicitud si el usuario ingresa texto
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

    // Lee un numero decimal aceptando tanto punto como coma y rechazando valores invalidos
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

    // Controla el ciclo principal del menu en consola hasta que el usuario elija salir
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

    // Punto de entrada principal que crea el sistema e inicia el menu
    public static void main(String[] args) {
        SistemaInventario sistema = new SistemaInventario();
        sistema.iniciar();
    }
}
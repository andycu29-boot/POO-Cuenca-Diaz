package poo.proyecto.Cuenca.Diaz;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AlertaCaducidad {

    // Atributo privado que define con cuantos dias de anticipacion se activa la alerta
    private int diasAnticipacion;

    // Constructor que inicializa los dias de anticipacion validando que no sean negativos
    public AlertaCaducidad(int diasAnticipacion) {
        if (diasAnticipacion < 0) {
            throw new IllegalArgumentException("Los dias no pueden ser negativos.");
        }
        this.diasAnticipacion = diasAnticipacion;
    }

    // Consulta los dias de anticipacion configurados actualmente
    public int getDiasAnticipacion() {
        return diasAnticipacion;
    }

    // Modifica los dias de anticipacion comprobando que el nuevo valor sea valido
    public boolean setDiasAnticipacion(int diasAnticipacion) {
        if (diasAnticipacion < 0) {
            return false;
        }
        this.diasAnticipacion = diasAnticipacion;
        return true;
    }

    // Calcula la diferencia exacta en dias entre la fecha actual y la caducidad del producto
    public long calcularDiasRestantes(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        LocalDate fechaCaducidad = LocalDate.of(
            producto.getAnio(), producto.getMes(), producto.getDia()
        );
        return ChronoUnit.DAYS.between(LocalDate.now(), fechaCaducidad);
    }

    // Determina si el producto esta caducado, proximo a caducar o vigente
    public String consultarEstado(Producto producto) {
        long dias = calcularDiasRestantes(producto);
        if (dias < 0) {
            return "PRODUCTO CADUCADO";
        } else if (dias <= diasAnticipacion) {
            return "PRODUCTO PROXIMO A CADUCAR";
        }
        return "PRODUCTO VIGENTE";
    }

    // Calcula el porcentaje de descuento recomendado segun la cercania a la fecha de caducidad
    public int calcularDescuento(Producto producto) {
        long dias = calcularDiasRestantes(producto);
        if (dias < 0) {
            return 0;
        }
        if (dias <= 1) {
            return 40;
        }
        if (dias <= 3) {
            return 25;
        }
        if (dias <= 5) {
            return 15;
        }
        if (dias <= 7) {
            return 10;
        }
        return 0;
    }

    // Calcula el precio con descuento redondeado a dos decimales sin alterar el precio original
    public double calcularPrecioPromocional(Producto producto) {
        int descuento = calcularDescuento(producto);
        double precio = producto.getPrecio() * (1 - descuento / 100.0);
        return Math.round(precio * 100.0) / 100.0;
    }

    // Muestra en consola el diagnostico completo de caducidad y la oferta recomendada
    public void mostrarAlerta(Producto producto) {
        long dias = calcularDiasRestantes(producto);
        int descuento = calcularDescuento(producto);

        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Codigo: " + producto.getCodigo());
        System.out.println("Dias restantes: " + dias);
        System.out.println("Estado: " + consultarEstado(producto));

        if (dias < 0) {
            System.out.println("ACCION: retirar el producto. No se puede vender.");
        } else if (descuento > 0) {
            System.out.println("Oferta recomendada: " + descuento + "% de descuento");
            System.out.printf("Precio original: $%.2f%n", producto.getPrecio());
            System.out.printf("Precio promocional: $%.2f%n", calcularPrecioPromocional(producto));
        } else {
            System.out.println("No requiere descuento por caducidad.");
        }
    }
}

package poo.proyecto.Cuenca.Diaz;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AlertaCaducidad {

    // ATRIBUTOS PRIVADOS
    // ENCAPSULAMIENTO:
    // Guarda los dias de anticipacion para generar alertas.
    private int diasAnticipacion;
    //  CONSTRUCTOR
    // Define cuantos dias antes se avisara
    // que un producto esta proximo a caducar.
    public AlertaCaducidad(int diasAnticipacion) {
        if (diasAnticipacion < 0) {
            throw new IllegalArgumentException(
                "Los dias no pueden ser negativos."
            );
        }
        this.diasAnticipacion = diasAnticipacion;
    }
    // GETTER
    // Permite consultar los dias de anticipacion.
    public int getDiasAnticipacion() {
        return diasAnticipacion;
    }
    // SETTER

    // Permite modificar los dias de anticipacion
    // solamente cuando el nuevo valor es valido.
    public boolean setDiasAnticipacion(int diasAnticipacion) {

        if (diasAnticipacion < 0) {
            return false;
        }

        this.diasAnticipacion = diasAnticipacion;
        return true;
    }

    //CALCULAR DIAS RESTANTES

    // Calcula cuantos dias faltan para la fecha
    // de caducidad del producto.
    public long calcularDiasRestantes(Producto producto) {

        if (producto == null) {
            throw new IllegalArgumentException(
                "El producto no puede ser nulo."
            );
        }

        LocalDate fechaCaducidad = LocalDate.of(
            producto.getAnio(),
            producto.getMes(),
            producto.getDia()
        );

        return ChronoUnit.DAYS.between(
            LocalDate.now(),
            fechaCaducidad
        );
    }
    // CONSULTAR ESTADO
    // Determina si el producto esta caducado,
    // proximo a caducar o vigente.
    public String consultarEstado(Producto producto) {

        long diasRestantes = calcularDiasRestantes(producto);

        if (diasRestantes < 0) {
            return "PRODUCTO CADUCADO";

        } else if (diasRestantes <= diasAnticipacion) {
            return "PRODUCTO PROXIMO A CADUCAR";

        } else {
            return "PRODUCTO VIGENTE";
        }
    }
    //  MOSTRAR ALERTA
    // Muestra el nombre, los dias restantes
    // y el estado de caducidad del producto.
    public void mostrarAlerta(Producto producto) {

        System.out.println(
            "Producto: " + producto.getNombre()
        );

        System.out.println(
            "Dias restantes: " + calcularDiasRestantes(producto)
        );

        System.out.println(
            "Estado: " + consultarEstado(producto)
        );
    }
}

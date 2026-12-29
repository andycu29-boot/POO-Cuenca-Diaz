package poo.proyecto.Cuenca.Diaz;

public class AlertaCaducidad {

    private int diasAnticipacion;

    public AlertaCaducidad(int diasAnticipacion) {
        if (diasAnticipacion < 0) {
            throw new IllegalArgumentException("Los dias no pueden ser negativos.");
        }
        this.diasAnticipacion = diasAnticipacion;
    }

    public int getDiasAnticipacion() {
        return diasAnticipacion;
    }

    public boolean setDiasAnticipacion(int diasAnticipacion) {
        if (diasAnticipacion < 0) {
            return false;
        }
        this.diasAnticipacion = diasAnticipacion;
        return true;
    }

    public void mostrarAlerta(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        System.out.println(producto.resumenDiagnostico(diasAnticipacion));
    }
}


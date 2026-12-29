package poo.proyecto.Cuenca.Diaz;

public class ProductoDigital extends Producto {

    private final String codigoCanje;
    private boolean disponible;

    public ProductoDigital(int codigo, String nombre, String categoria,
                           double precio, String codigoCanje) {
        super(codigo, nombre, categoria, precio);
        if (codigoCanje == null || codigoCanje.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo de canje no puede estar vacio.");
        }
        this.codigoCanje = codigoCanje.trim();
        this.disponible = true;
    }

    public String getCodigoCanje() {
        return codigoCanje;
    }

    @Override
    public boolean vender(int cantidad) {
        return disponible && cantidad > 0;
    }

    @Override
    public boolean isAgotado() {
        return !disponible;
    }

    @Override
    public String evaluarAccion(int diasAnticipacion) {
        return disponible
            ? "HABILITADO PARA CANJE (sin retiro fisico)."
            : "SUSPENDIDO / NO DISPONIBLE.";
    }

    @Override
    public String resumenDiagnostico(int diasAnticipacion) {
        return getNombre() + " [" + getCodigo() + "] -> " + evaluarAccion(diasAnticipacion);
    }

    @Override
    public String toString() {
        return super.toString() + "\nTipo: Digital (canje: " + codigoCanje + ")";
    }
}


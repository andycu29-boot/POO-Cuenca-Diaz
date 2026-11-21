package ec.edu.epn.poo.lab5;

public class PruebaConstructor {
    public static void main(String[] args) {
        Producto r = new Producto("Regla", 1.20);         // this(...)
        System.out.println(r);
        Producto l = new Producto("Lápiz", 0.30, -5);     // ¡inválido!
        System.out.println(l);
    }
}
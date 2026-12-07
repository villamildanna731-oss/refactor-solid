// Archivo: ClienteMayorista.java
public class ClienteMayorista implements EstrategiaDescuento {
    private static final double IVA = 0.19;

    @Override
    public double calcularTotal(double precioBase) {
        return precioBase * (1 + IVA) * 0.75;
    }
}
// Archivo: PrecioPecerasService.java
public class PrecioPecerasService {
    private final CalculadoraPrecio calculadora;

    public PrecioPecerasService(CalculadoraPrecio calculadora) {
        this.calculadora = calculadora;
    }

    public double calcularTotalConImpuesto(double precioBase, String tipoCliente) {
        return calculadora.calcularTotal(precioBase, tipoCliente);
    }
}
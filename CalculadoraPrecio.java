// Archivo: CalculadoraPrecio.java
import java.util.HashMap;
import java.util.Map;

public class CalculadoraPrecio {
    private final Map<String, EstrategiaDescuento> estrategias;
    private final EstrategiaDescuento porDefecto;

    public CalculadoraPrecio(Map<String, EstrategiaDescuento> estrategias,
                             EstrategiaDescuento porDefecto) {
        this.estrategias = new HashMap<>(estrategias);
        this.porDefecto = porDefecto;
    }

    public double calcularTotal(double precioBase, String tipoCliente) {
        if (tipoCliente == null) {
            return porDefecto.calcularTotal(precioBase);
        }

        EstrategiaDescuento estrategia = estrategias.get(tipoCliente.toUpperCase());
        return (estrategia != null ? estrategia : porDefecto).calcularTotal(precioBase);
    }
}
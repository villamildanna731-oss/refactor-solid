// Archivo: PagoService.java
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PagoService {
    private final Map<String, MetodoPago> metodos = new HashMap<>();

    public PagoService(List<MetodoPago> metodosDisponibles) {
        for (MetodoPago metodo : metodosDisponibles) {
            metodos.put(metodo.getNombre().toUpperCase(), metodo);
        }
    }

    public void procesar(String metodoPago, double monto) {
        MetodoPago metodo = metodos.get(metodoPago.toUpperCase());

        if (metodo == null) {
            throw new IllegalArgumentException("Método de pago no soportado: " + metodoPago);
        }

        metodo.procesar(monto);
    }
}
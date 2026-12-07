// Archivo: PagoNequi.java
public class PagoNequi implements MetodoPago {
    @Override
    public String getNombre() {
        return "NEQUI";
    }

    @Override
    public void procesar(double monto) {
        System.out.println("Conectando con API de Nequi... Procesando $" + monto);
    }
}
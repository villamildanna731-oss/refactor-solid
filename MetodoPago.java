// Archivo: MetodoPago.java
public interface MetodoPago {
    String getNombre();
    void procesar(double monto);
}
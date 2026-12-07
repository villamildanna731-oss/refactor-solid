// Archivo: PagoTarjeta.java
public class PagoTarjeta implements MetodoPago {
    @Override
    public String getNombre() {
        return "TARJETA";
    }

    @Override
    public void procesar(double monto) {
        System.out.println("Conectando con pasarela de pago con tarjeta... Procesando $" + monto);
    }
}
// Archivo: TiendaPecerasRefactorizada.java
public class TiendaPecerasRefactorizada {
    private final InventarioPecerasService inventario;
    private final PrecioPecerasService precios;
    private final PagoNotificacionService pagos;

    public TiendaPecerasRefactorizada(InventarioPecerasService inventario,
                                      PrecioPecerasService precios,
                                      PagoNotificacionService pagos) {
        this.inventario = inventario;
        this.precios = precios;
        this.pagos = pagos;
    }

    public void agregarPecera(String tipoPecera, double precio) {
        inventario.agregarPecera(tipoPecera, precio);
    }

    public double calcularTotalConImpuesto(double precioBase, String tipoCliente) {
        return precios.calcularTotalConImpuesto(precioBase, tipoCliente);
    }

    public void procesarPagoYEnviarNotificacion(String metodoPago,
                                                double monto,
                                                String emailCliente) {
        pagos.procesarPagoYEnviarNotificacion(metodoPago, monto, emailCliente);
    }
}
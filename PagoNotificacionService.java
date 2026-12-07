// Archivo: PagoNotificacionService.java
public class PagoNotificacionService {
    private final PagoService pagoService;
    private final NotificadorService notificador;

    public PagoNotificacionService(PagoService pagoService,
                                   NotificadorService notificador) {
        this.pagoService = pagoService;
        this.notificador = notificador;
    }

    public void procesarPagoYEnviarNotificacion(String metodoPago,
                                                double monto,
                                                String emailCliente) {
        pagoService.procesar(metodoPago, monto);
        notificador.notificar(emailCliente, "Su pago de $" + monto + " fue exitoso.");
    }
}
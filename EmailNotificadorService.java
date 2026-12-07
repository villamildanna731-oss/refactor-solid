// Archivo: EmailNotificadorService.java
public class EmailNotificadorService implements NotificadorService {
    @Override
    public void notificar(String destino, String mensaje) {
        System.out.println("Enviando correo SMTP a " + destino + ": " + mensaje);
    }
}
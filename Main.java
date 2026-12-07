// Archivo: Main.java
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        PeceraRepository repository = new MySQLPeceraRepository();
        InventarioPecerasService inventario = new InventarioPecerasService(repository);

        Map<String, EstrategiaDescuento> estrategias = new HashMap<>();
        estrategias.put("REGULAR", new ClienteRegular());
        estrategias.put("VIP", new ClienteVIP());
        estrategias.put("MAYORISTA", new ClienteMayorista());

        CalculadoraPrecio calculadora = new CalculadoraPrecio(estrategias, new ClienteRegular());
        PrecioPecerasService precios = new PrecioPecerasService(calculadora);

        PagoService pagoService = new PagoService(
                Arrays.asList(new PagoTarjeta(), new PagoNequi())
        );
        NotificadorService notificador = new EmailNotificadorService();
        PagoNotificacionService pagos = new PagoNotificacionService(pagoService, notificador);

        TiendaPecerasRefactorizada tienda =
                new TiendaPecerasRefactorizada(inventario, precios, pagos);

        tienda.agregarPecera("Pecera 20L", 120000);

        System.out.println("Total VIP: " + tienda.calcularTotalConImpuesto(120000, "VIP"));
        System.out.println("Total Mayorista: " + tienda.calcularTotalConImpuesto(120000, "MAYORISTA"));
        System.out.println("Total Regular: " + tienda.calcularTotalConImpuesto(120000, "REGULAR"));

        tienda.procesarPagoYEnviarNotificacion("NEQUI", 102000, "cliente@correo.com");
    }
}
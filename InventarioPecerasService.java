// Archivo: InventarioPecerasService.java
public class InventarioPecerasService {
    private final PeceraRepository repository;

    public InventarioPecerasService(PeceraRepository repository) {
        this.repository = repository;
    }

    public void agregarPecera(String tipoPecera, double precio) {
        repository.guardar(new Pecera(tipoPecera, precio));
    }
}
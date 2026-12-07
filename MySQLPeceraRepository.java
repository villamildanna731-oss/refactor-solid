// Archivo: MySQLPeceraRepository.java
import java.util.ArrayList;
import java.util.List;

public class MySQLPeceraRepository implements PeceraRepository {
    private final List<Pecera> peceras = new ArrayList<>();

    @Override
    public void guardar(Pecera pecera) {
        peceras.add(pecera);
        System.out.println("[DB MySQL] INSERT INTO peceras (tipo, precio) VALUES ('"
                + pecera.getTipo() + "', " + pecera.getPrecio() + ")");
    }

    @Override
    public List<Pecera> listar() {
        return new ArrayList<>(peceras);
    }
}
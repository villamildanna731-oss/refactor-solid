// Archivo: PeceraRepository.java
import java.util.List;

public interface PeceraRepository {
    void guardar(Pecera pecera);
    List<Pecera> listar();
}
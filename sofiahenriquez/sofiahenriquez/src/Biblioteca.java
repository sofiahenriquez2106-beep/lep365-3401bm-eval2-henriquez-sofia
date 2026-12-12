import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Biblioteca {
    private final List<MaterialBiblioteca> materiales = new ArrayList<>();
    private final List<Prestamo> prestamos = new ArrayList<>();

    public Biblioteca() {
        materiales.addAll(Datos.materialesIniciales());
        prestamos.addAll(Datos.prestamosIniciales());
    }

    public List<MaterialBiblioteca> getMateriales() {
        return List.copyOf(materiales);
    }

    public List<Prestamo> getPrestamos() {
        return List.copyOf(prestamos);
    }

    public boolean agregarMaterial(MaterialBiblioteca material) {
        return Optional.ofNullable(material)
                .filter(m -> buscar(m.getCodigo()).isEmpty())
                .map(materiales::add)
                .orElse(false);
    }

    public void registrarPrestamo(Prestamo prestamo) {
        Optional.ofNullable(prestamo).ifPresent(prestamos::add);
    }

    public Optional<MaterialBiblioteca> buscar(String codigo) {
        return Optional.ofNullable(codigo)
                .map(String::trim)
                .flatMap(cod -> materiales.stream()
                        .filter(m -> m.getCodigo().equalsIgnoreCase(cod))
                        .findFirst());
    }

    public boolean eliminarMaterial(String codigo) {
        return buscar(codigo)
                .map(materiales::remove)
                .orElse(false);
    }
}
